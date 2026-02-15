package dev.gabriel.biblioteca_castelo.service;

import dev.gabriel.biblioteca_castelo.model.exemplar.Exemplar;
import dev.gabriel.biblioteca_castelo.model.exemplar.dto.ExemplarCreateDTO;
import dev.gabriel.biblioteca_castelo.model.exemplar.dto.ExemplarResponseDTO;
import dev.gabriel.biblioteca_castelo.model.livro.Livro;
import dev.gabriel.biblioteca_castelo.model.exemplar.dto.ExemplarPatchDTO;
import dev.gabriel.biblioteca_castelo.model.emprestimo.ExemplarStatus;
import dev.gabriel.biblioteca_castelo.repository.ExemplarRepository;
import dev.gabriel.biblioteca_castelo.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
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

    //POST
    @Transactional
    public ResponseEntity<List<ExemplarResponseDTO>> create(@NonNull ExemplarCreateDTO dto) {
        Livro livro = livroRepository.findById(dto.getLivro_id()).orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));
        int quantidade = dto.getQuantidade();

        List<Exemplar> exemplares = new ArrayList<>();
        for (int i = 0; i < quantidade; i++) {
            exemplares.add(new Exemplar(livro));
        }

        List<ExemplarResponseDTO> salvos = exemplarRepository.saveAll(exemplares).stream().map(ExemplarResponseDTO::new).toList();
        return ResponseEntity.status(HttpStatus.CREATED).body(salvos);
    }

    // GET
    public ResponseEntity<Page<ExemplarResponseDTO>> get(Pageable pageable, ExemplarStatus status) {
        if (status == null){
            return ResponseEntity.ok(exemplarRepository.findAll(pageable).map(ExemplarResponseDTO::new));
        }else {
            return ResponseEntity.ok(exemplarRepository.findExemplarsByStatus(status, pageable).map(ExemplarResponseDTO::new));
        }
    }

    public ResponseEntity<ExemplarResponseDTO> getById(Long id) {
        Exemplar exemplar = exemplarRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Exemplar não encontrado"));
        return ResponseEntity.ok(new ExemplarResponseDTO(exemplar));
    }

    //DELETE
    @Transactional
    public void deleteById(Long id) {exemplarRepository.deleteById(id);}

    //PATCH
    @Transactional
    public ResponseEntity<ExemplarResponseDTO> patch(Long id, @NonNull ExemplarPatchDTO dto) {
        Exemplar exemplar = exemplarRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Exemplar não encontrado"));
        exemplar.setStatus(dto.getStatus());
        return ResponseEntity.ok(new ExemplarResponseDTO(exemplar));
    }

    public Exemplar emprestar(Long livroId) {
        Livro livro = livroRepository.findById(livroId).orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));
        Exemplar exemplar = exemplarRepository.findFirstByLivroAndStatus(livro, ExemplarStatus.disponivel)
                .orElseThrow(() -> new EntityNotFoundException("Nenhum exemplar disponível"));
        exemplar.setStatus(ExemplarStatus.emprestado);
        return exemplar;
    }
}
