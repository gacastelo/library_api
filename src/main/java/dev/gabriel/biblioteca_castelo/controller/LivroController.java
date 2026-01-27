package dev.gabriel.biblioteca_castelo.controller;


import dev.gabriel.biblioteca_castelo.model.Livro;
import dev.gabriel.biblioteca_castelo.model.dto.LivroCreateDTO;
import dev.gabriel.biblioteca_castelo.model.dto.LivroPatchDTO;
import dev.gabriel.biblioteca_castelo.service.LivroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService){
        this.livroService = livroService;
    }

    @GetMapping()
    public ResponseEntity<List<Livro>> getAll(){
        return livroService.getAll();
    }

    @PostMapping
    public ResponseEntity<Livro> create(@RequestBody LivroCreateDTO dto){return livroService.save(dto);}

    @GetMapping("/{id}")
    public Optional<Livro> getById(@PathVariable Long id){return livroService.getById(id);}

    @GetMapping("/search")
    public List<Livro> getByInformation(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String isbn,
            @RequestParam(required = false) String autor)
    {return livroService.getByInformation(titulo, isbn, autor);}

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        livroService.delete(id);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Livro> put(@PathVariable Long id, @RequestBody LivroPatchDTO dto){return livroService.patch(id, dto);}
}
