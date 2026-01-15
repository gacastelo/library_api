package dev.gabriel.biblioteca_castelo.service;

import dev.gabriel.biblioteca_castelo.model.Exemplar;
import dev.gabriel.biblioteca_castelo.model.ExemplarCreateDTO;
import dev.gabriel.biblioteca_castelo.model.ExemplarStatus;
import dev.gabriel.biblioteca_castelo.model.Livro;
import dev.gabriel.biblioteca_castelo.repository.ExemplarRepository;
import dev.gabriel.biblioteca_castelo.repository.LivroRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExemplarService {
    private final ExemplarRepository exemplarRepository;
    private final LivroRepository livroRepository;

    public ExemplarService(ExemplarRepository exemplarRepository, LivroRepository livroRepository) {
        this.exemplarRepository = exemplarRepository;
        this.livroRepository = livroRepository;
    }

    public int countExemplar(Long livro_id){
        return exemplarRepository.countByLivroId(livro_id);
    }

    @Transactional
    public ResponseEntity<List<Exemplar>> create(ExemplarCreateDTO dto) {
        Livro livro = livroRepository.findById(dto.getLivro_id()).orElseThrow(() -> new RuntimeException("Livro não encontrado"));
        int quantidade = dto.getQuantidade();

        List<Exemplar> exemplares = new ArrayList<>();

        for (int i = 0; i < quantidade; i++) {
            exemplares.add(new Exemplar(livro));
        }
        List<Exemplar> salvo = exemplarRepository.saveAll(exemplares);
        return ResponseEntity.ok(salvo);
    }

    public List<Exemplar> getAll() {
        return exemplarRepository.findAll();
    }
}
