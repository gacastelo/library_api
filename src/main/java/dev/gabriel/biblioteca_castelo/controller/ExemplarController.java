package dev.gabriel.biblioteca_castelo.controller;

import dev.gabriel.biblioteca_castelo.model.Exemplar;
import dev.gabriel.biblioteca_castelo.model.dto.ExemplarCreateDTO;
import dev.gabriel.biblioteca_castelo.model.dto.ExemplarPatchDTO;
import dev.gabriel.biblioteca_castelo.service.ExemplarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exemplares")
public class ExemplarController {
    private final ExemplarService exemplarService;

    public ExemplarController(ExemplarService exemplarService) {
        this.exemplarService = exemplarService;
    }

    @PostMapping
    public ResponseEntity<List<Exemplar>> create(@RequestBody ExemplarCreateDTO dto) {
        return exemplarService.create(dto);
    }

    @GetMapping
    public ResponseEntity<List<Exemplar>> getAll() {
        return exemplarService.getAll();
    }

    @GetMapping("/{livro_id}")
    public int count(@PathVariable Long livro_id) {
        return exemplarService.countExemplar(livro_id);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Exemplar> patch(@PathVariable Long id, @RequestBody ExemplarPatchDTO dto) {
        return exemplarService.patch(id, dto);
    }

}
