package dev.gabriel.biblioteca_castelo.model.dto;

import dev.gabriel.biblioteca_castelo.model.enums.ExemplarStatus;
import lombok.Getter;

@Getter
public class ExemplarPatchDTO {
    ExemplarStatus status;
}
