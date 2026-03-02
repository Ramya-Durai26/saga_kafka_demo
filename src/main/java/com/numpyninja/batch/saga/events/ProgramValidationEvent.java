package com.numpyninja.batch.saga.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProgramValidationEvent {
    
    private Long batchId;    // The ID of the batch we are validating for
    private Long programId;  // The Program ID that was checked
    private boolean isValid; // True if exists, False if not
    private String message;  // Helpful info (e.g., "Program not found" or "Program is inactive")
}
