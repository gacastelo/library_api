package dev.gabriel.biblioteca_castelo.model;

public enum LivroStatus {
    SUCESSO,
    ERRO;

    public enum ErroTipo {
        NOME_INVALIDO,
        ISBN_INVALIDO,
        AUTOR_INVALIDO
    }
}
