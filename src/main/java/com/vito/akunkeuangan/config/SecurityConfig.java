package com.vito.akunkeuangan.config;

import com.vito.akunkeuangan.kernel.security.ExecutingUserCache;
import com.vito.akunkeuangan.service.user.UserService;
import com.vito.akunkeuangan.token.JwtAuthenticationFilter;
import com.vito.akunkeuangan.token.SecurityUtil;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
public class SecurityConfig {

    private final SecurityUtil securityUtil;
    protected UserService userService;

    protected ExecutingUserCache executingUserCache;

    public SecurityConfig(SecurityUtil securityUtil,ExecutingUserCache executingUserCaches,
                          UserService userServices) {
        this.securityUtil = securityUtil;
        this.executingUserCache = executingUserCaches;
        this.userService = userServices;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf().disable()
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(new AntPathRequestMatcher("/swagger-ui.html"),
                                new AntPathRequestMatcher("/swagger-ui/**"),
                                new AntPathRequestMatcher("/v3/api-docs.yaml"),
                                new AntPathRequestMatcher("/v3/api-docs/**")).permitAll()
                        .requestMatchers(new AntPathRequestMatcher("/api/v1/user/register"),
                                new AntPathRequestMatcher("/api/v1/user/*"), new AntPathRequestMatcher("/api/v1/integration/*")).permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(new JwtAuthenticationFilter(securityUtil,executingUserCache,userService),
                        org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

}
