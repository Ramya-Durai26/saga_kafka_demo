package com.numpyninja.batch.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.numpyninja.batch.dto.BatchDetailResponse;
import com.numpyninja.batch.dto.BatchRequest;
import com.numpyninja.batch.saga.orchestrator.BatchSagaOrchestrator;
import com.numpyninja.batch.service.BatchService;

@RestController
@RequestMapping("/api/batches")
public class BatchController {

    @Autowired
    private BatchSagaOrchestrator orchestrator;
    
    @Autowired
    private BatchService batchService;

    @PostMapping
    public ResponseEntity<String> createBatch(@RequestBody BatchRequest request) {
      
        orchestrator.createBatchSaga(request);
        
        return ResponseEntity.accepted().body("Batch creation process started...");
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<BatchDetailResponse> getBatchDetails(@PathVariable Long id) {
        BatchDetailResponse response = batchService.getBatchDetailsById(id);
        return ResponseEntity.ok(response);
    }
}
