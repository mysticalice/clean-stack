package com.cleanstack.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record StatusUpdateRequest(
    @NotBlank(message = "Obrigatório")
    @Pattern(regexp = "^(A fazer|Em andamento|Concluída)$", message = "Deve ser 'A fazer', 'Em andamento' ou 'Concluída'")
    String status
) {}
