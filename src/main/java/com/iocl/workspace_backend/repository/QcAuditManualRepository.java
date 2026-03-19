package com.iocl.workspace_backend.repository;

import com.iocl.workspace_backend.model.QcAuditManual;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface QcAuditManualRepository extends JpaRepository<QcAuditManual, Long> {
    
    List<QcAuditManual> findByCategory(String category);

    @Transactional
    @Modifying
    @Query("DELETE FROM QcAuditManual q WHERE q.category = :category AND q.dateFrom = :dateFrom AND q.dateTo = :dateTo")
    void overwriteOldData(@Param("category") String category, @Param("dateFrom") String dateFrom, @Param("dateTo") String dateTo);
}