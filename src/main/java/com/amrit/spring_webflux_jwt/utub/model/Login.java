package com.amrit.spring_webflux_jwt.utub.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Login {
    private String username;
    private String password;
}
