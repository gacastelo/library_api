package dev.gabriel.biblioteca_castelo.repository;

import dev.gabriel.biblioteca_castelo.model.emprestimo.Emprestimo;
import dev.gabriel.biblioteca_castelo.model.emprestimo.EmprestimoStatus;
import dev.gabriel.biblioteca_castelo.model.emprestimo.dto.EmprestimoResponseDTO;
import dev.gabriel.biblioteca_castelo.model.livro.Livro;
import dev.gabriel.biblioteca_castelo.model.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    @Query("""
       SELECT e FROM Emprestimo e
       WHERE e.status = :status
         AND e.dataPrevista < :agora
""")
    List<Emprestimo> findAtivosVencidos(@Param("agora") LocalDateTime agora,
                                        @Param("status") EmprestimoStatus emprestimoStatus);
    @Query("""
        SELECT e FROM Emprestimo e
        WHERE (:user IS NULL OR e.user = :user)
          AND (:status IS NULL OR e.status = :status)
    """)
    Page<Emprestimo> findByFiltros(
            @Param("user") User user,
            @Param("status") EmprestimoStatus status,
            Pageable pageable
    );

    int countEmprestimoByUserAndStatus(User user, EmprestimoStatus status);
}
