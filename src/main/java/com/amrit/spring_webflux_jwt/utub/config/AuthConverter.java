package com.amrit.spring_webflux_jwt.utub.config;

import com.amrit.spring_webflux_jwt.utub.service.JwtService;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.server.authentication.ServerAuthenticationConverter;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;


//Convert header values into authentication token
@Component
public class AuthConverter implements ServerAuthenticationConverter {
    private final JwtService jwtService;

    public AuthConverter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public Mono<Authentication> convert(ServerWebExchange exchange) {
        return Mono.justOrEmpty(
                exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION)
        )
                .filter(authHeader -> authHeader.startsWith("Bearer "))
                .map(s->s.substring(7))
                .map(bearerToken -> new BearerToken(bearerToken, jwtService.getUserName(bearerToken)));
    }
}
