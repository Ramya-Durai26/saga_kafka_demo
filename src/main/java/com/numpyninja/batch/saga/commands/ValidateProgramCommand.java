package com.numpyninja.batch.saga.commands;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class ValidateProgramCommand {
    private Long batchId;   // Reference to the batch waiting for approval
    private Long programId; // The ID to check
}
