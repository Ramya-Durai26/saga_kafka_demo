package com.numpyninja.batch.dto;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class BatchRequest {
    private String batchName;
    private Long programId;      // This matches your "batch_program_id"
    private Integer capacity;
    private String startDate;   
}
