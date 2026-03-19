package com.iocl.workspace_backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "iocl_qc_requests")
public class QcRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sample_id")
    private String sampleId;

    @Column(name = "product_type")
    private String productType;

    @Column(name = "test_required")
    private String testRequired;

    private String priority;
    
    private String remarks;

    @Column(name = "emp_id")
    private String empId;

    // The newly added Status field, defaulting to 'Pending'
    @Column(name = "status")
    private String status = "Pending";

    // --- Standard Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSampleId() { return sampleId; }
    public void setSampleId(String sampleId) { this.sampleId = sampleId; }

    public String getProductType() { return productType; }
    public void setProductType(String productType) { this.productType = productType; }

    public String getTestRequired() { return testRequired; }
    public void setTestRequired(String testRequired) { this.testRequired = testRequired; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    // Getters and Setters for the new Status field
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}