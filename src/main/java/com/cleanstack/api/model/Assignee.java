package com.cleanstack.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Assignee {

    @Column(name = "assignee_name", length = 100)
    private String name;

    @Column(name = "assignee_role", length = 100)
    private String role;

    public Assignee() {}

    public Assignee(String name, String role) {
        this.name = name;
        this.role = role;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
