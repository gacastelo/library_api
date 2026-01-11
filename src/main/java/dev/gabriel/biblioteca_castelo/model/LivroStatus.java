package dev.gabriel.biblioteca_castelo.model;

public enum LivroStatus {
    EMPRESTADO,
    DISPONIVEL,
    RESERVADO,
    ERRO;

    public enum ErroTipo {
        NOME_INVALIDO,
        ISBN_INVALIDO,
        PRECO_INVALIDO
    }
}
