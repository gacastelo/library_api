package dev.gabriel.biblioteca_castelo.controller;

import dev.gabriel.biblioteca_castelo.model.Exemplar;
import dev.gabriel.biblioteca_castelo.model.ExemplarCreateDTO;
import dev.gabriel.biblioteca_castelo.service.ExemplarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exemplar")
public class ExemplarController {
    private final ExemplarService exemplarService;

    public ExemplarController(ExemplarService exemplarService) {
        this.exemplarService = exemplarService;
    }

    @PostMapping
    public ResponseEntity<List<Exemplar>> create(@RequestBody ExemplarCreateDTO dto){
        return exemplarService.create(dto);
    }

    @GetMapping
    public List<Exemplar> getAll(){return exemplarService.getAll();}

    @GetMapping("/{id}")
    public int count(@PathVariable Long id){return exemplarService.countExemplar(id);}

}
