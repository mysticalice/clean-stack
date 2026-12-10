package com.cleanstack.api.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "debts")
public class Debt {

    @Id
    @Column(length = 50)
    private String id;

    @Column(length = 150, nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "`system`", length = 100, nullable = false)
    private String system;

    @Column(length = 100)
    private String component;

    @Column(length = 60, nullable = false)
    private String type;

    @Embedded
    private Assignee assignee;

    @Column(length = 30, nullable = false)
    private String status;

    @Column(name = "found_in", length = 60)
    private String foundIn;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "debt_references", joinColumns = @JoinColumn(name = "debt_id"))
    @Column(name = "url", length = 255, nullable = false)
    private List<String> references = new ArrayList<>();

    @Column(nullable = false)
    private Integer impact;

    @Column(nullable = false)
    private Integer risk;

    @Column(nullable = false)
    private Integer effort;

    @Column(nullable = false)
    private Integer score;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(name = "resolved_at")
    private Instant resolvedAt;


    @PrePersist
    public void prePersist() {
        if (this.id == null || this.id.isBlank()) {
            this.id = "d_" + UUID.randomUUID().toString().substring(0, 8);
        }
        if (this.status == null || this.status.isBlank()) {
            this.status = "A fazer";
        }
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSystem() { return system; }
    public void setSystem(String system) { this.system = system; }

    public String getComponent() { return component; }
    public void setComponent(String component) { this.component = component; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Assignee getAssignee() { return assignee; }
    public void setAssignee(Assignee assignee) { this.assignee = assignee; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFoundIn() { return foundIn; }
    public void setFoundIn(String foundIn) { this.foundIn = foundIn; }

    public List<String> getReferences() { return references; }
    public void setReferences(List<String> references) {
        this.references = (references != null) ? references : new ArrayList<>();
    }

    public Integer getImpact() { return impact; }
    public void setImpact(Integer impact) { this.impact = impact; }

    public Integer getRisk() { return risk; }
    public void setRisk(Integer risk) { this.risk = risk; }

    public Integer getEffort() { return effort; }
    public void setEffort(Integer effort) { this.effort = effort; }

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }

    public Instant getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(Instant resolvedAt) { this.resolvedAt = resolvedAt; }

    
} 