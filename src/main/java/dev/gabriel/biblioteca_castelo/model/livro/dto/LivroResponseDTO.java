package dev.gabriel.biblioteca_castelo.model.livro.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import dev.gabriel.biblioteca_castelo.model.exemplar.Exemplar;
import dev.gabriel.biblioteca_castelo.model.livro.Livro;
import lombok.Getter;
import org.jspecify.annotations.NonNull;

import java.time.LocalDateTime;
import java.util.List;

@Getter
public class LivroResponseDTO {
    private Long id;
    private String titulo;
    private String isbn;
    private String autor;
    private LocalDateTime dataAtualizacao;

    public LivroResponseDTO() {
    }

    public LivroResponseDTO(Long id, String titulo, String isbn, String autor, LocalDateTime dataAtualizacao) {
        this.id = id;
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
        this.dataAtualizacao = dataAtualizacao;
    }

    public LivroResponseDTO(@NonNull Livro livro) {
        this.id = livro.getId();
        this.titulo = livro.getTitulo();
        this.isbn = livro.getIsbn();
        this.autor = livro.getAutor();
        this.dataAtualizacao = livro.getDataAtualizacao();
    }



}
