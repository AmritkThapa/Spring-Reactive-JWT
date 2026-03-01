//package com.amrit.spring_webflux_jwt.controller;
//
//import com.amrit.spring_webflux_jwt.config.JWTUtil;
//import com.amrit.spring_webflux_jwt.model.AuthRequest;
//import com.amrit.spring_webflux_jwt.model.AuthResponse;
//import com.amrit.spring_webflux_jwt.model.User;
//import com.amrit.spring_webflux_jwt.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.BadCredentialsException;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//import reactor.core.publisher.Mono;
//
//@RestController
//public class AuthController {
//
//    @Autowired
//    private JWTUtil jwtUtil;
//
//    @Autowired
//    private UserService userService;
//
//    @PostMapping("/login")
//    public Mono<ResponseEntity<AuthResponse>> login(@RequestBody AuthRequest authRequest) {
//        return userService.findByUsername(authRequest.getUsername())
//                .map(userDetails -> {
//                    if (userDetails.getPassword().equals(authRequest.getPassword())) {
//                        return ResponseEntity.ok(new AuthResponse(jwtUtil.generateToken(authRequest.getUsername())));
//                    } else {
//                        throw new BadCredentialsException("Invalid username or password");
//                    }
//                }).switchIfEmpty(Mono.error(new BadCredentialsException("Invalid username or password")));
//    }
//    @PostMapping("/signup")
//    public Mono<ResponseEntity<String>> signup(@RequestBody User user) {
//        return userService.save(user)
//                .map(savedUser -> ResponseEntity.ok("User signed up successfully"));
//    }
//
//    @GetMapping("/protected")
//    public Mono<ResponseEntity<String>> protectedEndpoint() {
//        return Mono.just(ResponseEntity.ok("You have accessed a protected endpoint!"));
//    }
//}
