package com.cleanstack.api.repository;

import com.cleanstack.api.model.Debt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DebtRepository extends JpaRepository<Debt, String> {

    @Query("""
        SELECT d FROM Debt d
        WHERE (:q IS NULL OR :q = '' OR LOWER(d.title) LIKE LOWER(CONCAT('%', :q, '%')) OR LOWER(d.description) LIKE LOWER(CONCAT('%', :q, '%')))
          AND (:status IS NULL OR :status = '' OR d.status = :status)
          AND (:system IS NULL OR :system = '' OR d.system = :system)
          AND (:assignee IS NULL OR :assignee = '' OR d.assignee.name = :assignee)
        ORDER BY d.score DESC, d.createdAt DESC
    """)
    List<Debt> findWithFilters(
        @Param("q") String q,
        @Param("status") String status,
        @Param("system") String system,
        @Param("assignee") String assignee
    );
}
