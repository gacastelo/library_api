package dev.gabriel.biblioteca_castelo.model.emprestimo.dto;

import dev.gabriel.biblioteca_castelo.model.emprestimo.Emprestimo;
import dev.gabriel.biblioteca_castelo.model.emprestimo.EmprestimoStatus;
import lombok.Getter;
import org.jspecify.annotations.NonNull;

import java.time.LocalDateTime;
@Getter
public class EmprestimoResponseDTO {
    private Long id;
    private Long userId;
    private Long exemplarId;
    private String tituloLivro;
    private LocalDateTime dataEmprestimo;
    private LocalDateTime dataPrevista;
    private EmprestimoStatus status;

    public EmprestimoResponseDTO() {
    }

    public EmprestimoResponseDTO(Long id, Long userId, Long exemplarId, String tituloLivro, LocalDateTime dataEmprestimo, LocalDateTime dataPrevista, EmprestimoStatus status) {
        this.id = id;
        this.userId = userId;
        this.exemplarId = exemplarId;
        this.tituloLivro = tituloLivro;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevista = dataPrevista;
        this.status = status;
    }

    public EmprestimoResponseDTO(@NonNull Emprestimo emprestimo){
        this.id = emprestimo.getId();
        this.userId = emprestimo.getUserId();
        this.exemplarId = emprestimo.getExemplarId();
        this.tituloLivro = emprestimo.getTituloLivro();
        this.dataEmprestimo = emprestimo.getDataEmprestimo();
        this.dataPrevista = emprestimo.getDataPrevista();
        this.status = emprestimo.getStatus();
    }

}
