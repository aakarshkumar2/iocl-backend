package com.iocl.workspace_backend.controller;

import com.iocl.workspace_backend.model.LocationProductFailure;
import com.iocl.workspace_backend.model.MajorHighlights;
import com.iocl.workspace_backend.model.MobileLabPerformance;
import com.iocl.workspace_backend.model.OffSpecProduct;
import com.iocl.workspace_backend.model.QcAuditAuto;
import com.iocl.workspace_backend.model.QcAuditManual;
import com.iocl.workspace_backend.model.RonSampleTesting;
import com.iocl.workspace_backend.model.StatutoryAudit;
import com.iocl.workspace_backend.model.TrainingDevelopment;
import com.iocl.workspace_backend.repository.LocationProductFailureRepository;
import com.iocl.workspace_backend.repository.MajorHighlightsRepository;
import com.iocl.workspace_backend.repository.MobileLabPerformanceRepository;
import com.iocl.workspace_backend.repository.OffSpecProductRepository;
import com.iocl.workspace_backend.repository.QcAuditAutoRepository;
import com.iocl.workspace_backend.repository.QcAuditManualRepository;
import com.iocl.workspace_backend.repository.RonSampleTestingRepository;
import com.iocl.workspace_backend.repository.StatutoryAuditRepository;
import com.iocl.workspace_backend.repository.TrainingDevelopmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/download")
@CrossOrigin(origins = "http://localhost:4200")
public class DownloadController {

    @Autowired private QcAuditAutoRepository autoRepository;
    @Autowired private QcAuditManualRepository manualRepository;
    @Autowired private MobileLabPerformanceRepository mobileLabRepository;
    @Autowired private RonSampleTestingRepository ronRepository;
    @Autowired private OffSpecProductRepository offSpecRepository; 
    @Autowired private StatutoryAuditRepository statAuditRepo;
    @Autowired private LocationProductFailureRepository locProdFailureRepo;
    @Autowired private MajorHighlightsRepository highlightsRepo;
    @Autowired private TrainingDevelopmentRepository trainingRepo;

    @GetMapping("/qc-data")
    public ResponseEntity<?> downloadData(@RequestParam String category, @RequestParam String startDate, @RequestParam String endDate) {
        try {
            LocalDate requestStart = LocalDate.parse(startDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate requestEnd = LocalDate.parse(endDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

            if (category != null && category.contains("Training & Development")) {
                List<TrainingDevelopment> allTrainingData = trainingRepo.findByCategory(category);
                List<TrainingDevelopment> filteredData = new ArrayList<>();
                for (TrainingDevelopment record : allTrainingData) {
                    if (record.getDateFrom() != null) {
                        try {
                            LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                            if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) { filteredData.add(record); }
                        } catch (Exception e) {}
                    }
                }
                return ResponseEntity.ok(filteredData);
            }
            else if (category != null && category.contains("Other Major Highlights")) {
                List<MajorHighlights> allMHData = highlightsRepo.findByCategory(category);
                List<MajorHighlights> filteredData = new ArrayList<>();
                for (MajorHighlights record : allMHData) {
                    if (record.getDateFrom() != null) {
                        try {
                            LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                            if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) { filteredData.add(record); }
                        } catch (Exception e) {}
                    }
                }
                return ResponseEntity.ok(filteredData);
            }
            else if (category != null && category.contains("Location’s Product Major Failure")) {
                List<LocationProductFailure> allLocData = locProdFailureRepo.findByCategory(category);
                List<LocationProductFailure> filteredData = new ArrayList<>();
                for (LocationProductFailure record : allLocData) {
                    if (record.getDateFrom() != null) {
                        try {
                            LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                            if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) { filteredData.add(record); }
                        } catch (Exception e) {}
                    }
                }
                return ResponseEntity.ok(filteredData);
            }
            else if (category != null && category.contains("Statutory Audits")) {
                List<StatutoryAudit> allStatData = statAuditRepo.findByCategory(category);
                List<StatutoryAudit> filteredData = new ArrayList<>();
                for (StatutoryAudit record : allStatData) {
                    if (record.getDateFrom() != null) {
                        try {
                            LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                            if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) { filteredData.add(record); }
                        } catch (Exception e) {}
                    }
                }
                return ResponseEntity.ok(filteredData);
            }
            else if (category != null && category.contains("Off Spec Product")) {
                List<OffSpecProduct> allOffSpecData = offSpecRepository.findByCategory(category);
                List<OffSpecProduct> filteredData = new ArrayList<>();
                for (OffSpecProduct record : allOffSpecData) {
                    if (record.getDateFrom() != null) {
                        try {
                            LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                            if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) { filteredData.add(record); }
                        } catch (Exception e) {}
                    }
                }
                return ResponseEntity.ok(filteredData);
            }
            else if (category != null && category.contains("RON Sample Testing")) {
                List<RonSampleTesting> allRonData = ronRepository.findByCategory(category);
                List<Map<String, Object>> mappedData = new ArrayList<>();
                for (RonSampleTesting record : allRonData) {
                    if (record.getDateFrom() != null) {
                        try {
                            LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                            if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) { mappedData.add(record.toMap()); }
                        } catch (Exception e) {}
                    }
                }
                return ResponseEntity.ok(mappedData);
            }
            else if (category != null && category.contains("Mobile Lab Performance")) {
                List<MobileLabPerformance> allMobileData = mobileLabRepository.findByCategory(category);
                List<MobileLabPerformance> filteredData = new ArrayList<>();
                for (MobileLabPerformance record : allMobileData) {
                    if (record.getDateFrom() != null) {
                        try {
                            LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                            if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) { filteredData.add(record); }
                        } catch (Exception e) {}
                    }
                }
                return ResponseEntity.ok(filteredData);
            } 
            else if (category != null && category.contains("Manual")) {
                List<QcAuditManual> allManualData = manualRepository.findByCategory(category);
                List<QcAuditManual> filteredData = new ArrayList<>();
                for (QcAuditManual record : allManualData) {
                    if (record.getDateFrom() != null) {
                        try {
                            LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                            if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) { filteredData.add(record); }
                        } catch (Exception e) {}
                    }
                }
                return ResponseEntity.ok(filteredData);
            } 
            else {
                List<QcAuditAuto> allAutoData = autoRepository.findByCategory(category);
                List<QcAuditAuto> filteredData = new ArrayList<>();
                for (QcAuditAuto record : allAutoData) {
                    if (record.getInspDate() != null) {
                        try {
                            LocalDate dbDate = parseExcelDate(record.getInspDate().trim());
                            if (dbDate != null && !dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) { filteredData.add(record); }
                        } catch (Exception e) {}
                    }
                }
                return ResponseEntity.ok(filteredData);
            }
        } catch (Exception e) { return ResponseEntity.internalServerError().body("Error fetching download data."); }
    }

    @GetMapping("/mpr-qc-audits")
    public ResponseEntity<?> downloadMprData(@RequestParam String startDate, @RequestParam String endDate, @RequestParam String region) {
        try {
            Map<String, Object> mprData = new HashMap<>();
            mprData.put("dateFrom", startDate); mprData.put("dateTo", endDate); mprData.put("regionName", region);
            mprData.put("afsCount", 0); mprData.put("terminalAviationCount", 0); mprData.put("terminalNonAviationCount", 0);
            mprData.put("labCount", 0); mprData.put("labPlusAviationCount", 0); mprData.put("total", 0); mprData.put("remarks", "System Generated");
            return ResponseEntity.ok(mprData);
        } catch (Exception e) { return ResponseEntity.internalServerError().body("Error generating MPR data."); }
    }

    @GetMapping("/mpr-mobile-lab")
    public ResponseEntity<?> downloadMprMobileLab(@RequestParam String category, @RequestParam String startDate, @RequestParam String endDate) {
        try {
            LocalDate requestStart = LocalDate.parse(startDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate requestEnd = LocalDate.parse(endDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            List<MobileLabPerformance> allMobileData;
            boolean isOverallQc = category != null && category.equals("OVERALL QC");
            if (isOverallQc) { allMobileData = mobileLabRepository.findAll(); } 
            else if (category != null && category.contains("Entire ER")) {
                List<MobileLabPerformance> fullDatabaseList = mobileLabRepository.findAll();
                allMobileData = new ArrayList<>();
                for (MobileLabPerformance p : fullDatabaseList) { if (p.getCategory() != null && p.getCategory().contains("ER REGION")) { allMobileData.add(p); } }
            } else { allMobileData = mobileLabRepository.findByCategory(category); }
            Map<String, MobileLabPerformance> consolidatedMap = new HashMap<>();
            for (MobileLabPerformance record : allMobileData) {
                if (record.getDateFrom() != null) {
                    try {
                        LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                        if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) {
                            String groupKey = isOverallQc ? record.getRegion() : record.getLabName();
                            if (groupKey == null) groupKey = "Unknown";
                            MobileLabPerformance summedRecord = consolidatedMap.getOrDefault(groupKey, new MobileLabPerformance());
                            if (summedRecord.getRegion() == null) {
                                summedRecord.setRegion(record.getRegion()); summedRecord.setLabName(record.getLabName() == null ? "" : record.getLabName());
                                summedRecord.setIocRo(0); summedRecord.setIocMs(0); summedRecord.setIocHsd(0); summedRecord.setBpcRo(0); summedRecord.setBpcMs(0); summedRecord.setBpcHsd(0);
                                summedRecord.setHpcRo(0); summedRecord.setHpcMs(0); summedRecord.setHpcHsd(0); summedRecord.setTotalRo(0); summedRecord.setTotalMs(0); summedRecord.setTotalHsd(0);
                                summedRecord.setFailRo(0); summedRecord.setFailMs(0); summedRecord.setFailHsd(0); summedRecord.setRemarks(""); 
                            }
                            if (isOverallQc) {
                                String existingLabs = summedRecord.getLabName(); String newLab = record.getLabName() == null ? "" : record.getLabName();
                                if (!existingLabs.contains(newLab) && !newLab.isEmpty()) { summedRecord.setLabName(existingLabs.isEmpty() ? newLab : existingLabs + ", " + newLab); }
                            }
                            summedRecord.setIocRo(summedRecord.getIocRo() + (record.getIocRo() != null ? record.getIocRo() : 0)); summedRecord.setIocMs(summedRecord.getIocMs() + (record.getIocMs() != null ? record.getIocMs() : 0)); summedRecord.setIocHsd(summedRecord.getIocHsd() + (record.getIocHsd() != null ? record.getIocHsd() : 0));
                            summedRecord.setBpcRo(summedRecord.getBpcRo() + (record.getBpcRo() != null ? record.getBpcRo() : 0)); summedRecord.setBpcMs(summedRecord.getBpcMs() + (record.getBpcMs() != null ? record.getBpcMs() : 0)); summedRecord.setBpcHsd(summedRecord.getBpcHsd() + (record.getBpcHsd() != null ? record.getBpcHsd() : 0));
                            summedRecord.setHpcRo(summedRecord.getHpcRo() + (record.getHpcRo() != null ? record.getHpcRo() : 0)); summedRecord.setHpcMs(summedRecord.getHpcMs() + (record.getHpcMs() != null ? record.getHpcMs() : 0)); summedRecord.setHpcHsd(summedRecord.getHpcHsd() + (record.getHpcHsd() != null ? record.getHpcHsd() : 0));
                            summedRecord.setTotalRo(summedRecord.getTotalRo() + (record.getTotalRo() != null ? record.getTotalRo() : 0)); summedRecord.setTotalMs(summedRecord.getTotalMs() + (record.getTotalMs() != null ? record.getTotalMs() : 0)); summedRecord.setTotalHsd(summedRecord.getTotalHsd() + (record.getTotalHsd() != null ? record.getTotalHsd() : 0));
                            summedRecord.setFailRo(summedRecord.getFailRo() + (record.getFailRo() != null ? record.getFailRo() : 0)); summedRecord.setFailMs(summedRecord.getFailMs() + (record.getFailMs() != null ? record.getFailMs() : 0)); summedRecord.setFailHsd(summedRecord.getFailHsd() + (record.getFailHsd() != null ? record.getFailHsd() : 0));
                            String existingRemarks = summedRecord.getRemarks() == null ? "" : summedRecord.getRemarks(); String newRemarks = record.getRemarks() == null || record.getRemarks().trim().isEmpty() || "null".equalsIgnoreCase(record.getRemarks()) ? "" : record.getRemarks().trim();
                            if (!newRemarks.isEmpty()) { summedRecord.setRemarks(existingRemarks.isEmpty() ? newRemarks : existingRemarks + " | " + newRemarks); }
                            consolidatedMap.put(groupKey, summedRecord);
                        }
                    } catch (Exception e) {}
                }
            }
            return ResponseEntity.ok(consolidatedMap.values());
        } catch (Exception e) { return ResponseEntity.internalServerError().body("Error generating Consolidated MPR data."); }
    }

    @GetMapping("/mpr-ron-testing")
    public ResponseEntity<?> downloadMprRonTesting(
            @RequestParam String region, 
            @RequestParam String startDate, 
            @RequestParam String endDate) {
        try {
            LocalDate requestStart = LocalDate.parse(startDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate requestEnd = LocalDate.parse(endDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            List<RonSampleTesting> allData = ronRepository.findAll();
            Map<String, Map<String, Object>> labData = new HashMap<>();

            boolean isOverall = region != null && region.equalsIgnoreCase("OVERALL QC");

            if (isOverall) {
                labData.put("ER", createRonMap("ER")); labData.put("WR", createRonMap("WR")); labData.put("NR", createRonMap("NR")); labData.put("SR", createRonMap("SR")); labData.put("NEZ", createRonMap("NEZ"));
            } else if (region != null && region.equalsIgnoreCase("ER")) {
                labData.put("ER Lab", createRonMap("ER Lab")); labData.put("Patna Lab", createRonMap("Patna Lab"));
            }

            for (RonSampleTesting r : allData) {
                if (r.getCategory() != null && r.getCategory().contains("RON Sample Testing")) {
                    if (!isOverall && !r.getCategory().contains(region + " REGION")) { continue; }
                    String udDateStr = r.getUsageDecisionOn();
                    if (udDateStr != null && !udDateStr.trim().isEmpty() && !"null".equalsIgnoreCase(udDateStr)) {
                        LocalDate udDate = parseExcelDate(udDateStr.trim());
                        if (udDate != null && !udDate.isBefore(requestStart) && !udDate.isAfter(requestEnd)) {
                            String tr = r.getTestRequired() == null ? "" : r.getTestRequired().toUpperCase();
                            if (tr.contains("RON")) {
                                String status = r.getUsageDecisionStatus() == null ? "" : r.getUsageDecisionStatus().toLowerCase();
                                String mapKey = "Unknown";
                                if (isOverall) {
                                    if (r.getCategory().contains("ER REGION")) mapKey = "ER"; else if (r.getCategory().contains("WR REGION")) mapKey = "WR"; else if (r.getCategory().contains("NR REGION")) mapKey = "NR"; else if (r.getCategory().contains("SR REGION")) mapKey = "SR"; else if (r.getCategory().contains("NEZ REGION")) mapKey = "NEZ";
                                } else {
                                    if (r.getCategory().contains("ER Lab")) mapKey = "ER Lab"; else if (r.getCategory().contains("Patna Lab")) mapKey = "Patna Lab";
                                }
                                Map<String, Object> counts = labData.computeIfAbsent(mapKey, k -> createRonMap(k));
                                if (status.contains("pass") || status.contains("accept") || status.equals("a")) { counts.put("passCount", (int) counts.get("passCount") + 1); } 
                                else if (status.contains("fail") || status.contains("reject") || status.equals("r")) { counts.put("failCount", (int) counts.get("failCount") + 1); }
                            }
                        }
                    }
                }
            }
            return ResponseEntity.ok(labData.values());
        } catch (Exception e) { return ResponseEntity.internalServerError().body("Error generating RON MPR data."); }
    }

    @GetMapping("/mpr-off-spec")
    public ResponseEntity<?> downloadMprOffSpec(
            @RequestParam String region, 
            @RequestParam String startDate, 
            @RequestParam String endDate) {
        try {
            LocalDate requestStart = LocalDate.parse(startDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate requestEnd = LocalDate.parse(endDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

            List<OffSpecProduct> allData = offSpecRepository.findAll();
            List<OffSpecProduct> filteredList = new ArrayList<>();
            boolean isOverall = region != null && region.equalsIgnoreCase("OVERALL QC");

            for (OffSpecProduct record : allData) {
                if (record.getCategory() != null && record.getCategory().contains("Off Spec Product")) {
                    if (isOverall || record.getCategory().contains(region + " REGION")) {
                        if (record.getDateFrom() != null) {
                            try {
                                LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                                if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) { filteredList.add(record); }
                            } catch (Exception e) {}
                        }
                    }
                }
            }
            return ResponseEntity.ok(filteredList);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error generating Off Spec MPR data.");
        }
    }

    @GetMapping("/mpr-statutory-audit")
    public ResponseEntity<?> downloadMprStatutoryAudit(
            @RequestParam String region, 
            @RequestParam String startDate, 
            @RequestParam String endDate) {
        try {
            LocalDate requestStart = LocalDate.parse(startDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate requestEnd = LocalDate.parse(endDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

            List<StatutoryAudit> allData = statAuditRepo.findAll();
            List<StatutoryAudit> filteredList = new ArrayList<>();
            boolean isOverall = region != null && region.equalsIgnoreCase("OVERALL QC");

            for (StatutoryAudit record : allData) {
                if (record.getCategory() != null && record.getCategory().contains("Statutory Audits")) {
                    if (isOverall || record.getCategory().contains(region + " REGION")) {
                        if (record.getDateFrom() != null) {
                            try {
                                LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                                if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) { filteredList.add(record); }
                            } catch (Exception e) {}
                        }
                    }
                }
            }
            return ResponseEntity.ok(filteredList);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error generating Statutory Audit MPR data.");
        }
    }

    @GetMapping("/mpr-loc-prod-failure")
    public ResponseEntity<?> downloadMprLocProdFailure(
            @RequestParam String region, 
            @RequestParam String startDate, 
            @RequestParam String endDate) {
        try {
            LocalDate requestStart = LocalDate.parse(startDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate requestEnd = LocalDate.parse(endDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

            List<LocationProductFailure> allData = locProdFailureRepo.findAll();
            List<LocationProductFailure> filteredList = new ArrayList<>();
            boolean isOverall = region != null && region.equalsIgnoreCase("OVERALL QC");

            for (LocationProductFailure record : allData) {
                if (record.getCategory() != null && record.getCategory().contains("Location’s Product Major Failure")) {
                    if (isOverall || record.getCategory().contains(region + " REGION")) {
                        if (record.getDateFrom() != null) {
                            try {
                                LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                                if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) { filteredList.add(record); }
                            } catch (Exception e) {}
                        }
                    }
                }
            }
            return ResponseEntity.ok(filteredList);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error generating Location Product Failure MPR data.");
        }
    }

    @GetMapping("/mpr-major-highlights")
    public ResponseEntity<?> downloadMprMajorHighlights(
            @RequestParam String region, 
            @RequestParam String startDate, 
            @RequestParam String endDate) {
        try {
            LocalDate requestStart = LocalDate.parse(startDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate requestEnd = LocalDate.parse(endDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

            List<MajorHighlights> allData = highlightsRepo.findAll();
            List<MajorHighlights> filteredList = new ArrayList<>();
            
            boolean isOverall = region != null && region.equalsIgnoreCase("OVERALL QC");
            String targetRegion = region != null ? region.split(" - ")[0] : ""; 

            for (MajorHighlights record : allData) {
                if (record.getCategory() != null && record.getCategory().contains("Other Major Highlights")) {
                    
                    if (isOverall || record.getCategory().contains(targetRegion + " REGION")) {
                        if (record.getDateFrom() != null) {
                            try {
                                LocalDate dbDate = LocalDate.parse(record.getDateFrom(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                                if (!dbDate.isBefore(requestStart) && !dbDate.isAfter(requestEnd)) {
                                    filteredList.add(record);
                                }
                            } catch (Exception e) {}
                        }
                    }
                }
            }
            return ResponseEntity.ok(filteredList);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error generating Major Highlights MPR data.");
        }
    }

    private Map<String, Object> createRonMap(String labName) { Map<String, Object> map = new HashMap<>(); map.put("labName", labName); map.put("passCount", 0); map.put("failCount", 0); return map; }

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