package dev.gabriel.biblioteca_castelo.model.emprestimo;

public enum ExemplarStatus {
    emprestado,
    disponivel,
    reservado,
    ERRO;

    public enum ErroTipo {
        NOME_INVALIDO,
        ISBN_INVALIDO,
        AUTOR_INVALIDO,
        PERDIDO_DANIFICADO
    }
}
