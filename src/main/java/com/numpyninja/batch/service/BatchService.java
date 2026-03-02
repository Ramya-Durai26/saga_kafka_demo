package com.numpyninja.batch.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.numpyninja.batch.client.ProgramClient;
import com.numpyninja.batch.dto.BatchDetailResponse;
import com.numpyninja.batch.dto.ProgramResponse;
import com.numpyninja.batch.enity.Batch;
import com.numpyninja.batch.repository.BatchRepository;

@Service
public class BatchService {

    @Autowired
    private BatchRepository batchRepository;

    @Autowired
    private ProgramClient programClient; // Injected Feign Client

    public BatchDetailResponse getBatchDetailsById(Long batchId) {
        Batch batch = batchRepository.findById(batchId).orElseThrow();
        
        // Fetch Program details from the OTHER microservice
        ProgramResponse program = programClient.getProgramById(batch.getBatchProgramId());

        // Combine them into a single response for the UI tab
        return new BatchDetailResponse(batch, program);
    }
}
