package dev.gabriel.biblioteca_castelo.auth.dto;

import lombok.Getter;

@Getter
public class AuthResponse {
    private String accessToken;
    private String refreshToken;

    public AuthResponse(String accessToken, String refreshToken) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;

    }
}
