package dev.gabriel.biblioteca_castelo.model.livro.dto;

import lombok.Getter;

import static dev.gabriel.biblioteca_castelo.utils.IsbnValidator.isValidISBN;

@Getter
public class LivroCreateDTO {
    private String titulo;
    private String isbn;
    private String autor;

    public boolean isValid(){
        return (this.titulo != null && this.isbn != null && this.autor != null && isValidISBN(this.isbn));
    }
}