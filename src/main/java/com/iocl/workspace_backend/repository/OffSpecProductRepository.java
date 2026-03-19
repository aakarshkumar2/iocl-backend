package com.iocl.workspace_backend.repository;

import com.iocl.workspace_backend.model.OffSpecProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OffSpecProductRepository extends JpaRepository<OffSpecProduct, Long> {
    List<OffSpecProduct> findByCategory(String category);

    @Modifying
    @Query("DELETE FROM OffSpecProduct o WHERE o.category = :category AND o.dateFrom = :dateFrom AND o.dateTo = :dateTo")
    void overwriteOldData(@Param("category") String category, @Param("dateFrom") String dateFrom, @Param("dateTo") String dateTo);
}