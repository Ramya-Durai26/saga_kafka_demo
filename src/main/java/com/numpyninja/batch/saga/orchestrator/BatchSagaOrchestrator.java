package com.numpyninja.batch.saga.orchestrator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.numpyninja.batch.dto.BatchRequest;
import com.numpyninja.batch.enity.Batch;
import com.numpyninja.batch.saga.commands.ApproveBatchCommand;
import com.numpyninja.batch.saga.commands.CreateBatchCommand;
import com.numpyninja.batch.saga.commands.RejectBatchCommand;
import com.numpyninja.batch.saga.commands.ValidateProgramCommand;
import com.numpyninja.batch.saga.events.BatchCreatedEvent;
import com.numpyninja.batch.saga.events.ProgramValidationEvent;

@Service
public class BatchSagaOrchestrator {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    // 1. Start the Saga
    public void createBatchSaga(BatchRequest request) {
        // Step A: Tell Batch Service to create a 'PENDING' record
        kafkaTemplate.send("create-batch-command", new CreateBatchCommand(
            request.getBatchName(), 
            request.getProgramId()
        ));
    }

    // 2. Listen for Batch Created (Local Transaction Success)
    @KafkaListener(topics = "batch-created-event")
    public void onBatchCreated(BatchCreatedEvent event) {
        // Step B: Ask Program Service to validate the program_id
        kafkaTemplate.send("validate-program-command", new ValidateProgramCommand(
            event.getBatchId(), 
            event.getProgramId()
        ));
    }

    // 3. Listen for Program Validation Result
    @KafkaListener(topics = "program-validation-result")
    public void onProgramValidation(ProgramValidationEvent event) {
        if (event.isValid()) {
            // Step C: Tell Batch Service to mark as 'ACTIVE'
            kafkaTemplate.send("approve-batch-command", new ApproveBatchCommand(event.getBatchId()));
        } else {
            // Step D: Trigger Compensating Transaction (Undo)
            kafkaTemplate.send("reject-batch-command", new RejectBatchCommand(
                event.getBatchId(), 
                "Program ID does not exist!"
            ));
        }
    }
}
