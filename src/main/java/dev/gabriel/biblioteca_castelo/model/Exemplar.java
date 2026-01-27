package dev.gabriel.biblioteca_castelo.model;

import dev.gabriel.biblioteca_castelo.model.enums.ExemplarStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "exemplares")
@Getter
@Setter
public class Exemplar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "livro_id", nullable = false)
    private Livro livro;

    @Enumerated(EnumType.STRING)
    private ExemplarStatus status = ExemplarStatus.DISPONIVEL;

    public Exemplar() {
    }

    public Exemplar(Livro livro){
        this.livro = livro;
        livro.addExemplar(this);
    }

}
