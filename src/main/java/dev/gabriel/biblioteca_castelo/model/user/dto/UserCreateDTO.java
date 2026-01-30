package dev.gabriel.biblioteca_castelo.model.user.dto;

import lombok.Getter;

@Getter
public class UserCreateDTO {
    private String nome;
    private String email;
    private String password;

    public boolean isvalid() {
        return nome != null && email != null && password != null;
    }
}
