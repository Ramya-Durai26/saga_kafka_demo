package com.numpyninja.batch.saga.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RejectBatchCommand {
    private Long batchId;
    private String reason; // e.g., "Program ID 101 not found"
}
