package dev.gabriel.biblioteca_castelo.service;

import dev.gabriel.biblioteca_castelo.model.Exemplar;
import dev.gabriel.biblioteca_castelo.model.dto.ExemplarCreateDTO;
import dev.gabriel.biblioteca_castelo.model.Livro;
import dev.gabriel.biblioteca_castelo.model.dto.ExemplarPatchDTO;
import dev.gabriel.biblioteca_castelo.repository.ExemplarRepository;
import dev.gabriel.biblioteca_castelo.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ExemplarService {
    private final ExemplarRepository exemplarRepository;
    private final LivroRepository livroRepository;

    public ExemplarService(ExemplarRepository exemplarRepository, LivroRepository livroRepository) {
        this.exemplarRepository = exemplarRepository;
        this.livroRepository = livroRepository;
    }

    public int countExemplar(Long livro_id) {
        if (livroRepository.existsById(livro_id)) {
            return exemplarRepository.countByLivroId(livro_id);
        } else {
            return 0;
        }
    }

    @Transactional
    public ResponseEntity<List<Exemplar>> create(@NonNull ExemplarCreateDTO dto) {
        Livro livro = livroRepository.findById(dto.getLivro_id())
                .orElseThrow(EntityNotFoundException::new);
        int quantidade = dto.getQuantidade();

        List<Exemplar> exemplares = new ArrayList<>();
        for (int i = 0; i < quantidade; i++) {
            exemplares.add(new Exemplar(livro));
        }

        List<Exemplar> salvos = exemplarRepository.saveAll(exemplares);
        return ResponseEntity.ok().body(salvos);
    }

    public ResponseEntity<List<Exemplar>> getAll() {
        List<Exemplar> exemplares = exemplarRepository.findAll();
        if (!exemplares.isEmpty()) {
            return ResponseEntity.ok(exemplares);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    public ResponseEntity<Exemplar> patch(Long id, ExemplarPatchDTO dto) {
        Exemplar exemplar = exemplarRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        exemplar.setStatus(dto.getStatus());
        return ResponseEntity.ok(exemplar);
    }
}
