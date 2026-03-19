package com.iocl.workspace_backend.repository;

import com.iocl.workspace_backend.model.MajorHighlights;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MajorHighlightsRepository extends JpaRepository<MajorHighlights, Long> {
    List<MajorHighlights> findByCategory(String category);

    @Modifying
    @Query("DELETE FROM MajorHighlights m WHERE m.category = :category AND m.dateFrom = :dateFrom AND m.dateTo = :dateTo")
    void overwriteOldData(@Param("category") String category, @Param("dateFrom") String dateFrom, @Param("dateTo") String dateTo);
}