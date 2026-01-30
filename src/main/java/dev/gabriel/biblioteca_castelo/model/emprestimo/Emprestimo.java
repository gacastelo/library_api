package dev.gabriel.biblioteca_castelo.model.emprestimo;

import dev.gabriel.biblioteca_castelo.config.Config;
import dev.gabriel.biblioteca_castelo.model.exemplar.Exemplar;
import dev.gabriel.biblioteca_castelo.model.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "emprestimos")
public class Emprestimo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "exemplar_id")
    private Exemplar exemplar;

    private EmprestimoStatus status = EmprestimoStatus.ATIVO;

    @CreationTimestamp
    private LocalDateTime dataEmprestimo;

    @UpdateTimestamp
    private LocalDateTime dataAtualizacao;

    private LocalDateTime dataPrevista;

    private LocalDateTime dataDevolucao;

    private Integer renovacoes = 0;

    public Emprestimo (){

    }

    public Emprestimo (User user, Exemplar exemplar, LocalDateTime dataPrevista){
        this.user = user;
        this.exemplar = exemplar;
        this.dataPrevista = dataPrevista;
    }

    public void increaseRenovacoes() {
        this.renovacoes++;
        this.dataPrevista.plusDays(Config.diasRenovacao);
    }

    public Long getExemplarId() {
        return this.exemplar.getId();
    }

    public Long getUserId() {
        return this.user.getId();
    }

    public String getTituloLivro() {
        return this.exemplar.getLivro().getTitulo();
    }
}
