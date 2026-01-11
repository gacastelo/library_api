package dev.gabriel.biblioteca_castelo.service;


import dev.gabriel.biblioteca_castelo.model.Livro;
import dev.gabriel.biblioteca_castelo.model.LivroStatus;
import dev.gabriel.biblioteca_castelo.repository.LivroRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.View;

import java.util.List;

@Service
public class LivroService {
    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository, View error){
        this.livroRepository = livroRepository;
    }

    public List<Livro> getAll(){return livroRepository.findAll();}

    public Livro save(Livro livro){
        if (livro.verify()){
            livro.setStatus(LivroStatus.DISPONIVEL);
            return livroRepository.save(livro);
        }
        else{
            livro.setStatus(LivroStatus.ERRO);
            return livro;
        }
    }

    public void delete(Long id){livroRepository.deleteById(id);}


}
