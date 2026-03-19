package com.iocl.workspace_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.iocl.workspace_backend.model.QcRequest;

@Repository
public interface QcRequestRepository extends JpaRepository<QcRequest, Long> {
    // Spring Boot automatically handles all the basic saving and searching for us!
}