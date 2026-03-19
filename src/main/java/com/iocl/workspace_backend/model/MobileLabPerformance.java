package com.iocl.workspace_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "MOBILE_LAB_PERFORMANCE")
public class MobileLabPerformance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Metadata
    @Column(name = "CATEGORY")
    private String category;
    
    @Column(name = "UPLOADED_BY")
    private String uploadedBy;
    
    @Column(name = "DEPARTMENT")
    private String department;
    
    @Column(name = "DATE_FROM")
    private String dateFrom;
    
    @Column(name = "DATE_TO")
    private String dateTo;

    // Matrix Data
    @Column(name = "TEST_MONTH")
    private String month;

    @Column(name = "LAB_NAME")
    private String labName;

    @Column(name = "LAB_REGION")
    private String region;

    @Column(name = "IOC_RO")
    private Integer iocRo;

    @Column(name = "IOC_MS")
    private Integer iocMs;

    @Column(name = "IOC_HSD")
    private Integer iocHsd;

    @Column(name = "BPC_RO")
    private Integer bpcRo;

    @Column(name = "BPC_MS")
    private Integer bpcMs;

    @Column(name = "BPC_HSD")
    private Integer bpcHsd;

    @Column(name = "HPC_RO")
    private Integer hpcRo;

    @Column(name = "HPC_MS")
    private Integer hpcMs;

    @Column(name = "HPC_HSD")
    private Integer hpcHsd;

    @Column(name = "TOTAL_RO")
    private Integer totalRo;

    @Column(name = "TOTAL_MS")
    private Integer totalMs;

    @Column(name = "TOTAL_HSD")
    private Integer totalHsd;

    @Column(name = "FAIL_RO")
    private Integer failRo;

    @Column(name = "FAIL_MS")
    private Integer failMs;

    @Column(name = "FAIL_HSD")
    private Integer failHsd;

    // NEW: Remarks Column (Large Object for 10,000 characters)
    @Lob
    @Column(name = "REMARKS")
    private String remarks;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getUploadedBy() { return uploadedBy; }
    public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDateFrom() { return dateFrom; }
    public void setDateFrom(String dateFrom) { this.dateFrom = dateFrom; }

    public String getDateTo() { return dateTo; }
    public void setDateTo(String dateTo) { this.dateTo = dateTo; }

    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }

    public String getLabName() { return labName; }
    public void setLabName(String labName) { this.labName = labName; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public Integer getIocRo() { return iocRo; }
    public void setIocRo(Integer iocRo) { this.iocRo = iocRo; }

    public Integer getIocMs() { return iocMs; }
    public void setIocMs(Integer iocMs) { this.iocMs = iocMs; }

    public Integer getIocHsd() { return iocHsd; }
    public void setIocHsd(Integer iocHsd) { this.iocHsd = iocHsd; }

    public Integer getBpcRo() { return bpcRo; }
    public void setBpcRo(Integer bpcRo) { this.bpcRo = bpcRo; }

    public Integer getBpcMs() { return bpcMs; }
    public void setBpcMs(Integer bpcMs) { this.bpcMs = bpcMs; }

    public Integer getBpcHsd() { return bpcHsd; }
    public void setBpcHsd(Integer bpcHsd) { this.bpcHsd = bpcHsd; }

    public Integer getHpcRo() { return hpcRo; }
    public void setHpcRo(Integer hpcRo) { this.hpcRo = hpcRo; }

    public Integer getHpcMs() { return hpcMs; }
    public void setHpcMs(Integer hpcMs) { this.hpcMs = hpcMs; }

    public Integer getHpcHsd() { return hpcHsd; }
    public void setHpcHsd(Integer hpcHsd) { this.hpcHsd = hpcHsd; }

    public Integer getTotalRo() { return totalRo; }
    public void setTotalRo(Integer totalRo) { this.totalRo = totalRo; }

    public Integer getTotalMs() { return totalMs; }
    public void setTotalMs(Integer totalMs) { this.totalMs = totalMs; }

    public Integer getTotalHsd() { return totalHsd; }
    public void setTotalHsd(Integer totalHsd) { this.totalHsd = totalHsd; }

    public Integer getFailRo() { return failRo; }
    public void setFailRo(Integer failRo) { this.failRo = failRo; }

    public Integer getFailMs() { return failMs; }
    public void setFailMs(Integer failMs) { this.failMs = failMs; }

    public Integer getFailHsd() { return failHsd; }
    public void setFailHsd(Integer failHsd) { this.failHsd = failHsd; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}