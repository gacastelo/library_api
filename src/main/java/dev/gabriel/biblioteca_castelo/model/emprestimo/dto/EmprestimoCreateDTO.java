package dev.gabriel.biblioteca_castelo.model.emprestimo.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class EmprestimoCreateDTO {
    private Long userId;
    private Long livroId;
    private LocalDateTime dataPrevista;
}
