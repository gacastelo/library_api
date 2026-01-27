package dev.gabriel.biblioteca_castelo.service;


import dev.gabriel.biblioteca_castelo.model.Livro;
import dev.gabriel.biblioteca_castelo.model.dto.LivroCreateDTO;
import dev.gabriel.biblioteca_castelo.model.dto.LivroPatchDTO;
import dev.gabriel.biblioteca_castelo.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {
    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public ResponseEntity<List<Livro>> getAll() {
        return ResponseEntity.ok().body(livroRepository.findAll());
    }

    @Transactional
    public ResponseEntity<Livro> save(@NonNull LivroCreateDTO dto) {
        if (dto.isValid()) {
            Livro livro = new Livro(dto);
            Livro salvo = livroRepository.save(livro);
            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    @Transactional
    public void delete(Long id) {
        Livro livro = livroRepository.findById(id).orElseThrow(EntityNotFoundException::new);

        if (!livro.getExemplares().isEmpty()) {
            throw new IllegalStateException("Não é possível deletar um livro que possui exemplares");
        }
        livroRepository.delete(livro);
    }

    public Optional<Livro> getById(Long id) {
        return livroRepository.findById(id);
    }

    public List<Livro> getByInformation(String titulo, String isbn, String autor) {
        return livroRepository.search(titulo, isbn, autor);
    }

    @Transactional
    public ResponseEntity<Livro> patch(Long id, LivroPatchDTO dto) {
        Livro livro = livroRepository.findById(id).orElseThrow(EntityNotFoundException::new);

        if (dto.getTitulo() != null) {
            livro.setTitulo(dto.getTitulo());
        }
        if (dto.getAutor() != null) {
            livro.setAutor(dto.getAutor());
        }
        if (dto.getIsbn() != null) {
            if (dto.isIsbnValid()) {
                livro.setIsbn(dto.getIsbn());
            } else {
                return ResponseEntity.badRequest().build();
            }
        }
        return ResponseEntity.ok(livroRepository.save(livro));
}
}
