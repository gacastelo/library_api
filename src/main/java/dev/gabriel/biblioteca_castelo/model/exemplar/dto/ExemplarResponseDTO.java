package dev.gabriel.biblioteca_castelo.model.exemplar.dto;

import dev.gabriel.biblioteca_castelo.model.emprestimo.ExemplarStatus;
import dev.gabriel.biblioteca_castelo.model.exemplar.Exemplar;
import dev.gabriel.biblioteca_castelo.model.livro.Livro;
import lombok.Getter;


import java.time.LocalDateTime;

@Getter
public class ExemplarResponseDTO {
    private Long id;
    private Livro livro;
    private ExemplarStatus status;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

    public ExemplarResponseDTO(Long id, Livro livro, ExemplarStatus status, LocalDateTime dataCriacao, LocalDateTime dataAtualizacao) {
        this.id = id;
        this.livro = livro;
        this.status = status;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
    }

    public ExemplarResponseDTO() {
    }
    public ExemplarResponseDTO(Exemplar exemplar) {
        this.id = exemplar.getId();
        this.livro = exemplar.getLivro();
        this.status = exemplar.getStatus();
        this.dataCriacao = exemplar.getDataCriacao();
        this.dataAtualizacao = exemplar.getDataAtualizacao();
    }
}
