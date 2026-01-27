package dev.gabriel.biblioteca_castelo.model.enums;

public enum ExemplarStatus {
    EMPRESTADO,
    DISPONIVEL,
    RESERVADO,
    ERRO;

    public enum ErroTipo {
        NOME_INVALIDO,
        ISBN_INVALIDO,
        AUTOR_INVALIDO,
        PERDIDO_DANIFICADO
    }
}
