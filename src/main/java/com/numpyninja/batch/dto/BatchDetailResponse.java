package com.numpyninja.batch.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.numpyninja.batch.enity.Batch;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BatchDetailResponse implements Serializable {

    public BatchDetailResponse(Batch batch, ProgramResponse program) {
		// TODO Auto-generated constructor stub
	}
	private Integer batchId;
    private String batchName;
    private String batchDescription;
    private String batchStatus; // e.g., "Active", "Completed"
    private Integer batchNoOfClasses;
    
    // Links to other microservices
    private Long programId; 
    private String programName; // Fetched via OpenFeign from Program Service
    
    private LocalDateTime creationTime;
    private LocalDateTime lastUpdateTime;
}
