package com.iocl.workspace_backend.repository;

import com.iocl.workspace_backend.model.MobileLabPerformance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MobileLabPerformanceRepository extends JpaRepository<MobileLabPerformance, Long> {
    
    List<MobileLabPerformance> findByCategory(String category);

    // Safeguard to prevent duplicating a month if they upload the same month twice
    @Modifying
    @Query("DELETE FROM MobileLabPerformance m WHERE m.category = :category AND m.dateFrom = :dateFrom AND m.dateTo = :dateTo")
    void overwriteOldData(@Param("category") String category, @Param("dateFrom") String dateFrom, @Param("dateTo") String dateTo);
}