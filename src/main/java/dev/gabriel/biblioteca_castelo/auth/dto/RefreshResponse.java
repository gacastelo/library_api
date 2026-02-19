package dev.gabriel.biblioteca_castelo.auth.dto;

import lombok.Getter;

@Getter
public class RefreshResponse {
    private String acessToken;

    public RefreshResponse(String newAccessToken) {
        this.acessToken = newAccessToken;
    }
}
