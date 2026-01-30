package dev.gabriel.biblioteca_castelo.model.livro;

import com.fasterxml.jackson.annotation.JsonIgnore;
import dev.gabriel.biblioteca_castelo.model.exemplar.Exemplar;
import dev.gabriel.biblioteca_castelo.model.livro.dto.LivroCreateDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.jspecify.annotations.NonNull;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static dev.gabriel.biblioteca_castelo.utils.IsbnValidator.isValidISBN;

@Entity
@Table(name = "livros")
@Getter
@Setter
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    @Column(unique = true)
    private String isbn;
    private String autor;

    @JsonIgnore
    @OneToMany(mappedBy = "livro", fetch = FetchType.LAZY)
    private List<Exemplar> exemplares = new ArrayList<>();

    @UpdateTimestamp
    private LocalDateTime dataAtualizacao;

    public Livro() {

    }

    public Livro(String titulo, String isbn, String autor) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
    }

    public Livro(@NonNull LivroCreateDTO dto){
        this.titulo = dto.getTitulo();
        this.isbn = dto.getIsbn();
        this.autor = dto.getAutor();
    }

    public boolean verify(){
        return (this.titulo != null && this.isbn != null && this.autor != null && isValidISBN(this.isbn));
    }

    public void addExemplar(Exemplar exemplar) {
        exemplares.add(exemplar);
        exemplar.setLivro(this);
    }

}