package com.iocl.workspace_backend.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.iocl.workspace_backend.model.QcRequest;
import com.iocl.workspace_backend.repository.QcRequestRepository;

@RestController
@RequestMapping("/api/qc")
public class QcController {

    @Autowired
    private QcRequestRepository qcRepository;

    @PostMapping("/create")
    public ResponseEntity<Map<String, String>> createRequest(@RequestBody QcRequest request) {
        System.out.println("Received new QC Request for Sample ID: " + request.getSampleId());
        
        Map<String, String> response = new HashMap<>();
        
        try {
            // This single line saves everything to Oracle!
            qcRepository.save(request);
            
            response.put("message", "Success");
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            System.out.println("Error saving QC request: " + e.getMessage());
            response.put("message", "Database Error: Could not save request");
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<QcRequest>> getAllRequests() {
        System.out.println("Fetching all QC requests from the database...");
        
        // This single line magically grabs every row from the Oracle table!
        List<QcRequest> allRequests = qcRepository.findAll();
        
        return ResponseEntity.ok(allRequests);
    }
}