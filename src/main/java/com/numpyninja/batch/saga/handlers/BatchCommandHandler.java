package com.numpyninja.batch.saga.handlers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.numpyninja.batch.enity.Batch;
import com.numpyninja.batch.repository.BatchRepository;
import com.numpyninja.batch.saga.commands.RejectBatchCommand;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Component
public class BatchCommandHandler {

    @Autowired
    private BatchRepository batchRepository;

    @KafkaListener(topics = "reject-batch-topic")
    public void handleRejectBatch(RejectBatchCommand command) {
        // 1. Fetch the existing record from the DB
        Batch batch = batchRepository.findById(command.getBatchId())
            .orElseThrow(() -> new RuntimeException("Batch not found"));

        // 2. Update the fields in the Java Object
        batch.setBatchStatus("REJECTED");
        batch.setFailureReason(command.getReason());

        // 3. PERSIST the changes back to the Database
        batchRepository.save(batch); 
        
        log.info("Batch {} status persisted as REJECTED in database", command.getBatchId());
    }
}
