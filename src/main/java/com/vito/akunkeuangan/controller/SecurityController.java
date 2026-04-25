package com.vito.akunkeuangan.controller;

import com.sun.istack.NotNull;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import com.vito.akunkeuangan.kernel.security.SessionKernel;
import com.vito.akunkeuangan.service.user.UserService;
import com.vito.akunkeuangan.token.SecurityUtil;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.security.Key;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/user")
public class SecurityController {
    @Autowired
    private UserService userService;
    @Autowired
    private UserPersister userPersister;

    @Autowired
    private SecurityUtil securityUtil;

    @Autowired
    private SessionKernel sessionKernel;

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestParam @NotNull String email,
            @RequestParam @NotNull String password) {

        boolean authenticated = userService.authenticateUser(email, password);

        if (!authenticated) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid username or password");

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(error);
        }

        String token = generateToken(email);

        Map<String, Object> response = new HashMap<>();
        response.put("token", token);

        return ResponseEntity
                .ok()
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .body(response);
    }

    @PostMapping("/loginv2")
    public ResponseEntity<?> logins(
            @RequestParam @NotNull String email,
            @RequestParam @NotNull String password) {

        UserPO authenticated = sessionKernel.login(email, password,"APP",1L);

        if (authenticated == null) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid username or password");

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(error);
        }

        String token = generateToken(authenticated.getEmail());

        Map<String, Object> response = new HashMap<>();
        response.put("token", token);

        return ResponseEntity
                .ok()
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .body(response);
    }


    private String generateToken(String email) {
        String baseUri = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .build()
                .toUriString();

        String fullUri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .build()
                .toUriString();

        Key securityKey = securityUtil
                .getSecurityKey();
        return Jwts.builder().setSubject(email).setIssuedAt(new Date()).setIssuer(baseUri)
                .setAudience(fullUri)
                .setExpiration(securityUtil.toDate(LocalDateTime.now().plusMinutes(120)))
                .signWith(SignatureAlgorithm.HS512, securityKey).compact();
    }
}
