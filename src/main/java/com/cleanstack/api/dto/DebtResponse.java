package com.cleanstack.api.dto;

import com.cleanstack.api.model.Debt;
import java.time.Instant;
import java.util.Collections;
import java.util.List;

public record DebtResponse(
    String id,
    String title,
    String description,
    String system,
    String component,
    String type,
    AssigneeDto assignee,
    String status,
    String foundIn,
    List<String> references,
    Integer impact,
    Integer risk,
    Integer effort,
    Integer score,
    Instant createdAt,
    Instant updatedAt
) {
    public static DebtResponse fromEntity(Debt debt) {
        AssigneeDto assigneeDto = (debt.getAssignee() != null && debt.getAssignee().getName() != null)
            ? new AssigneeDto(debt.getAssignee().getName(), debt.getAssignee().getRole())
            : null;

        List<String> refs = (debt.getReferences() != null)
            ? debt.getReferences()
            : Collections.emptyList();

        return new DebtResponse(
            debt.getId(),
            debt.getTitle(),
            debt.getDescription(),
            debt.getSystem(),
            debt.getComponent(),
            debt.getType(),
            assigneeDto,
            debt.getStatus(),
            debt.getFoundIn(),
            refs,
            debt.getImpact(),
            debt.getRisk(),
            debt.getEffort(),
            debt.getScore(),
            debt.getCreatedAt(),
            debt.getUpdatedAt()
        );
    }
}
