package com.iocl.workspace_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "MAJOR_HIGHLIGHTS")
public class MajorHighlights {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CATEGORY") private String category;
    @Column(name = "UPLOADED_BY") private String uploadedBy;
    @Column(name = "DEPARTMENT") private String department;
    @Column(name = "DATE_FROM") private String dateFrom;
    @Column(name = "DATE_TO") private String dateTo;

    // This CLOB column will store the massive JSON payload of the entire Word form natively!
    @Lob
    @Column(name = "FORM_DATA", columnDefinition = "CLOB")
    private String formData;

    // Getters and Setters
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getCategory() { return category; } public void setCategory(String category) { this.category = category; }
    public String getUploadedBy() { return uploadedBy; } public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }
    public String getDepartment() { return department; } public void setDepartment(String department) { this.department = department; }
    public String getDateFrom() { return dateFrom; } public void setDateFrom(String dateFrom) { this.dateFrom = dateFrom; }
    public String getDateTo() { return dateTo; } public void setDateTo(String dateTo) { this.dateTo = dateTo; }
    public String getFormData() { return formData; } public void setFormData(String formData) { this.formData = formData; }
}