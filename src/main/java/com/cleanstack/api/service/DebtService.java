package com.cleanstack.api.service;

import com.cleanstack.api.dto.DebtRequest;
import com.cleanstack.api.dto.DebtResponse;
import com.cleanstack.api.exception.ResourceNotFoundException;
import com.cleanstack.api.model.Assignee;
import com.cleanstack.api.model.Debt;
import com.cleanstack.api.repository.DebtRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class DebtService {

    private final DebtRepository repository;

    public DebtService(DebtRepository repository) {
        this.repository = repository;
    }

    public List<DebtResponse> listAll(String q, String status, String system, String assignee) {
        return repository.findWithFilters(q, status, system, assignee)
                .stream()
                .map(DebtResponse::fromEntity)
                .toList();
    }

    public DebtResponse create(DebtRequest req) {
        Debt debt = new Debt();
        applyRequestToEntity(req, debt);
        return DebtResponse.fromEntity(repository.save(debt));
    }

    public DebtResponse update(String id, DebtRequest req) {
        Debt debt = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dívida não encontrada"));
        applyRequestToEntity(req, debt);
        return DebtResponse.fromEntity(repository.save(debt));
    }

    public DebtResponse updateStatus(String id, String newStatus) {
        Debt debt = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dívida não encontrada"));
        debt.setStatus(newStatus);
        return DebtResponse.fromEntity(repository.save(debt));
    }

    private void applyRequestToEntity(DebtRequest req, Debt debt) {
        debt.setTitle(req.title());
        debt.setDescription(req.description());
        debt.setSystem(req.system());
        debt.setComponent(req.component());
        debt.setType(req.type());

        if (req.assignee() != null && req.assignee().name() != null && !req.assignee().name().isBlank()) {
            debt.setAssignee(new Assignee(req.assignee().name(), req.assignee().role()));
        } else {
            debt.setAssignee(null);
        }

        debt.setStatus(req.status() != null && !req.status().isBlank() ? req.status() : "A fazer");
        debt.setFoundIn(req.foundIn());
        debt.setReferences(req.references() != null ? new ArrayList<>(req.references()) : new ArrayList<>());
        debt.setImpact(req.impact());
        debt.setRisk(req.risk());
        debt.setEffort(req.effort());
        debt.setScore(req.score());
    }
}
