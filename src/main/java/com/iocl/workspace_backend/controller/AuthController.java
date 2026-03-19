package com.iocl.workspace_backend.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iocl.workspace_backend.dto.LoginRequest;
import com.iocl.workspace_backend.model.Employee;
import com.iocl.workspace_backend.repository.EmployeeRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200") // Connects to Angular
public class AuthController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest request) {
        
        Optional<Employee> employeeOpt = employeeRepository.findByEmpIdAndPassword(request.getEmpId(), request.getPassword());

        Map<String, Object> response = new HashMap<>();

        if (employeeOpt.isPresent()) {
            Employee emp = employeeOpt.get();
            response.put("success", true);
            response.put("empId", emp.getEmpId());
            response.put("fullName", emp.getFullName());
            response.put("department", emp.getDepartment());
            response.put("locationCode", emp.getlocCode());
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Invalid Employee ID or Password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
}