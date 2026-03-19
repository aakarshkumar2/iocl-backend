package com.iocl.workspace_backend.repository;

import com.iocl.workspace_backend.model.RonSampleTesting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RonSampleTestingRepository extends JpaRepository<RonSampleTesting, Long> {
    
    List<RonSampleTesting> findByCategory(String category);

    @Modifying
    @Query("DELETE FROM RonSampleTesting r WHERE r.category = :category AND r.dateFrom = :dateFrom AND r.dateTo = :dateTo")
    void overwriteOldData(@Param("category") String category, @Param("dateFrom") String dateFrom, @Param("dateTo") String dateTo);
}