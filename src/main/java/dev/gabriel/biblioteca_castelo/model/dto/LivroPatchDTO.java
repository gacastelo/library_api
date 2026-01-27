package dev.gabriel.biblioteca_castelo.model.dto;

import lombok.Getter;

import static dev.gabriel.biblioteca_castelo.utils.GFG.isValidISBN;

@Getter
public class LivroPatchDTO {
    private String titulo;
    private String isbn;
    private String autor;

    public boolean isIsbnValid(){
        if(this.isbn != null){
            return isValidISBN(this.isbn);
        }
        else {
            // se não tiver isbn é valido
            return true;
        }
    }
}