package dev.gabriel.biblioteca_castelo.repository;

import dev.gabriel.biblioteca_castelo.model.livro.Livro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LivroRepository extends JpaRepository<Livro,Long> {
    @Query("""
        SELECT l FROM Livro l
        WHERE (:titulo IS NULL OR LOWER(l.titulo) LIKE LOWER(CONCAT('%', :titulo, '%')))
          AND (:isbn IS NULL OR LOWER(l.isbn) = LOWER(:isbn))
          AND (:autor IS NULL OR LOWER(l.autor) LIKE LOWER(CONCAT('%', :autor, '%')))
          
    """)
    Page<Livro> findByFiltros(
            @Param("titulo") String titulo,
            @Param("isbn") String isbn,
            @Param("autor") String autor,
            Pageable pageable
    );
}
