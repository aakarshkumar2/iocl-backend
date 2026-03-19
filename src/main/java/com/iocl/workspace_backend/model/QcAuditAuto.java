package com.iocl.workspace_backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "QC_AUDITS_AUTO")
public class QcAuditAuto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CATEGORY") private String category;
    @Column(name = "UPLOADED_BY") private String uploadedBy;
    @Column(name = "UPLOAD_DEPT") private String department;
    @Column(name = "UPLOAD_DATE") private LocalDateTime uploadDate = LocalDateTime.now();
    
    @Column(name = "DATE_FROM") private String dateFrom;
    @Column(name = "DATE_TO") private String dateTo;

    @Column(name = "DEPT") private String dept;
    @Column(name = "REPORT_NUM") private String reportNum;
    @Column(name = "INSP_TYPE") private String inspType;
    @Column(name = "LOC_CODE") private String locCode;
    @Column(name = "LOCATION") private String location;
    @Column(name = "INSPECTING_OFFICER") private String inspectingOfficer;
    @Column(name = "LOCATION_TYPE") private String locationType;
    @Column(name = "REPORT_STATUS") private String reportStatus;
    @Column(name = "INDEX_PERCENT") private String indexPercent; 
    @Column(name = "TOTAL_POINTS") private String totalPoints;
    @Column(name = "TOTAL_COMPLIED") private String totalComplied;
    @Column(name = "TOTAL_PENDING") private String totalPending;
    @Column(name = "INSP_DATE") private String inspDate;
    @Column(name = "STATE") private String state;
    @Column(name = "REGION") private String region;
    @Column(name = "DYNAMIC_INDEX") private String dynamicIndex;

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
    public String getDept() { return dept; }
    public void setDept(String dept) { this.dept = dept; }
    public String getReportNum() { return reportNum; }
    public void setReportNum(String reportNum) { this.reportNum = reportNum; }
    public String getInspType() { return inspType; }
    public void setInspType(String inspType) { this.inspType = inspType; }
    public String getLocCode() { return locCode; }
    public void setLocCode(String locCode) { this.locCode = locCode; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getInspectingOfficer() { return inspectingOfficer; }
    public void setInspectingOfficer(String inspectingOfficer) { this.inspectingOfficer = inspectingOfficer; }
    public String getLocationType() { return locationType; }
    public void setLocationType(String locationType) { this.locationType = locationType; }
    public String getReportStatus() { return reportStatus; }
    public void setReportStatus(String reportStatus) { this.reportStatus = reportStatus; }
    public String getIndexPercent() { return indexPercent; }
    public void setIndexPercent(String indexPercent) { this.indexPercent = indexPercent; }
    public String getTotalPoints() { return totalPoints; }
    public void setTotalPoints(String totalPoints) { this.totalPoints = totalPoints; }
    public String getTotalComplied() { return totalComplied; }
    public void setTotalComplied(String totalComplied) { this.totalComplied = totalComplied; }
    public String getTotalPending() { return totalPending; }
    public void setTotalPending(String totalPending) { this.totalPending = totalPending; }
    public String getInspDate() { return inspDate; }
    public void setInspDate(String inspDate) { this.inspDate = inspDate; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getDynamicIndex() { return dynamicIndex; }
    public void setDynamicIndex(String dynamicIndex) { this.dynamicIndex = dynamicIndex; }
}