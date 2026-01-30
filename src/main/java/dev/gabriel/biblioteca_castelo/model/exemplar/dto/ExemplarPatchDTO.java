package dev.gabriel.biblioteca_castelo.model.exemplar.dto;

import dev.gabriel.biblioteca_castelo.model.emprestimo.ExemplarStatus;
import lombok.Getter;

@Getter
public class ExemplarPatchDTO {
    private ExemplarStatus status;
}
