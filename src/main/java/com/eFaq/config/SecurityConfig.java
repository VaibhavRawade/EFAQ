package com.eFaq.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.header.writers.StaticHeadersWriter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        JwtAuthenticationFilter jwtAuthenticationFilter = new JwtAuthenticationFilter(jwtUtil, userDetailsService);

        http
            // Disable CSRF as we're using stateless JWT
            .csrf().disable()
            // Configure session management
            .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
            // API security configuration
            .authorizeRequests()
                .requestMatchers("/user-master/login").permitAll() // Publicly accessible login page
                .requestMatchers("/api/public/**").permitAll() // Other public endpoints
                .requestMatchers("/v3/api-docs/**").permitAll() // OpenAPI documentation
                .requestMatchers("/swagger-ui/**").permitAll() // Swagger UI
                .requestMatchers("/api/private/**").authenticated() // Secure endpoints
                .and()
            // CORS configuration (you may want to define a CORS configuration bean separately)
            .cors().and()
            // Security headers configuration
            .headers()
                .addHeaderWriter(new StaticHeadersWriter("X-Content-Type-Options", "nosniff"))
                .addHeaderWriter(new StaticHeadersWriter("Cache-Control", "no-cache, no-store, must-revalidate"))
                .addHeaderWriter(new StaticHeadersWriter("Pragma", "no-cache"))
                .addHeaderWriter(new StaticHeadersWriter("Expires", "0"))
                .addHeaderWriter(new StaticHeadersWriter("Strict-Transport-Security", "max-age=31536000; includeSubDomains"))
                .and()
            // Remember Me configuration
            .rememberMe()
                .rememberMeCookieName("remember-me")
                .tokenValiditySeconds(86400)
                .and()
            // Logout configuration
            .logout()
                .logoutUrl("/logout")
                .logoutSuccessUrl("/user-master/login?logout")
                .deleteCookies("JSESSIONID")
                .invalidateHttpSession(true)
                .permitAll();

        // Add JWT filter before UsernamePasswordAuthenticationFilter
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
