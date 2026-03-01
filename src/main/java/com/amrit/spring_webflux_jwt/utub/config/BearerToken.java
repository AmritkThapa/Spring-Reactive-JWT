package com.amrit.spring_webflux_jwt.utub.config;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;

public class BearerToken extends AbstractAuthenticationToken {
    private final String token;
    private final String username;

    public BearerToken(String token, String username) {
        super(AuthorityUtils.NO_AUTHORITIES);
        this.token = token;
        this.username = username;
    }

    @Override
    public String getCredentials() {
        return this.token;
    }

    @Override
    public String getPrincipal() {
        return this.username;
    }
}
