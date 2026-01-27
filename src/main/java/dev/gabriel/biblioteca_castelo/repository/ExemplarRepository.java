package dev.gabriel.biblioteca_castelo.repository;

import dev.gabriel.biblioteca_castelo.model.Exemplar;
import dev.gabriel.biblioteca_castelo.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExemplarRepository extends JpaRepository<Exemplar, Long> {
    int countByLivroId(Long livroId);

    List<Exemplar> findAllByLivro(Livro livro);
}
