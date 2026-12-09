package com.cleanstack.api.controller;

import com.cleanstack.api.dto.DebtRequest;
import com.cleanstack.api.dto.DebtResponse;
import com.cleanstack.api.dto.StatusUpdateRequest;
import com.cleanstack.api.service.DebtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/debts")
@CrossOrigin(origins = "*")
public class DebtController {

    private final DebtService service;

    public DebtController(DebtService service) {
        this.service = service;
    }

    @GetMapping
    public List<DebtResponse> list(
        @RequestParam(required = false) String q,
        @RequestParam(required = false) String status,
        @RequestParam(required = false) String system,
        @RequestParam(required = false) String assignee
    ) {
        return service.listAll(q, status, system, assignee);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DebtResponse create(@Valid @RequestBody DebtRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public DebtResponse update(@PathVariable String id, @Valid @RequestBody DebtRequest request) {
        return service.update(id, request);
    }

    @PatchMapping("/{id}/status")
    public DebtResponse updateStatus(@PathVariable String id, @Valid @RequestBody StatusUpdateRequest request) {
        return service.updateStatus(id, request.status());
    }
}
