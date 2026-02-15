package dev.gabriel.biblioteca_castelo.model.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import dev.gabriel.biblioteca_castelo.config.SecurityConfig;
import dev.gabriel.biblioteca_castelo.model.user.dto.UserCreateDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.jspecify.annotations.NonNull;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String nome;

    @Column(unique = true)
    String email;

    boolean isValidated;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    String password;

    @Enumerated(EnumType.STRING)
    UserRole role = UserRole.USER;

    UserStatus status = UserStatus.ativo;

    @CreationTimestamp
    private LocalDateTime dataCriacao;

    @UpdateTimestamp
    private LocalDateTime dataAtualizacao;

    public User() {

    }

    public User (@NonNull UserCreateDTO dto){
        this.nome = dto.getNome();
        this.email = dto.getEmail();
        this.password = dto.getPassword();
    }

}
