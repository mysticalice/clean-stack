package com.cleanstack.api.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DebtRequest(
    @NotBlank(message = "Obrigatório")
    String title,

    String description,

    @NotBlank(message = "Obrigatório")
    String system,

    String component,

    @NotBlank(message = "Obrigatório")
    String type,

    AssigneeDto assignee,

    @Pattern(regexp = "^(A fazer|Em andamento|Concluída)$", message = "Deve ser 'A fazer', 'Em andamento' ou 'Concluída'")
    String status,

    String foundIn,

    List<String> references,

    @NotNull(message = "Obrigatório")
    @Min(value = 1, message = "Deve ser entre 1 e 5")
    @Max(value = 5, message = "Deve ser entre 1 e 5")
    Integer impact,

    @NotNull(message = "Obrigatório")
    @Min(value = 1, message = "Deve ser entre 1 e 5")
    @Max(value = 5, message = "Deve ser entre 1 e 5")
    Integer risk,

    @NotNull(message = "Obrigatório")
    @Min(value = 1, message = "Deve ser entre 1 e 5")
    @Max(value = 5, message = "Deve ser entre 1 e 5")
    Integer effort,

    @NotNull(message = "Obrigatório")
    @Min(value = 0, message = "Deve ser entre 0 e 100")
    @Max(value = 100, message = "Deve ser entre 0 e 100")
    Integer score
) {}
