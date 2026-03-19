package com.iocl.workspace_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.iocl.workspace_backend.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    // Changed from findByUsername to findByEmpId
    User findByEmpId(String empId);
}