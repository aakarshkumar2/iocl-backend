package com.iocl.workspace_backend.repository;

import com.iocl.workspace_backend.model.StatutoryAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StatutoryAuditRepository extends JpaRepository<StatutoryAudit, Long> {
    List<StatutoryAudit> findByCategory(String category);

    @Modifying
    @Query("DELETE FROM StatutoryAudit s WHERE s.category = :category AND s.dateFrom = :dateFrom AND s.dateTo = :dateTo")
    void overwriteOldData(@Param("category") String category, @Param("dateFrom") String dateFrom, @Param("dateTo") String dateTo);
}