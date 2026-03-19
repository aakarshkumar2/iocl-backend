package com.iocl.workspace_backend.repository;

import com.iocl.workspace_backend.model.TrainingDevelopment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainingDevelopmentRepository extends JpaRepository<TrainingDevelopment, Long> {
    List<TrainingDevelopment> findByCategory(String category);

    @Modifying
    @Query("DELETE FROM TrainingDevelopment t WHERE t.category = :category AND t.dateFrom = :dateFrom AND t.dateTo = :dateTo")
    void overwriteOldData(@Param("category") String category, @Param("dateFrom") String dateFrom, @Param("dateTo") String dateTo);
}