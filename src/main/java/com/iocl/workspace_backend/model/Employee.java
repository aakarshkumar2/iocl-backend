package com.iocl.workspace_backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "EMPLOYEES") // Change this if your Oracle table name is different
public class Employee {

    @Id
    @Column(name = "EMP_ID")
    private String empId;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "FULL_NAME")
    private String fullName;

    @Column(name = "DEPARTMENT")
    private String department;
    
    @Column(name = "LOC_CODE")
    private String locCode;

    // Getters and Setters
    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public String getlocCode() { return locCode; }
    public void setlocCode(String locCode) { this.locCode = locCode; }
}