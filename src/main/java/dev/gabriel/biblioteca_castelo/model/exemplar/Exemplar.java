package dev.gabriel.biblioteca_castelo.model.exemplar;

import dev.gabriel.biblioteca_castelo.model.emprestimo.ExemplarStatus;
import dev.gabriel.biblioteca_castelo.model.livro.Livro;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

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
    private ExemplarStatus status = ExemplarStatus.disponivel;

    @CreationTimestamp
    private LocalDateTime dataCriacao;

    @UpdateTimestamp
    private LocalDateTime dataAtualizacao;

    public Exemplar() {
    }

    public Exemplar(Livro livro){
        this.livro = livro;
        livro.addExemplar(this);
    }

}
