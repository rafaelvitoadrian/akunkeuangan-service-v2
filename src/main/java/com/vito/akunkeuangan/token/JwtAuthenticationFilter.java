package com.vito.akunkeuangan.token;

import com.vito.akunkeuangan.kernel.security.ExecutingUserCache;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.server.context.ExecutingEvent;
import com.vito.akunkeuangan.server.context.ExecutingUser;
import com.vito.akunkeuangan.service.user.UserService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.LocalDateTime;
import java.util.*;


public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private static final Logger log = LoggerFactory.getLogger(JwtAuthenticationFilter.class);
    private final SecurityUtil securityUtil;
    private static final String[] HEADERS_TO_TRY = new String[]{"X-Forwarded-For", "Proxy-Client-IP", "WL-Proxy-Client-IP", "HTTP_X_FORWARDED_FOR", "HTTP_X_FORWARDED", "HTTP_X_CLUSTER_CLIENT_IP", "HTTP_CLIENT_IP", "HTTP_FORWARDED_FOR", "HTTP_FORWARDED", "HTTP_VIA", "REMOTE_ADDR"};

    protected UserService userService;

    protected ExecutingUserCache executingUserCache;
    public JwtAuthenticationFilter(SecurityUtil securityUtil,ExecutingUserCache executingUserCaches,
                                   UserService userServices) {
        this.securityUtil = securityUtil;
        this.executingUserCache = executingUserCaches;
        this.userService = userServices;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring("Bearer".length()).trim();

        try {
            Key key = securityUtil.getSecurityKey();
            Jws<Claims> claimsJws = Jwts.parser()
                    .setSigningKey(key)
                    .parseClaimsJws(token);

            String username = claimsJws.getBody().getSubject();

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(username, null, Collections.emptyList());

            SecurityContextHolder.getContext().setAuthentication(authentication);

            HttpSession session = request.getSession();
//            if (session.isNew()) {
//                Logger var10000 = log;
//                String var10001 = request.getRemoteAddr();
//                var10000.info("New session came in from IP-adddress [" + var10001 + "][" + this.getClientIpAddress(request) + "] on path " + request.getRequestURI() + ", timeout=" + session.getMaxInactiveInterval());
//            }
            ExecutingContext.set(this.executingContextOf(username,request));

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
////            log.info(e.printStackTrace(););
//            e.printStackTrace();
            return;
        }

        filterChain.doFilter(request, response);
        ExecutingContext.clear();
    }

    protected void clearExecutionContext() {
        ExecutingContext.clear();
    }

    private ExecutingContext executingContextOf(String username,HttpServletRequest httpRequest) {
        ExecutingUser user = this.executingUserFrom(username);
        if (user != null) {
            user.setLocale(Optional.ofNullable(httpRequest.getLocale()));
        }

        ExecutingEvent event = this.createEvent(httpRequest);
        return ExecutingContext.create(event, user);
    }

    protected ExecutingUser executingUserFrom(String email){
        return this.executingUserCache.get(email);
    }
//
    private ExecutingEvent createEvent(HttpServletRequest httpRequest) {
        Long userApplicationId =15L;
        String remoteHost = httpRequest.getRemoteHost();
        String crudComment = this.decodeCrudComment(httpRequest);
        Map<String, String> attributes =Collections.emptyMap();
        ExecutingEvent.WebEventData webEventData = new ExecutingEvent.WebEventData(userApplicationId, remoteHost, crudComment, attributes);
        return ExecutingEvent.createWebEvent(this.eventName(httpRequest), Optional.of(webEventData));
    }

    protected String eventName(HttpServletRequest httpRequest) {
        return httpRequest.getRequestURI();
    }

    private String decodeCrudComment(HttpServletRequest httpRequest) {
        String headerValue = httpRequest.getHeader("CRUD-Comment");
        if (StringUtils.isNotBlank(headerValue)) {
            try {
                return new String(Base64.getDecoder().decode(headerValue), StandardCharsets.UTF_8);
            } catch (IllegalArgumentException var4) {
                log.error("Failed to decode CRUD comment", var4);
            }
        }

        return null;
    }

    private String getClientIpAddress(HttpServletRequest request) {
        String[] var2 = HEADERS_TO_TRY;
        int var3 = var2.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            String header = var2[var4];
            String ip = request.getHeader(header);
            if (ip != null && ip.length() != 0 && !"unknown".equalsIgnoreCase(ip)) {
                return ip;
            }
        }

        return "";
    }

}
