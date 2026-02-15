package dev.gabriel.biblioteca_castelo.repository;

import dev.gabriel.biblioteca_castelo.model.exemplar.Exemplar;
import dev.gabriel.biblioteca_castelo.model.livro.Livro;
import dev.gabriel.biblioteca_castelo.model.emprestimo.ExemplarStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExemplarRepository extends JpaRepository<Exemplar, Long> {
    int countByLivroId(Long livroId);

    List<Exemplar> findAllByLivro(Livro livro);

    List<Exemplar> findExemplarsByLivroAndStatus(Livro livro, ExemplarStatus status);

    Exemplar findExemplarByLivroAndStatus(Livro livro, ExemplarStatus status);

    Page<Exemplar> findExemplarsByStatus(ExemplarStatus status, Pageable pageable);

    Optional<Exemplar> findFirstByLivroAndStatus(Livro livro, ExemplarStatus status);
}
