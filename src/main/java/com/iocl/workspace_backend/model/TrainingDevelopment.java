package com.iocl.workspace_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "TRAINING_DEVELOPMENT")
public class TrainingDevelopment {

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
    
    @Column(name = "ACTIVITY", length = 2000) 
    private String activity;
    
    @Column(name = "DETAILS", length = 2000) 
    private String details;

    // Getters and Setters
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getCategory() { return category; } public void setCategory(String category) { this.category = category; }
    public String getUploadedBy() { return uploadedBy; } public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }
    public String getDepartment() { return department; } public void setDepartment(String department) { this.department = department; }
    public String getDateFrom() { return dateFrom; } public void setDateFrom(String dateFrom) { this.dateFrom = dateFrom; }
    public String getDateTo() { return dateTo; } public void setDateTo(String dateTo) { this.dateTo = dateTo; }
    public String getSrNo() { return srNo; } public void setSrNo(String srNo) { this.srNo = srNo; }
    public String getActivity() { return activity; } public void setActivity(String activity) { this.activity = activity; }
    public String getDetails() { return details; } public void setDetails(String details) { this.details = details; }
}