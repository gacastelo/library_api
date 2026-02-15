package dev.gabriel.biblioteca_castelo.controller;


import dev.gabriel.biblioteca_castelo.model.livro.dto.LivroCreateDTO;
import dev.gabriel.biblioteca_castelo.model.livro.dto.LivroPatchDTO;
import dev.gabriel.biblioteca_castelo.model.livro.dto.LivroResponseDTO;
import dev.gabriel.biblioteca_castelo.service.LivroService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @PreAuthorize("hasRole('ROLE_BIBLIOTECARIO')")
    @PostMapping
    public ResponseEntity<LivroResponseDTO> create(@RequestBody LivroCreateDTO dto) {
        return livroService.save(dto);
    }

    @GetMapping
    public ResponseEntity<Page<LivroResponseDTO>> get(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String isbn,
            @RequestParam(required = false) String autor,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer pageSize
    ) {
        if (page == null || page < 0) {
            page = 0;
        }
        if (pageSize == null) {
            pageSize = 10;
        }
        Pageable pageable = PageRequest.of(page, pageSize);

        return livroService.get(pageable, titulo, isbn, autor);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroResponseDTO> getById(@PathVariable Long id) {
        return livroService.getById(id);
    }

    @PreAuthorize("hasRole('ROLE_BIBLIOTECARIO')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        livroService.delete(id);
    }

    @PreAuthorize("hasRole('ROLE_BIBLIOTECARIO')")
    @PatchMapping("/{id}")
    public ResponseEntity<LivroResponseDTO> patch(@PathVariable Long id, @RequestBody LivroPatchDTO dto) {
        return livroService.patch(id, dto);
    }
}
