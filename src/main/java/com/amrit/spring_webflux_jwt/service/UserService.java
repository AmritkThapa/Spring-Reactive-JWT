//package com.amrit.spring_webflux_jwt.service;
//
//import com.amrit.spring_webflux_jwt.model.User;
//import com.amrit.spring_webflux_jwt.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//import reactor.core.publisher.Mono;
//
//@Service
//public class UserService {
//
//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//fa
//    public Mono<User> findByUsername(String username) {
//
//        return Mono.justOrEmpty(userRepository.findByUsername(username));
//    }
//
//    public Mono<User> save(User user) {
//        user.setUsername(user.getUsername());
//        user.setPassword(passwordEncoder.encode(user.getPassword())); // Encrypt password before saving
//        return Mono.justOrEmpty(userRepository.save(user));
//    }
//}
