package com.numpyninja.batch.saga.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class BatchCreatedEvent {
    private Long batchId;      // The ID of the record just saved in Batch DB
    private Long programId;    // The Program ID we need to validate
    private String status;     // Usually 'PENDING'
}
