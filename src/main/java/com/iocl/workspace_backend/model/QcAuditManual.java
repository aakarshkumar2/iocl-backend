package com.iocl.workspace_backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "QC_AUDITS_MANUAL")
public class QcAuditManual {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CATEGORY") private String category;
    @Column(name = "UPLOADED_BY") private String uploadedBy;
    @Column(name = "UPLOAD_DEPT") private String department;
    @Column(name = "UPLOAD_DATE") private LocalDateTime uploadDate = LocalDateTime.now();

    @Column(name = "DATE_FROM") private String dateFrom;
    @Column(name = "DATE_TO") private String dateTo;
    @Column(name = "MANUAL_DATA_REGION") private String manualDataRegion;
    @Column(name = "AVIATION_QC3_MANUAL") private Integer aviationQc3Manual;
    @Column(name = "NON_AVIATION_QC4_MANUAL") private Integer nonAviationQc4Manual;
    @Column(name = "AVIATION_LABS_14D") private Integer aviationLabs14d;
    @Column(name = "REMARKS", length = 500) private String remarks;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getUploadedBy() { return uploadedBy; }
    public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public LocalDateTime getUploadDate() { return uploadDate; }
    public void setUploadDate(LocalDateTime uploadDate) { this.uploadDate = uploadDate; }
    public String getDateFrom() { return dateFrom; }
    public void setDateFrom(String dateFrom) { this.dateFrom = dateFrom; }
    public String getDateTo() { return dateTo; }
    public void setDateTo(String dateTo) { this.dateTo = dateTo; }
    public String getManualDataRegion() { return manualDataRegion; }
    public void setManualDataRegion(String manualDataRegion) { this.manualDataRegion = manualDataRegion; }
    public Integer getAviationQc3Manual() { return aviationQc3Manual; }
    public void setAviationQc3Manual(Integer aviationQc3Manual) { this.aviationQc3Manual = aviationQc3Manual; }
    public Integer getNonAviationQc4Manual() { return nonAviationQc4Manual; }
    public void setNonAviationQc4Manual(Integer nonAviationQc4Manual) { this.nonAviationQc4Manual = nonAviationQc4Manual; }
    public Integer getAviationLabs14d() { return aviationLabs14d; }
    public void setAviationLabs14d(Integer aviationLabs14d) { this.aviationLabs14d = aviationLabs14d; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}