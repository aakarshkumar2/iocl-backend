package com.iocl.workspace_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "RON_SAMPLE_TESTING")
public class RonSampleTesting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Metadata
    @Column(name = "CATEGORY") private String category;
    @Column(name = "UPLOADED_BY") private String uploadedBy;
    @Column(name = "DEPARTMENT") private String department;
    @Column(name = "DATE_FROM") private String dateFrom;
    @Column(name = "DATE_TO") private String dateTo;

    // The 67 Columns (Saved as Strings to prevent Excel formatting errors)
    @Column(name = "LAB_SR_NO") private String labSrNo;
    @Column(name = "LAB_PLANT_CODE") private String labPlantCode;
    @Column(name = "NAME_OF_TEST_LAB") private String nameOfTestLaboratory;
    @Column(name = "MATERIAL") private String material;
    @Column(name = "MATERIAL_DESC") private String materialDescription;
    @Column(name = "DATE_RECEIPT_LAB") private String dateOfReceiptInLab;
    @Column(name = "TIME_RECEIPT_LAB") private String timeOfReceiptInLab;
    @Column(name = "SAMPLE_DRAWN_BY") private String sampleDrawnForwardedBy;
    @Column(name = "NAME_SAMPLE_DRAWN") private String nameOfSampleDrawnForwardedBy;
    @Column(name = "DATE_SAMPLING") private String dateOfSampling;
    @Column(name = "SAMPLE_DRAWN_TIME") private String sampleDrawnTime;
    @Column(name = "SOURCE_CUSTOMER") private String sourceOfSampleCustomer;
    @Column(name = "NAME_SOURCE") private String nameOfSourceCustomer;
    @Column(name = "TANK_NUMBER") private String tankNumber;
    @Column(name = "TYPE_OF_SAMPLE") private String typeOfSample;
    @Column(name = "QTY_SUBMITTED") private String qtyOfSampleSubmitted;
    @Column(name = "QTY_IN_STORAGE") private String qtyInStorage;
    @Column(name = "NO_OF_CONTAINERS") private String noOfContainers;
    @Column(name = "MEASURING_UNIT") private String measuringUnit;
    @Column(name = "BATCH_NUMBER") private String batchNumber;
    @Column(name = "TEST_REQUIRED") private String testRequired;
    @Column(name = "REASON_TESTING") private String reasonForTesting;
    @Column(name = "NOTE", length = 1000) private String note;
    @Column(name = "INVOICE_CODE") private String invoiceCodeNo;
    @Column(name = "RO_NAME") private String retailOutletName;
    @Column(name = "OIL_COMPANY_NAME") private String oilCompanyName;
    @Column(name = "SUPPLY_LOCATION") private String supplyLocation;
    @Column(name = "SUPPLY_LOC_TANK") private String supplyLocationTankNoBayNo;
    @Column(name = "TANK_LORRY_NO") private String tankLorryNo;
    @Column(name = "RO_TANK_NO") private String roTankNo;
    @Column(name = "RO_DISPENSING_UNIT") private String roDispensingUnit;
    @Column(name = "REC_DENSITY") private String recordedDensity;
    @Column(name = "OBS_DENSITY") private String observedDensity;
    @Column(name = "DATE_LAST_RECEIPT") private String dateOfLastReceipt;
    @Column(name = "TT_NO_LAST_RECEIPT") private String ttNoOfLastReceipt;
    @Column(name = "LOC_LAST_RECEIPT") private String locationOfLastReceipt;
    @Column(name = "DISP_TEST_REPORT") private String dispatchingTestReportNo;
    @Column(name = "SKO_FLASH_POINT") private String skoFlashPoint;
    @Column(name = "SEAL_NO_OUTER") private String sealNoOuter;
    @Column(name = "SEAL_NO_INNER") private String sealNoInner;
    @Column(name = "CREATED_BY") private String createdBy;
    @Column(name = "NAME_CREATED_BY") private String nameOfCreatedBy;
    @Column(name = "CREATED_ON") private String createdOn;
    @Column(name = "CREATED_AT") private String createdAt;
    @Column(name = "CREATED_BY_PLANT") private String createdByPlant;
    @Column(name = "APP_REJ_BY") private String approvedRejectedBy;
    @Column(name = "NAME_APP_REJ_BY") private String nameOfApprovedRejectedBy;
    @Column(name = "APP_REJ_ON") private String approvedRejectedOn;
    @Column(name = "APP_REJ_AT") private String approvedRejectedAt;
    @Column(name = "APP_REJ_STATUS") private String approvedRejectionStatus;
    @Column(name = "APP_REJ_REM", length = 2000) private String approvedRejectionCarryForwardRem;
    @Column(name = "CARRY_FWD_DATE") private String carryFowardDate;
    @Column(name = "CARRY_FWD_BY") private String carryFowardBy;
    @Column(name = "NAME_CARRY_FWD_BY") private String nameOfCarryFowardBy;
    @Column(name = "CARRY_FWD_AT") private String carryFowardAt;
    @Column(name = "LOT_START_DATE") private String lotStartDate;
    @Column(name = "INSPECTION_LOT") private String inspectionLot;
    @Column(name = "USAGE_DEC_STATUS") private String usageDecisionStatus;
    @Column(name = "USAGE_DEC_BY") private String usageDecisionBy;
    @Column(name = "NAME_USAGE_DEC_BY") private String nameOfUsageDecisionBy;
    @Column(name = "USAGE_DEC_ON") private String usageDecisionOn;
    @Column(name = "USAGE_DEC_AT") private String usageDecisionAt;
    @Column(name = "ALLOCATED_TO") private String allocatedTo;
    @Column(name = "EMPLOYEE_NAME") private String employeeName;
    @Column(name = "ALLOCATED_BY") private String allocatedBy;
    @Column(name = "ALLOCATED_ON") private String allocatedOn;
    @Column(name = "ALLOCATED_AT") private String allocatedAt;

    // Fast Getters and Setters
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getCategory() { return category; } public void setCategory(String category) { this.category = category; }
    public String getUploadedBy() { return uploadedBy; } public void setUploadedBy(String uploadedBy) { this.uploadedBy = uploadedBy; }
    public String getDepartment() { return department; } public void setDepartment(String department) { this.department = department; }
    public String getDateFrom() { return dateFrom; } public void setDateFrom(String dateFrom) { this.dateFrom = dateFrom; }
    public String getDateTo() { return dateTo; } public void setDateTo(String dateTo) { this.dateTo = dateTo; }
    
 // --- Add these 3 missing getters for the MPR Calculation! ---
    public String getTestRequired() { return testRequired; }
    public String getUsageDecisionStatus() { return usageDecisionStatus; }
    public String getUsageDecisionOn() { return usageDecisionOn; }
    // ------------------------------------------------------------
    // Helper method to dynamically set the 67 columns from your Excel file
    public void setDynamicField(String headerName, String value) {
        if(value == null || value.equals("null")) value = "";
        switch (headerName) {
            case "Lab Sr. No.": this.labSrNo = value; break;
            case "Lab Plant Code": this.labPlantCode = value; break;
            case "Name of Test Laboratory": this.nameOfTestLaboratory = value; break;
            case "Material": this.material = value; break;
            case "Material Description": this.materialDescription = value; break;
            case "Date of Receipt in Lab": this.dateOfReceiptInLab = value; break;
            case "Time of Receipt in Lab": this.timeOfReceiptInLab = value; break;
            case "Sample Drawn/Forwarded By": this.sampleDrawnForwardedBy = value; break;
            case "Name of Sample Drawn/Forwarded By": this.nameOfSampleDrawnForwardedBy = value; break;
            case "Date of Sampling": this.dateOfSampling = value; break;
            case "Sample Drawn Time": this.sampleDrawnTime = value; break;
            case "Source of Sample/Customer": this.sourceOfSampleCustomer = value; break;
            case "Name of Source/Customer": this.nameOfSourceCustomer = value; break;
            case "Tank Number": this.tankNumber = value; break;
            case "Type of Sample": this.typeOfSample = value; break;
            case "Qty. of Sample Submitted(L)": this.qtyOfSampleSubmitted = value; break;
            case "Qty. in Storage (KL)": this.qtyInStorage = value; break;
            case "No. of Containers": this.noOfContainers = value; break;
            case "Measuring Unit": this.measuringUnit = value; break;
            case "Batch Number": this.batchNumber = value; break;
            case "Test Required": this.testRequired = value; break;
            case "Reason for Testing": this.reasonForTesting = value; break;
            case "Note": this.note = value; break;
            case "Invoice/Code No.": this.invoiceCodeNo = value; break;
            case "Retail Outlet Name": this.retailOutletName = value; break;
            case "Oil Company Name": this.oilCompanyName = value; break;
            case "Supply Location": this.supplyLocation = value; break;
            case "Supply Location Tank No./Bay No.": this.supplyLocationTankNoBayNo = value; break;
            case "Tank Lorry No.": this.tankLorryNo = value; break;
            case "RO Tank No.": this.roTankNo = value; break;
            case "RO Dispensing Unit": this.roDispensingUnit = value; break;
            case "Recorded Density @15 Deg. C": this.recordedDensity = value; break;
            case "Observed Density @15 Deg. C": this.observedDensity = value; break;
            case "Date of Last Receipt": this.dateOfLastReceipt = value; break;
            case "TT No. of Last Receipt": this.ttNoOfLastReceipt = value; break;
            case "Location of Last Receipt": this.locationOfLastReceipt = value; break;
            case "Dispatching Test Report No.": this.dispatchingTestReportNo = value; break;
            case "SKO Flash Point Deg. C": this.skoFlashPoint = value; break;
            case "Seal No. (Outer)": this.sealNoOuter = value; break;
            case "Seal No. (Inner)": this.sealNoInner = value; break;
            case "Created By": this.createdBy = value; break;
            case "Name of Created By": this.nameOfCreatedBy = value; break;
            case "Created On": this.createdOn = value; break;
            case "Created At": this.createdAt = value; break;
            case "Created By Plant": this.createdByPlant = value; break;
            case "Approved/Rejected By": this.approvedRejectedBy = value; break;
            case "Name of Approved/Rejected By": this.nameOfApprovedRejectedBy = value; break;
            case "Approved/Rejected On": this.approvedRejectedOn = value; break;
            case "Approved/Rejected At": this.approvedRejectedAt = value; break;
            case "Approved/Rejection Status": this.approvedRejectionStatus = value; break;
            case "Approved/Rejection/Carry Forward Rem.": this.approvedRejectionCarryForwardRem = value; break;
            case "Carry Foward Date": this.carryFowardDate = value; break;
            case "Carry Foward By": this.carryFowardBy = value; break;
            case "Name of Carry Foward By": this.nameOfCarryFowardBy = value; break;
            case "Carry Foward At": this.carryFowardAt = value; break;
            case "Lot Start Date": this.lotStartDate = value; break;
            case "Inspection Lot": this.inspectionLot = value; break;
            case "Usage Decision Status": this.usageDecisionStatus = value; break;
            case "Usage Decision By": this.usageDecisionBy = value; break;
            case "Name of Usage Decision By": this.nameOfUsageDecisionBy = value; break;
            case "Usage Decision On": this.usageDecisionOn = value; break;
            case "Usage Decision At": this.usageDecisionAt = value; break;
            case "Allocated to": this.allocatedTo = value; break;
            case "Employee Name": this.employeeName = value; break;
            case "Allocated by": this.allocatedBy = value; break;
            case "Allocated on": this.allocatedOn = value; break;
            case "Allocated at": this.allocatedAt = value; break;
        }
    }
    
    public String getLabSrNo() {
		return labSrNo;
	}
	public void setLabSrNo(String labSrNo) {
		this.labSrNo = labSrNo;
	}
	public String getLabPlantCode() {
		return labPlantCode;
	}
	public void setLabPlantCode(String labPlantCode) {
		this.labPlantCode = labPlantCode;
	}
	public String getNameOfTestLaboratory() {
		return nameOfTestLaboratory;
	}
	public void setNameOfTestLaboratory(String nameOfTestLaboratory) {
		this.nameOfTestLaboratory = nameOfTestLaboratory;
	}
	public String getMaterial() {
		return material;
	}
	public void setMaterial(String material) {
		this.material = material;
	}
	public String getMaterialDescription() {
		return materialDescription;
	}
	public void setMaterialDescription(String materialDescription) {
		this.materialDescription = materialDescription;
	}
	public String getDateOfReceiptInLab() {
		return dateOfReceiptInLab;
	}
	public void setDateOfReceiptInLab(String dateOfReceiptInLab) {
		this.dateOfReceiptInLab = dateOfReceiptInLab;
	}
	public String getTimeOfReceiptInLab() {
		return timeOfReceiptInLab;
	}
	public void setTimeOfReceiptInLab(String timeOfReceiptInLab) {
		this.timeOfReceiptInLab = timeOfReceiptInLab;
	}
	public String getSampleDrawnForwardedBy() {
		return sampleDrawnForwardedBy;
	}
	public void setSampleDrawnForwardedBy(String sampleDrawnForwardedBy) {
		this.sampleDrawnForwardedBy = sampleDrawnForwardedBy;
	}
	public String getNameOfSampleDrawnForwardedBy() {
		return nameOfSampleDrawnForwardedBy;
	}
	public void setNameOfSampleDrawnForwardedBy(String nameOfSampleDrawnForwardedBy) {
		this.nameOfSampleDrawnForwardedBy = nameOfSampleDrawnForwardedBy;
	}
	public String getDateOfSampling() {
		return dateOfSampling;
	}
	public void setDateOfSampling(String dateOfSampling) {
		this.dateOfSampling = dateOfSampling;
	}
	public String getSampleDrawnTime() {
		return sampleDrawnTime;
	}
	public void setSampleDrawnTime(String sampleDrawnTime) {
		this.sampleDrawnTime = sampleDrawnTime;
	}
	public String getSourceOfSampleCustomer() {
		return sourceOfSampleCustomer;
	}
	public void setSourceOfSampleCustomer(String sourceOfSampleCustomer) {
		this.sourceOfSampleCustomer = sourceOfSampleCustomer;
	}
	public String getNameOfSourceCustomer() {
		return nameOfSourceCustomer;
	}
	public void setNameOfSourceCustomer(String nameOfSourceCustomer) {
		this.nameOfSourceCustomer = nameOfSourceCustomer;
	}
	public String getTankNumber() {
		return tankNumber;
	}
	public void setTankNumber(String tankNumber) {
		this.tankNumber = tankNumber;
	}
	public String getTypeOfSample() {
		return typeOfSample;
	}
	public void setTypeOfSample(String typeOfSample) {
		this.typeOfSample = typeOfSample;
	}
	public String getQtyOfSampleSubmitted() {
		return qtyOfSampleSubmitted;
	}
	public void setQtyOfSampleSubmitted(String qtyOfSampleSubmitted) {
		this.qtyOfSampleSubmitted = qtyOfSampleSubmitted;
	}
	public String getQtyInStorage() {
		return qtyInStorage;
	}
	public void setQtyInStorage(String qtyInStorage) {
		this.qtyInStorage = qtyInStorage;
	}
	public String getNoOfContainers() {
		return noOfContainers;
	}
	public void setNoOfContainers(String noOfContainers) {
		this.noOfContainers = noOfContainers;
	}
	public String getMeasuringUnit() {
		return measuringUnit;
	}
	public void setMeasuringUnit(String measuringUnit) {
		this.measuringUnit = measuringUnit;
	}
	public String getBatchNumber() {
		return batchNumber;
	}
	public void setBatchNumber(String batchNumber) {
		this.batchNumber = batchNumber;
	}
	public String getReasonForTesting() {
		return reasonForTesting;
	}
	public void setReasonForTesting(String reasonForTesting) {
		this.reasonForTesting = reasonForTesting;
	}
	public String getNote() {
		return note;
	}
	public void setNote(String note) {
		this.note = note;
	}
	public String getInvoiceCodeNo() {
		return invoiceCodeNo;
	}
	public void setInvoiceCodeNo(String invoiceCodeNo) {
		this.invoiceCodeNo = invoiceCodeNo;
	}
	public String getRetailOutletName() {
		return retailOutletName;
	}
	public void setRetailOutletName(String retailOutletName) {
		this.retailOutletName = retailOutletName;
	}
	public String getOilCompanyName() {
		return oilCompanyName;
	}
	public void setOilCompanyName(String oilCompanyName) {
		this.oilCompanyName = oilCompanyName;
	}
	public String getSupplyLocation() {
		return supplyLocation;
	}
	public void setSupplyLocation(String supplyLocation) {
		this.supplyLocation = supplyLocation;
	}
	public String getSupplyLocationTankNoBayNo() {
		return supplyLocationTankNoBayNo;
	}
	public void setSupplyLocationTankNoBayNo(String supplyLocationTankNoBayNo) {
		this.supplyLocationTankNoBayNo = supplyLocationTankNoBayNo;
	}
	public String getTankLorryNo() {
		return tankLorryNo;
	}
	public void setTankLorryNo(String tankLorryNo) {
		this.tankLorryNo = tankLorryNo;
	}
	public String getRoTankNo() {
		return roTankNo;
	}
	public void setRoTankNo(String roTankNo) {
		this.roTankNo = roTankNo;
	}
	public String getRoDispensingUnit() {
		return roDispensingUnit;
	}
	public void setRoDispensingUnit(String roDispensingUnit) {
		this.roDispensingUnit = roDispensingUnit;
	}
	public String getRecordedDensity() {
		return recordedDensity;
	}
	public void setRecordedDensity(String recordedDensity) {
		this.recordedDensity = recordedDensity;
	}
	public String getObservedDensity() {
		return observedDensity;
	}
	public void setObservedDensity(String observedDensity) {
		this.observedDensity = observedDensity;
	}
	public String getDateOfLastReceipt() {
		return dateOfLastReceipt;
	}
	public void setDateOfLastReceipt(String dateOfLastReceipt) {
		this.dateOfLastReceipt = dateOfLastReceipt;
	}
	public String getTtNoOfLastReceipt() {
		return ttNoOfLastReceipt;
	}
	public void setTtNoOfLastReceipt(String ttNoOfLastReceipt) {
		this.ttNoOfLastReceipt = ttNoOfLastReceipt;
	}
	public String getLocationOfLastReceipt() {
		return locationOfLastReceipt;
	}
	public void setLocationOfLastReceipt(String locationOfLastReceipt) {
		this.locationOfLastReceipt = locationOfLastReceipt;
	}
	public String getDispatchingTestReportNo() {
		return dispatchingTestReportNo;
	}
	public void setDispatchingTestReportNo(String dispatchingTestReportNo) {
		this.dispatchingTestReportNo = dispatchingTestReportNo;
	}
	public String getSkoFlashPoint() {
		return skoFlashPoint;
	}
	public void setSkoFlashPoint(String skoFlashPoint) {
		this.skoFlashPoint = skoFlashPoint;
	}
	public String getSealNoOuter() {
		return sealNoOuter;
	}
	public void setSealNoOuter(String sealNoOuter) {
		this.sealNoOuter = sealNoOuter;
	}
	public String getSealNoInner() {
		return sealNoInner;
	}
	public void setSealNoInner(String sealNoInner) {
		this.sealNoInner = sealNoInner;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getNameOfCreatedBy() {
		return nameOfCreatedBy;
	}
	public void setNameOfCreatedBy(String nameOfCreatedBy) {
		this.nameOfCreatedBy = nameOfCreatedBy;
	}
	public String getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(String createdOn) {
		this.createdOn = createdOn;
	}
	public String getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}
	public String getCreatedByPlant() {
		return createdByPlant;
	}
	public void setCreatedByPlant(String createdByPlant) {
		this.createdByPlant = createdByPlant;
	}
	public String getApprovedRejectedBy() {
		return approvedRejectedBy;
	}
	public void setApprovedRejectedBy(String approvedRejectedBy) {
		this.approvedRejectedBy = approvedRejectedBy;
	}
	public String getNameOfApprovedRejectedBy() {
		return nameOfApprovedRejectedBy;
	}
	public void setNameOfApprovedRejectedBy(String nameOfApprovedRejectedBy) {
		this.nameOfApprovedRejectedBy = nameOfApprovedRejectedBy;
	}
	public String getApprovedRejectedOn() {
		return approvedRejectedOn;
	}
	public void setApprovedRejectedOn(String approvedRejectedOn) {
		this.approvedRejectedOn = approvedRejectedOn;
	}
	public String getApprovedRejectedAt() {
		return approvedRejectedAt;
	}
	public void setApprovedRejectedAt(String approvedRejectedAt) {
		this.approvedRejectedAt = approvedRejectedAt;
	}
	public String getApprovedRejectionStatus() {
		return approvedRejectionStatus;
	}
	public void setApprovedRejectionStatus(String approvedRejectionStatus) {
		this.approvedRejectionStatus = approvedRejectionStatus;
	}
	public String getApprovedRejectionCarryForwardRem() {
		return approvedRejectionCarryForwardRem;
	}
	public void setApprovedRejectionCarryForwardRem(String approvedRejectionCarryForwardRem) {
		this.approvedRejectionCarryForwardRem = approvedRejectionCarryForwardRem;
	}
	public String getCarryFowardDate() {
		return carryFowardDate;
	}
	public void setCarryFowardDate(String carryFowardDate) {
		this.carryFowardDate = carryFowardDate;
	}
	public String getCarryFowardBy() {
		return carryFowardBy;
	}
	public void setCarryFowardBy(String carryFowardBy) {
		this.carryFowardBy = carryFowardBy;
	}
	public String getNameOfCarryFowardBy() {
		return nameOfCarryFowardBy;
	}
	public void setNameOfCarryFowardBy(String nameOfCarryFowardBy) {
		this.nameOfCarryFowardBy = nameOfCarryFowardBy;
	}
	public String getCarryFowardAt() {
		return carryFowardAt;
	}
	public void setCarryFowardAt(String carryFowardAt) {
		this.carryFowardAt = carryFowardAt;
	}
	public String getLotStartDate() {
		return lotStartDate;
	}
	public void setLotStartDate(String lotStartDate) {
		this.lotStartDate = lotStartDate;
	}
	public String getInspectionLot() {
		return inspectionLot;
	}
	public void setInspectionLot(String inspectionLot) {
		this.inspectionLot = inspectionLot;
	}
	public String getUsageDecisionBy() {
		return usageDecisionBy;
	}
	public void setUsageDecisionBy(String usageDecisionBy) {
		this.usageDecisionBy = usageDecisionBy;
	}
	public String getNameOfUsageDecisionBy() {
		return nameOfUsageDecisionBy;
	}
	public void setNameOfUsageDecisionBy(String nameOfUsageDecisionBy) {
		this.nameOfUsageDecisionBy = nameOfUsageDecisionBy;
	}
	public String getUsageDecisionAt() {
		return usageDecisionAt;
	}
	public void setUsageDecisionAt(String usageDecisionAt) {
		this.usageDecisionAt = usageDecisionAt;
	}
	public String getAllocatedTo() {
		return allocatedTo;
	}
	public void setAllocatedTo(String allocatedTo) {
		this.allocatedTo = allocatedTo;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public String getAllocatedBy() {
		return allocatedBy;
	}
	public void setAllocatedBy(String allocatedBy) {
		this.allocatedBy = allocatedBy;
	}
	public String getAllocatedOn() {
		return allocatedOn;
	}
	public void setAllocatedOn(String allocatedOn) {
		this.allocatedOn = allocatedOn;
	}
	public String getAllocatedAt() {
		return allocatedAt;
	}
	public void setAllocatedAt(String allocatedAt) {
		this.allocatedAt = allocatedAt;
	}
	public void setTestRequired(String testRequired) {
		this.testRequired = testRequired;
	}
	public void setUsageDecisionStatus(String usageDecisionStatus) {
		this.usageDecisionStatus = usageDecisionStatus;
	}
	public void setUsageDecisionOn(String usageDecisionOn) {
		this.usageDecisionOn = usageDecisionOn;
	}
	// Auto-Generate Standard Excel Columns exactly matching your headers
    public java.util.Map<String, Object> toMap() {
        java.util.Map<String, Object> map = new java.util.LinkedHashMap<>();
        map.put("Lab Sr. No.", labSrNo); map.put("Lab Plant Code", labPlantCode); map.put("Name of Test Laboratory", nameOfTestLaboratory);
        map.put("Material", material); map.put("Material Description", materialDescription); map.put("Date of Receipt in Lab", dateOfReceiptInLab);
        map.put("Time of Receipt in Lab", timeOfReceiptInLab); map.put("Sample Drawn/Forwarded By", sampleDrawnForwardedBy); map.put("Name of Sample Drawn/Forwarded By", nameOfSampleDrawnForwardedBy);
        map.put("Date of Sampling", dateOfSampling); map.put("Sample Drawn Time", sampleDrawnTime); map.put("Source of Sample/Customer", sourceOfSampleCustomer);
        map.put("Name of Source/Customer", nameOfSourceCustomer); map.put("Tank Number", tankNumber); map.put("Type of Sample", typeOfSample);
        map.put("Qty. of Sample Submitted(L)", qtyOfSampleSubmitted); map.put("Qty. in Storage (KL)", qtyInStorage); map.put("No. of Containers", noOfContainers);
        map.put("Measuring Unit", measuringUnit); map.put("Batch Number", batchNumber); map.put("Test Required", testRequired);
        map.put("Reason for Testing", reasonForTesting); map.put("Note", note); map.put("Invoice/Code No.", invoiceCodeNo);
        map.put("Retail Outlet Name", retailOutletName); map.put("Oil Company Name", oilCompanyName); map.put("Supply Location", supplyLocation);
        map.put("Supply Location Tank No./Bay No.", supplyLocationTankNoBayNo); map.put("Tank Lorry No.", tankLorryNo); map.put("RO Tank No.", roTankNo);
        map.put("RO Dispensing Unit", roDispensingUnit); map.put("Recorded Density @15 Deg. C", recordedDensity); map.put("Observed Density @15 Deg. C", observedDensity);
        map.put("Date of Last Receipt", dateOfLastReceipt); map.put("TT No. of Last Receipt", ttNoOfLastReceipt); map.put("Location of Last Receipt", locationOfLastReceipt);
        map.put("Dispatching Test Report No.", dispatchingTestReportNo); map.put("SKO Flash Point Deg. C", skoFlashPoint); map.put("Seal No. (Outer)", sealNoOuter);
        map.put("Seal No. (Inner)", sealNoInner); map.put("Created By", createdBy); map.put("Name of Created By", nameOfCreatedBy);
        map.put("Created On", createdOn); map.put("Created At", createdAt); map.put("Created By Plant", createdByPlant);
        map.put("Approved/Rejected By", approvedRejectedBy); map.put("Name of Approved/Rejected By", nameOfApprovedRejectedBy); map.put("Approved/Rejected On", approvedRejectedOn);
        map.put("Approved/Rejected At", approvedRejectedAt); map.put("Approved/Rejection Status", approvedRejectionStatus); map.put("Approved/Rejection/Carry Forward Rem.", approvedRejectionCarryForwardRem);
        map.put("Carry Foward Date", carryFowardDate); map.put("Carry Foward By", carryFowardBy); map.put("Name of Carry Foward By", nameOfCarryFowardBy);
        map.put("Carry Foward At", carryFowardAt); map.put("Lot Start Date", lotStartDate); map.put("Inspection Lot", inspectionLot);
        map.put("Usage Decision Status", usageDecisionStatus); map.put("Usage Decision By", usageDecisionBy); map.put("Name of Usage Decision By", nameOfUsageDecisionBy);
        map.put("Usage Decision On", usageDecisionOn); map.put("Usage Decision At", usageDecisionAt); map.put("Allocated to", allocatedTo);
        map.put("Employee Name", employeeName); map.put("Allocated by", allocatedBy); map.put("Allocated on", allocatedOn); map.put("Allocated at", allocatedAt);
        return map;
    }
}