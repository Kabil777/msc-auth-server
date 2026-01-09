package com.kabi.apiGw.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@EnableWebFluxSecurity
@Configuration
public class WebSecurityConfig {
    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity serverHttpSecurity) {

        return serverHttpSecurity
                .cors(cors -> cors.disable())
                .authorizeExchange(
                        req ->
                                req.pathMatchers("/login/**", "/oauth2/**")
                                        .permitAll()
                                        .anyExchange()
                                        .authenticated())
                .oauth2ResourceServer(jwt -> jwt.jwt(Customizer.withDefaults()))
                .exceptionHandling(
                        ex ->
                                ex.authenticationEntryPoint(
                                                (exchange, ex1) -> {
                                                    exchange.getResponse()
                                                            .setStatusCode(HttpStatus.UNAUTHORIZED);
                                                    return exchange.getResponse().setComplete();
                                                })
                                        .accessDeniedHandler(
                                                (exchange, ex2) -> {
                                                    exchange.getResponse()
                                                            .setStatusCode(HttpStatus.FORBIDDEN);
                                                    return exchange.getResponse().setComplete();
                                                }))
                .build();
    }
}
