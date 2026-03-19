package com.iocl.workspace_backend.repository;
import java.util.Optional;
import com.iocl.workspace_backend.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String> {
    // JpaRepository automatically gives us a built-in findById() method!
	Optional<Employee> findByEmpIdAndPassword(String empId, String password);
}