package dev.gabriel.biblioteca_castelo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import static dev.gabriel.biblioteca_castelo.utils.GFG.isValidISBN;

@Entity
@Table(name = "livros")
@Getter
@Setter
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Column(unique = true)
    private String isbn;
    private String autor;

    public Livro() {

    }

    public Livro(Long id, String nome, String isbn, String autor) {
        this.id = id;
        this.nome = nome;
        this.isbn = isbn;
        this.autor = autor;
    }

    public boolean verify(){
        return (this.nome != null && this.isbn != null && this.autor != null && isValidISBN(this.isbn));
    }
}