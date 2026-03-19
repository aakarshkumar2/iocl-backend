package com.iocl.workspace_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "LOC_PROD_MAJOR_FAILURE")
public class LocationProductFailure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CATEGORY") private String category;
    @Column(name = "UPLOADED_BY") private String uploadedBy;
    @Column(name = "DEPARTMENT") private String department;
    @Column(name = "DATE_FROM") private String dateFrom;
    @Column(name = "DATE_TO") private String dateTo;

    // Table Data
    @Column(name = "SR_NO") private String srNo;
    @Column(name = "LOCATION") private String location;
    @Column(name = "DATE_OF_FAILURE") private String dateOfFailure;
    @Column(name = "PRODUCT") private String product;
    @Column(name = "TANK_NO") private String tankNo;
    @Column(name = "QTY_KL_MT") private String qtyKlMt;
    @Column(name = "FAILED_IN_TEST") private String failedInTest;
    @Column(name = "FAILURE_STATUS", length = 1000) private String failureStatus;

    // Getters and Setters
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getCategory() { return category; } public void setCategory(String category) { this.category = category; }
    public String getUploadedBy() { return uploadedBy; } public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }
    public String getDepartment() { return department; } public void setDepartment(String department) { this.department = department; }
    public String getDateFrom() { return dateFrom; } public void setDateFrom(String dateFrom) { this.dateFrom = dateFrom; }
    public String getDateTo() { return dateTo; } public void setDateTo(String dateTo) { this.dateTo = dateTo; }
    public String getSrNo() { return srNo; } public void setSrNo(String srNo) { this.srNo = srNo; }
    public String getLocation() { return location; } public void setLocation(String location) { this.location = location; }
    public String getDateOfFailure() { return dateOfFailure; } public void setDateOfFailure(String dateOfFailure) { this.dateOfFailure = dateOfFailure; }
    public String getProduct() { return product; } public void setProduct(String product) { this.product = product; }
    public String getTankNo() { return tankNo; } public void setTankNo(String tankNo) { this.tankNo = tankNo; }
    public String getQtyKlMt() { return qtyKlMt; } public void setQtyKlMt(String qtyKlMt) { this.qtyKlMt = qtyKlMt; }
    public String getFailedInTest() { return failedInTest; } public void setFailedInTest(String failedInTest) { this.failedInTest = failedInTest; }
    public String getFailureStatus() { return failureStatus; } public void setFailureStatus(String failureStatus) { this.failureStatus = failureStatus; }
}