package dev.gabriel.biblioteca_castelo.controller;


import dev.gabriel.biblioteca_castelo.model.Livro;
import dev.gabriel.biblioteca_castelo.service.LivroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/livro")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService){
        this.livroService = livroService;
    }

    @GetMapping
    public List<Livro> getAll(){
        return livroService.getAll();
    }

    @PostMapping
    public Livro create(@RequestBody Livro livro){
        return livroService.save(livro);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){ livroService.delete(id);}

}
