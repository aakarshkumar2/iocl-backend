package com.iocl.workspace_backend.repository;

import com.iocl.workspace_backend.model.LocationProductFailure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LocationProductFailureRepository extends JpaRepository<LocationProductFailure, Long> {
    List<LocationProductFailure> findByCategory(String category);

    @Modifying
    @Query("DELETE FROM LocationProductFailure l WHERE l.category = :category AND l.dateFrom = :dateFrom AND l.dateTo = :dateTo")
    void overwriteOldData(@Param("category") String category, @Param("dateFrom") String dateFrom, @Param("dateTo") String dateTo);
}