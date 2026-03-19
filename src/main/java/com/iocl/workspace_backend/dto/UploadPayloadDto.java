package com.iocl.workspace_backend.dto;

import java.util.List;
import java.util.Map;

public class UploadPayloadDto {
    private String category;
    private String uploadedBy;
    private String department;
    private String dateFrom;
    private String dateTo;
    private List<Map<String, Object>> data;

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
    public List<Map<String, Object>> getData() { return data; }
    public void setData(List<Map<String, Object>> data) { this.data = data; }
}