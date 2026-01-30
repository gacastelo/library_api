package dev.gabriel.biblioteca_castelo.service;


import dev.gabriel.biblioteca_castelo.model.livro.Livro;
import dev.gabriel.biblioteca_castelo.model.livro.dto.LivroCreateDTO;
import dev.gabriel.biblioteca_castelo.model.livro.dto.LivroPatchDTO;
import dev.gabriel.biblioteca_castelo.model.livro.dto.LivroResponseDTO;
import dev.gabriel.biblioteca_castelo.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LivroService {
    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    //POST
    @Transactional
    public ResponseEntity<LivroResponseDTO> save(@NonNull LivroCreateDTO dto) {
        if (dto.isValid()) {
            Livro livro = new Livro(dto);
            Livro salvo = livroRepository.save(livro);
            return ResponseEntity.status(HttpStatus.CREATED).body(new LivroResponseDTO(salvo));
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    //GET
    public ResponseEntity<LivroResponseDTO> getById(Long id) {
        Livro livro = livroRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Livro Não Encontrado"));
        return ResponseEntity.ok(new LivroResponseDTO(livro));
    }

    public ResponseEntity<Page<LivroResponseDTO>> get(Pageable pageable, String titulo, String isbn, String autor) {
        if(titulo == null && isbn == null && autor == null){
            return ResponseEntity.ok(livroRepository.findAll(pageable).map(LivroResponseDTO::new));
        }
        else return ResponseEntity.ok(livroRepository.findByFiltros(titulo, isbn, autor, pageable).map(LivroResponseDTO::new));
    }

    //DELETE
    @Transactional
    public void delete(Long id) {
        Livro livro = livroRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));

        if (!livro.getExemplares().isEmpty()) {
            throw new IllegalStateException("Não é possível deletar um livro que possui exemplares");
        }
        livroRepository.delete(livro);
    }

    //PATCH
    @Transactional
    public ResponseEntity<LivroResponseDTO> patch(Long id, LivroPatchDTO dto) {
        Livro livro = livroRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));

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
        return ResponseEntity.ok(new LivroResponseDTO(livro));
    }
}
