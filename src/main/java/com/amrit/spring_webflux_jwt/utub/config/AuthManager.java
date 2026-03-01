package com.amrit.spring_webflux_jwt.utub.config;

import com.amrit.spring_webflux_jwt.utub.service.JwtService;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.Collection;
import java.util.List;

@Component
public class AuthManager implements ReactiveAuthenticationManager {
    final JwtService jwtService;
    final ReactiveUserDetailsService users;

    public AuthManager(JwtService jwtService, ReactiveUserDetailsService users) {
        this.jwtService = jwtService;
        this.users = users;
    }

    @Override
    public Mono<Authentication> authenticate(Authentication authentication) {
        return Mono.justOrEmpty(
                authentication
        )
                .cast(BearerToken.class)
                .flatMap(auth -> {
                    String getUsername = jwtService.getUserName(auth.getCredentials());
                    Mono<UserDetails> foundUser = users.findByUsername(getUsername).defaultIfEmpty(new UserDetails() {
                        @Override
                        public Collection<? extends GrantedAuthority> getAuthorities() {
                            return List.of();
                        }

                        @Override
                        public String getPassword() {
                            return "";
                        }

                        @Override
                        public String getUsername() {
                            return "";
                        }

                        @Override
                        public boolean isAccountNonExpired() {
                            return false;
                        }

                        @Override
                        public boolean isAccountNonLocked() {
                            return false;
                        }

                        @Override
                        public boolean isCredentialsNonExpired() {
                            return false;
                        }

                        @Override
                        public boolean isEnabled() {
                            return false;
                        }
                    });

//                    Check if User was found
                    Mono<Authentication> authenticatedUser = foundUser.flatMap(u -> {
                        if (u.getUsername() == null) {
                            Mono.error(new IllegalArgumentException("User not found"));
                        }
                        if (jwtService.validate(u, auth.getCredentials())) {
                            return Mono.just(new UsernamePasswordAuthenticationToken(u, null, u.getAuthorities()));
                        } else {
                            return Mono.error(new IllegalArgumentException("Invalid Token"));
                        }
                    });
                    return authenticatedUser;
                });
    }
}
