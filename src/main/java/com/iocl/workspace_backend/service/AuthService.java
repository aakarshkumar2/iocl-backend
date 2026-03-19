package com.iocl.workspace_backend.service; // Ensure this matches your package name exactly

import com.iocl.workspace_backend.model.Employee;
import com.iocl.workspace_backend.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Map<String, Object> authenticate(String empId, String password) {
        // Ask the repository to find the employee in the database
        Optional<Employee> employeeOpt = employeeRepository.findById(empId);

        // Check if the employee exists AND the password matches
        if (employeeOpt.isPresent()) {
            Employee employee = employeeOpt.get();
            
            if (employee.getPassword().equals(password)) {
                // Success! Package the data to send back to the Controller
                Map<String, Object> responseData = new HashMap<>();
                responseData.put("message", "Success");
                responseData.put("fullName", employee.getFullName());
                responseData.put("department", employee.getDepartment());
                return responseData;
            }
        }
        
        // Return null if the login fails
        return null; 
    }
}