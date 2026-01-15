package dev.gabriel.biblioteca_castelo.service;


import dev.gabriel.biblioteca_castelo.model.Livro;
import dev.gabriel.biblioteca_castelo.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {
    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository){
        this.livroRepository = livroRepository;
    }

    public List<Livro> getAll(){return livroRepository.findAll();}

    public Livro save(Livro livro){
        if (livro.verify()){
            return livroRepository.save(livro);
        }
        else{
            return livro;
        }
    }

    public void delete(Long id){livroRepository.deleteById(id);}

    public Optional<Livro> getById(Long id){return livroRepository.findById(id);}
    
    public List<Livro> getByInformation(String nome, String isbn, String autor){
        return livroRepository.search(nome, isbn, autor);
    }
}
