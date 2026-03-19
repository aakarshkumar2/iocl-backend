package com.iocl.workspace_backend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.iocl.workspace_backend.dto.UploadPayloadDto;
import com.iocl.workspace_backend.model.*;
import com.iocl.workspace_backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/upload")
@CrossOrigin(origins = "http://localhost:4200") 
public class UploadController {

    @Autowired private QcAuditAutoRepository autoRepository;
    @Autowired private QcAuditManualRepository manualRepository;
    @Autowired private MobileLabPerformanceRepository mobileLabRepository;
    @Autowired private RonSampleTestingRepository ronRepository;
    @Autowired private OffSpecProductRepository offSpecRepository;
    @Autowired private StatutoryAuditRepository statAuditRepo;
    @Autowired private LocationProductFailureRepository locProdFailureRepo;
    @Autowired private MajorHighlightsRepository highlightsRepo; 
    @Autowired private TrainingDevelopmentRepository trainingRepo; // BRAND NEW

    @PostMapping("/qc-data")
    @Transactional 
    public ResponseEntity<?> uploadQcData(@RequestBody UploadPayloadDto payload) {
        try {
            DateTimeFormatter uiFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate inputStart = LocalDate.parse(payload.getDateFrom(), uiFormatter);
            LocalDate inputEnd = LocalDate.parse(payload.getDateTo(), uiFormatter);

            // 1. TRAINING AND DEVELOPMENT ROUTE
            if (payload.getCategory() != null && payload.getCategory().contains("Training & Development")) {
                trainingRepo.overwriteOldData(payload.getCategory(), payload.getDateFrom(), payload.getDateTo());
                List<TrainingDevelopment> list = new ArrayList<>();
                for (Map<String, Object> row : payload.getData()) {
                    TrainingDevelopment td = new TrainingDevelopment();
                    td.setCategory(payload.getCategory()); td.setUploadedBy(payload.getUploadedBy()); td.setDepartment(payload.getDepartment()); td.setDateFrom(payload.getDateFrom()); td.setDateTo(payload.getDateTo());
                    td.setSrNo(String.valueOf(row.get("Sr. No.")));
                    td.setActivity(String.valueOf(row.get("Training & Development Activities")));
                    td.setDetails(String.valueOf(row.get("Details")));
                    list.add(td);
                }
                trainingRepo.saveAll(list);
            }
            // 2. OTHER MAJOR HIGHLIGHTS (JSON WORKSHEET) ROUTE
            else if (payload.getCategory() != null && payload.getCategory().contains("Other Major Highlights")) {
                highlightsRepo.overwriteOldData(payload.getCategory(), payload.getDateFrom(), payload.getDateTo());
                MajorHighlights mh = new MajorHighlights();
                mh.setCategory(payload.getCategory()); mh.setUploadedBy(payload.getUploadedBy()); mh.setDepartment(payload.getDepartment()); mh.setDateFrom(payload.getDateFrom()); mh.setDateTo(payload.getDateTo());
                ObjectMapper mapper = new ObjectMapper(); String jsonClob = mapper.writeValueAsString(payload.getData().get(0));
                mh.setFormData(jsonClob); highlightsRepo.save(mh);
            }
            // 3. LOCATION'S PRODUCT MAJOR FAILURE ROUTE
            else if (payload.getCategory() != null && payload.getCategory().contains("Location’s Product Major Failure")) {
                locProdFailureRepo.overwriteOldData(payload.getCategory(), payload.getDateFrom(), payload.getDateTo());
                List<LocationProductFailure> list = new ArrayList<>();
                for (Map<String, Object> row : payload.getData()) {
                    LocationProductFailure lpf = new LocationProductFailure();
                    lpf.setCategory(payload.getCategory()); lpf.setUploadedBy(payload.getUploadedBy()); lpf.setDepartment(payload.getDepartment()); lpf.setDateFrom(payload.getDateFrom()); lpf.setDateTo(payload.getDateTo());
                    lpf.setSrNo(String.valueOf(row.get("Sr. No."))); lpf.setLocation(String.valueOf(row.get("Location"))); lpf.setDateOfFailure(String.valueOf(row.get("Date of failure reported"))); lpf.setProduct(String.valueOf(row.get("Product"))); lpf.setTankNo(String.valueOf(row.get("Tank No."))); lpf.setQtyKlMt(String.valueOf(row.get("Qty. in KL/MT"))); lpf.setFailedInTest(String.valueOf(row.get("Failed in Test"))); lpf.setFailureStatus(String.valueOf(row.get("Cases of Failure/Status")));
                    list.add(lpf);
                }
                locProdFailureRepo.saveAll(list);
            }
            // 4. STATUTORY AUDITS ROUTE
            else if (payload.getCategory() != null && payload.getCategory().contains("Statutory Audits")) {
                statAuditRepo.overwriteOldData(payload.getCategory(), payload.getDateFrom(), payload.getDateTo());
                List<StatutoryAudit> list = new ArrayList<>();
                for (Map<String, Object> row : payload.getData()) {
                    StatutoryAudit sa = new StatutoryAudit();
                    sa.setCategory(payload.getCategory()); sa.setUploadedBy(payload.getUploadedBy()); sa.setDepartment(payload.getDepartment()); sa.setDateFrom(payload.getDateFrom()); sa.setDateTo(payload.getDateTo());
                    sa.setSrNo(String.valueOf(row.get("Sr. No."))); sa.setLocationName(String.valueOf(row.get("Name of Location"))); sa.setAuthority(String.valueOf(row.get("Audit / Visit by Authority"))); sa.setOfficialName(String.valueOf(row.get("Name of Official & Designation"))); sa.setInspectionDate(String.valueOf(row.get("Inspection Date"))); sa.setRemarks(String.valueOf(row.get("Remarks")));
                    list.add(sa);
                }
                statAuditRepo.saveAll(list);
            }
            // 5. OFF SPEC PRODUCT ROUTE
            else if (payload.getCategory() != null && payload.getCategory().contains("Off Spec Product")) {
                offSpecRepository.overwriteOldData(payload.getCategory(), payload.getDateFrom(), payload.getDateTo());
                List<OffSpecProduct> list = new ArrayList<>();
                for (Map<String, Object> row : payload.getData()) {
                    OffSpecProduct osp = new OffSpecProduct();
                    osp.setCategory(payload.getCategory()); osp.setUploadedBy(payload.getUploadedBy()); osp.setDepartment(payload.getDepartment()); osp.setDateFrom(payload.getDateFrom()); osp.setDateTo(payload.getDateTo());
                    osp.setSrNo(String.valueOf(row.get("Sr. No."))); osp.setLocation(String.valueOf(row.get("Location"))); osp.setDateOfFailure(String.valueOf(row.get("Date of Failure Reported"))); osp.setProduct(String.valueOf(row.get("Product"))); osp.setTankNo(String.valueOf(row.get("Tank No."))); osp.setQtyKlMt(String.valueOf(row.get("Qty. in KL/MT"))); osp.setFailedInTest(String.valueOf(row.get("Failed in Test"))); osp.setDisposalStatus(String.valueOf(row.get("Off-spec product disposal Status")));
                    list.add(osp);
                }
                offSpecRepository.saveAll(list);
            }
            // 6. RON SAMPLE TESTING ROUTE
            else if (payload.getCategory() != null && payload.getCategory().contains("RON Sample Testing")) {
                ronRepository.overwriteOldData(payload.getCategory(), payload.getDateFrom(), payload.getDateTo());
                List<RonSampleTesting> ronList = new ArrayList<>();
                for (Map<String, Object> row : payload.getData()) {
                    RonSampleTesting ron = new RonSampleTesting();
                    ron.setCategory(payload.getCategory()); ron.setUploadedBy(payload.getUploadedBy()); ron.setDepartment(payload.getDepartment()); ron.setDateFrom(payload.getDateFrom()); ron.setDateTo(payload.getDateTo());
                    for (Map.Entry<String, Object> entry : row.entrySet()) { ron.setDynamicField(entry.getKey(), String.valueOf(entry.getValue())); }
                    ronList.add(ron);
                }
                ronRepository.saveAll(ronList);
            }
            // 7. MOBILE LAB PERFORMANCE ROUTE
            else if (payload.getCategory() != null && payload.getCategory().contains("Mobile Lab Performance")) {
                mobileLabRepository.overwriteOldData(payload.getCategory(), payload.getDateFrom(), payload.getDateTo());
                List<MobileLabPerformance> mlpList = new ArrayList<>();
                for (Map<String, Object> row : payload.getData()) {
                    MobileLabPerformance mlp = new MobileLabPerformance();
                    mlp.setCategory(payload.getCategory()); mlp.setUploadedBy(payload.getUploadedBy()); mlp.setDepartment(payload.getDepartment()); mlp.setDateFrom(payload.getDateFrom()); mlp.setDateTo(payload.getDateTo());
                    mlp.setMonth(String.valueOf(row.get("Month"))); mlp.setLabName(String.valueOf(row.get("Name of Lab"))); mlp.setRegion(String.valueOf(row.get("Region")));
                    mlp.setIocRo(parseInteger(row.get("IOC (RO)"))); mlp.setIocMs(parseInteger(row.get("IOC (MS)"))); mlp.setIocHsd(parseInteger(row.get("IOC (HSD)")));
                    mlp.setBpcRo(parseInteger(row.get("BPC (RO)"))); mlp.setBpcMs(parseInteger(row.get("BPC (MS)"))); mlp.setBpcHsd(parseInteger(row.get("BPC (HSD)")));
                    mlp.setHpcRo(parseInteger(row.get("HPC (RO)"))); mlp.setHpcMs(parseInteger(row.get("HPC (MS)"))); mlp.setHpcHsd(parseInteger(row.get("HPC (HSD)")));
                    mlp.setTotalRo(parseInteger(row.get("Total (RO)"))); mlp.setTotalMs(parseInteger(row.get("Total (MS)"))); mlp.setTotalHsd(parseInteger(row.get("Total (HSD)")));
                    mlp.setFailRo(parseInteger(row.get("Failed (RO)"))); mlp.setFailMs(parseInteger(row.get("Failed (MS)"))); mlp.setFailHsd(parseInteger(row.get("Failed (HSD)")));
                    Object remObj = row.get("Remarks"); mlp.setRemarks(remObj != null && !"null".equals(String.valueOf(remObj)) ? String.valueOf(remObj) : "");
                    mlpList.add(mlp);
                }
                mobileLabRepository.saveAll(mlpList);
            }
            // 8. STANDARD MANUAL FORMS
            else if (payload.getCategory() != null && payload.getCategory().contains("Manual")) {
                manualRepository.overwriteOldData(payload.getCategory(), payload.getDateFrom(), payload.getDateTo());
                List<QcAuditManual> manualList = new ArrayList<>();
                for (Map<String, Object> row : payload.getData()) {
                    QcAuditManual manual = new QcAuditManual();
                    manual.setCategory(payload.getCategory()); manual.setUploadedBy(payload.getUploadedBy()); manual.setDepartment(payload.getDepartment()); manual.setDateFrom(payload.getDateFrom()); manual.setDateTo(payload.getDateTo());
                    manual.setManualDataRegion(String.valueOf(row.get("Manual Data Region"))); manual.setAviationQc3Manual(parseInteger(row.get("Aviation QC3 Manual"))); manual.setNonAviationQc4Manual(parseInteger(row.get("Non-Aviation QC-4 Manual"))); manual.setAviationLabs14d(parseInteger(row.get("Aviation Laboratories 14D"))); manual.setRemarks(String.valueOf(row.get("Remarks")));
                    manualList.add(manual);
                }
                manualRepository.saveAll(manualList); 
            } 
            // 9. AUTO EXCEL UPLOAD
            else {
                List<QcAuditAuto> autoListToSave = new ArrayList<>();
                for (Map<String, Object> row : payload.getData()) {
                    String inspDateStr = String.valueOf(row.get("Insp_Date"));
                    if (inspDateStr != null && !inspDateStr.trim().isEmpty() && !"null".equals(inspDateStr)) {
                        LocalDate newRowDate = parseExcelDate(inspDateStr.trim());
                        if (newRowDate != null && !newRowDate.isBefore(inputStart) && !newRowDate.isAfter(inputEnd)) {
                            QcAuditAuto auto = new QcAuditAuto();
                            auto.setCategory(payload.getCategory()); auto.setUploadedBy(payload.getUploadedBy()); auto.setDepartment(payload.getDepartment()); auto.setDateFrom(payload.getDateFrom()); auto.setDateTo(payload.getDateTo());
                            auto.setDept(String.valueOf(row.get("Dept"))); auto.setReportNum(String.valueOf(row.get("Report_Num"))); auto.setInspType(String.valueOf(row.get("Insp_Type"))); auto.setLocCode(String.valueOf(row.get("Loc_Code"))); auto.setLocation(String.valueOf(row.get("Location"))); auto.setInspectingOfficer(String.valueOf(row.get("Inspecting Officer"))); auto.setLocationType(String.valueOf(row.get("Location Type"))); auto.setReportStatus(String.valueOf(row.get("Report_Status"))); auto.setIndexPercent(String.valueOf(row.get("Index%"))); auto.setTotalPoints(String.valueOf(row.get("Total Points"))); auto.setTotalComplied(String.valueOf(row.get("Total Complied"))); auto.setTotalPending(String.valueOf(row.get("Total Pending"))); auto.setInspDate(inspDateStr); auto.setState(String.valueOf(row.get("State"))); auto.setRegion(String.valueOf(row.get("Region"))); auto.setDynamicIndex(String.valueOf(row.get("dynamic index")));
                            autoListToSave.add(auto);
                        }
                    }
                }
                autoRepository.saveAll(autoListToSave); 
            }
            return ResponseEntity.ok().body("{\"message\": \"Upload Successful.\"}");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("{\"error\": \"Failed to save data\"}");
        }
    }

    @GetMapping("/check-timeline")
    public ResponseEntity<?> checkTimeline(@RequestParam String category, @RequestParam String startDate) {
        try {
            LocalDate dbMax = null;

            if (category != null && category.contains("Mobile Lab Performance")) {
                List<MobileLabPerformance> newTableData = mobileLabRepository.findByCategory(category);
                for (MobileLabPerformance record : newTableData) { if (record.getDateTo() != null && !record.getDateTo().trim().isEmpty()) { try { LocalDate d = LocalDate.parse(record.getDateTo().trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd")); if (dbMax == null || d.isAfter(dbMax)) dbMax = d; } catch(Exception e){} } }
            } 
            else if (category != null && category.contains("Training & Development")) {
                List<TrainingDevelopment> tData = trainingRepo.findByCategory(category);
                for (TrainingDevelopment record : tData) { if (record.getDateTo() != null && !record.getDateTo().trim().isEmpty()) { try { LocalDate d = LocalDate.parse(record.getDateTo().trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd")); if (dbMax == null || d.isAfter(dbMax)) dbMax = d; } catch(Exception e){} } }
            }
            else if (category != null && category.contains("Other Major Highlights")) {
                List<MajorHighlights> mhData = highlightsRepo.findByCategory(category);
                for (MajorHighlights record : mhData) { if (record.getDateTo() != null && !record.getDateTo().trim().isEmpty()) { try { LocalDate d = LocalDate.parse(record.getDateTo().trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd")); if (dbMax == null || d.isAfter(dbMax)) dbMax = d; } catch(Exception e){} } }
            }
            else if (category != null && category.contains("Location’s Product Major Failure")) {
                List<LocationProductFailure> locData = locProdFailureRepo.findByCategory(category);
                for (LocationProductFailure record : locData) { if (record.getDateTo() != null && !record.getDateTo().trim().isEmpty()) { try { LocalDate d = LocalDate.parse(record.getDateTo().trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd")); if (dbMax == null || d.isAfter(dbMax)) dbMax = d; } catch(Exception e){} } }
            }
            else if (category != null && category.contains("Statutory Audits")) {
                List<StatutoryAudit> statData = statAuditRepo.findByCategory(category);
                for (StatutoryAudit record : statData) { if (record.getDateTo() != null && !record.getDateTo().trim().isEmpty()) { try { LocalDate d = LocalDate.parse(record.getDateTo().trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd")); if (dbMax == null || d.isAfter(dbMax)) dbMax = d; } catch(Exception e){} } }
            }
            else if (category != null && category.contains("Off Spec Product")) {
                List<OffSpecProduct> offSpecData = offSpecRepository.findByCategory(category);
                for (OffSpecProduct record : offSpecData) { if (record.getDateTo() != null && !record.getDateTo().trim().isEmpty()) { try { LocalDate d = LocalDate.parse(record.getDateTo().trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd")); if (dbMax == null || d.isAfter(dbMax)) dbMax = d; } catch(Exception e){} } }
            }
            else if (category != null && category.contains("RON Sample Testing")) {
                List<RonSampleTesting> ronData = ronRepository.findByCategory(category);
                for (RonSampleTesting record : ronData) { if (record.getDateTo() != null && !record.getDateTo().trim().isEmpty()) { try { LocalDate d = LocalDate.parse(record.getDateTo().trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd")); if (dbMax == null || d.isAfter(dbMax)) dbMax = d; } catch(Exception e){} } }
            }
            else if (category != null && category.contains("Manual")) {
                List<QcAuditManual> existingData = manualRepository.findByCategory(category);
                for (QcAuditManual record : existingData) { if (record.getDateTo() != null && !record.getDateTo().trim().isEmpty()) { try { LocalDate d = LocalDate.parse(record.getDateTo().trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd")); if (dbMax == null || d.isAfter(dbMax)) dbMax = d; } catch(Exception e){} } }
            } else {
                List<QcAuditAuto> existingData = autoRepository.findByCategory(category);
                for (QcAuditAuto record : existingData) {
                    LocalDate d = null;
                    if (record.getDateTo() != null && !record.getDateTo().trim().isEmpty() && !record.getDateTo().equalsIgnoreCase("null")) { try { d = LocalDate.parse(record.getDateTo().trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd")); } catch(Exception e){} }
                    if (d == null && record.getInspDate() != null && !record.getInspDate().trim().isEmpty()) { d = parseExcelDate(record.getInspDate().trim()); }
                    if (d != null && (dbMax == null || d.isAfter(dbMax))) { dbMax = d; }
                }
            }

            Map<String, Object> response = new HashMap<>();

            if (dbMax != null) {
                LocalDate expectedStart = dbMax.plusDays(1);
                LocalDate expectedStartMonthObj = LocalDate.of(dbMax.getYear(), dbMax.getMonthValue(), 1).plusMonths(1);
                response.put("hasData", true); response.put("lastEndDate", dbMax.toString()); response.put("expectedStartDate", expectedStart.toString()); response.put("expectedStartMonthObj", expectedStartMonthObj.toString()); 
                DateTimeFormatter noOrdinalFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy"); DateTimeFormatter monthYearFormatter = DateTimeFormatter.ofPattern("MMMM yyyy");
                response.put("formattedLastEndDate", dbMax.format(noOrdinalFormatter));
                String lastOrdinal = getDayOfMonthSuffix(dbMax.getDayOfMonth()); response.put("formattedLastEndWithOrdinal", dbMax.getDayOfMonth() + lastOrdinal + " " + dbMax.format(DateTimeFormatter.ofPattern("MMM yyyy")));
                String expOrdinal = getDayOfMonthSuffix(expectedStart.getDayOfMonth()); response.put("formattedExpectedStartDate", expectedStart.getDayOfMonth() + expOrdinal + " " + expectedStart.format(DateTimeFormatter.ofPattern("MMM yyyy")));
                response.put("formattedLastMonth", dbMax.format(monthYearFormatter)); response.put("formattedExpectedMonth", expectedStartMonthObj.format(monthYearFormatter));
            } else { response.put("hasData", false); }
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            e.printStackTrace();
            Map<String, Object> fallback = new HashMap<>(); fallback.put("hasData", false); return ResponseEntity.ok(fallback);
        }
    }

    private String getDayOfMonthSuffix(final int n) {
        if (n >= 11 && n <= 13) return "th";
        switch (n % 10) { case 1: return "st"; case 2: return "nd"; case 3: return "rd"; default: return "th"; }
    }

    private Integer parseInteger(Object obj) {
        if (obj == null || String.valueOf(obj).trim().isEmpty() || "null".equals(String.valueOf(obj))) return 0;
        try { return (int) Double.parseDouble(String.valueOf(obj)); } catch (NumberFormatException e) { return 0; }
    }

    private LocalDate parseExcelDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty() || "null".equals(dateStr)) return null;
        dateStr = dateStr.trim();
        if (dateStr.contains("T")) { try { return LocalDate.parse(dateStr.substring(0, 10)); } catch(Exception e){} }
        if (dateStr.matches("\\d+(\\.\\d+)?")) { try { return LocalDate.of(1899, 12, 30).plusDays((long) Double.parseDouble(dateStr)); } catch(Exception e){} }
        String[] patterns = { "d/M/yyyy", "M/d/yyyy", "yyyy-M-d", "d-M-yyyy", "M-d-yyyy", "d/M/yy", "M/d/yy", "d-M-yy", "M-d-yy", "d.M.yyyy", "dd.MM.yyyy" };
        for (String pattern : patterns) { try { return LocalDate.parse(dateStr, DateTimeFormatter.ofPattern(pattern)); } catch (Exception e) {} }
        return null;
    }
}