package dev.gabriel.biblioteca_castelo.model.user.dto;

import dev.gabriel.biblioteca_castelo.model.user.UserRole;
import dev.gabriel.biblioteca_castelo.model.user.UserStatus;
import lombok.Getter;

@Getter
public class UserPatchDTO {
    private String nome;
    private String email;
    private String password;
    private UserRole role;
    private UserStatus status;
}
