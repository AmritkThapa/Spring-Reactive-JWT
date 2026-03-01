package com.amrit.spring_webflux_jwt.utub.controller;

import com.amrit.spring_webflux_jwt.utub.model.Login;
import com.amrit.spring_webflux_jwt.utub.service.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.security.Principal;

@RestController
public class AuthController {
    final ReactiveUserDetailsService users;
    final JwtService jwtService;
    final PasswordEncoder passwordEncoder;

    public AuthController(ReactiveUserDetailsService users, JwtService jwtService, PasswordEncoder passwordEncoder) {
        this.users = users;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public Mono<ResponseEntity<String>> login(@RequestBody Login login) {
        return users.findByUsername(login.getUsername())
                .flatMap(userDetails -> {
                    if (userDetails == null) {
                        return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("No user"));
                    }
                    if (passwordEncoder.matches(login.getPassword(), userDetails.getPassword())) {
                        return Mono.just(ResponseEntity.ok(jwtService.generate(userDetails.getUsername())));
                    } else {
                        return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password"));
                    }
                })
                .defaultIfEmpty(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("No user"));
    }

    @GetMapping("/protected")
    public Mono<String> protectedEndpoint(Principal connectedUser) {
        return Mono.just("You have accessed a protected endpoint!" + connectedUser.getName());
    }
}
