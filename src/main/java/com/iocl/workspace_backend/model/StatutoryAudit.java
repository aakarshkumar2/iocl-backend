package com.iocl.workspace_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "STATUTORY_AUDIT")
public class StatutoryAudit {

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
    @Column(name = "LOC_NAME") private String locationName;
    @Column(name = "AUTHORITY") private String authority;
    @Column(name = "OFFICIAL_NAME") private String officialName;
    @Column(name = "INSP_DATE") private String inspectionDate;
    @Column(name = "REMARKS", length = 1000) private String remarks;

    // Getters and Setters
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getCategory() { return category; } public void setCategory(String category) { this.category = category; }
    public String getUploadedBy() { return uploadedBy; } public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }
    public String getDepartment() { return department; } public void setDepartment(String department) { this.department = department; }
    public String getDateFrom() { return dateFrom; } public void setDateFrom(String dateFrom) { this.dateFrom = dateFrom; }
    public String getDateTo() { return dateTo; } public void setDateTo(String dateTo) { this.dateTo = dateTo; }
    public String getSrNo() { return srNo; } public void setSrNo(String srNo) { this.srNo = srNo; }
    public String getLocationName() { return locationName; } public void setLocationName(String locationName) { this.locationName = locationName; }
    public String getAuthority() { return authority; } public void setAuthority(String authority) { this.authority = authority; }
    public String getOfficialName() { return officialName; } public void setOfficialName(String officialName) { this.officialName = officialName; }
    public String getInspectionDate() { return inspectionDate; } public void setInspectionDate(String inspectionDate) { this.inspectionDate = inspectionDate; }
    public String getRemarks() { return remarks; } public void setRemarks(String remarks) { this.remarks = remarks; }
}