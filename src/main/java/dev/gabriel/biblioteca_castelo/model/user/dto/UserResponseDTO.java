package dev.gabriel.biblioteca_castelo.model.user.dto;

import dev.gabriel.biblioteca_castelo.model.user.User;
import dev.gabriel.biblioteca_castelo.model.user.UserRole;
import dev.gabriel.biblioteca_castelo.model.user.UserStatus;
import lombok.Getter;
import org.jspecify.annotations.NonNull;

import java.time.LocalDateTime;

@Getter
public class UserResponseDTO {
    Long id;
    String nome;
    String email;
    boolean is_validated;
    UserRole role = UserRole.USER;
    UserStatus status = UserStatus.ativo;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;


    public UserResponseDTO( Long id, String nome, String email, boolean is_validated, UserRole role, UserStatus status, LocalDateTime dataCriacao, LocalDateTime dataAtualizacao) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.is_validated = is_validated;
        this.role = role;
        this.status = status;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
    }

    public UserResponseDTO(@NonNull User user) {
        this.id = user.getId();
        this.nome = user.getNome();
        this.email = user.getEmail();
        this.is_validated = user.isValidated();
        this.role = user.getRole();
        this.status = user.getStatus();
        this.dataCriacao = user.getDataCriacao();
        this.dataAtualizacao = user.getDataAtualizacao();
    }

    public UserResponseDTO() {
    }
}
