package dev.gabriel.biblioteca_castelo.repository;

import dev.gabriel.biblioteca_castelo.model.token.InvalidatedToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvalidatedTokenRepository extends JpaRepository<InvalidatedToken,String> {
}
