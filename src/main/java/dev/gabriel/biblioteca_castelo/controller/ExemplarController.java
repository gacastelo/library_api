package dev.gabriel.biblioteca_castelo.controller;

import dev.gabriel.biblioteca_castelo.model.exemplar.dto.ExemplarCreateDTO;
import dev.gabriel.biblioteca_castelo.model.exemplar.dto.ExemplarPatchDTO;
import dev.gabriel.biblioteca_castelo.model.emprestimo.ExemplarStatus;
import dev.gabriel.biblioteca_castelo.model.exemplar.dto.ExemplarResponseDTO;
import dev.gabriel.biblioteca_castelo.service.ExemplarService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exemplares")
public class ExemplarController {
    private final ExemplarService exemplarService;

    public ExemplarController(ExemplarService exemplarService) {
        this.exemplarService = exemplarService;
    }

    @PreAuthorize("hasRole('ROLE_BIBLIOTECARIO')")
    @PostMapping
    public ResponseEntity<List<ExemplarResponseDTO>> create(@RequestBody ExemplarCreateDTO dto) {
        return exemplarService.create(dto);
    }

    @GetMapping
    public ResponseEntity<Page<ExemplarResponseDTO>> get(
            @RequestParam(required = false) ExemplarStatus status,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer pageSize)
    {
        if (page == null || page < 0) {
            page = 0;
        }
        if (pageSize == null){
            pageSize = 10;
        }
        Pageable pageable = PageRequest.of(page, pageSize);
        return exemplarService.get(pageable,status);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExemplarResponseDTO> getById(@PathVariable Long id){return exemplarService.getById(id);}

    @PreAuthorize("hasRole('ROLE_BIBLIOTECARIO')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){exemplarService.deleteById(id);}

    @PreAuthorize("hasRole('ROLE_BIBLIOTECARIO')")
    @PatchMapping("/{id}")
    public ResponseEntity<ExemplarResponseDTO> patch(@PathVariable Long id, @RequestBody ExemplarPatchDTO dto) {
        return exemplarService.patch(id, dto);
    }

}
