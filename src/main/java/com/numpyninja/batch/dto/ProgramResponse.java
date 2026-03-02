package com.numpyninja.batch.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProgramResponse {
    
    private Long id;
    private String programName;      // Must match field name in Program Service
    private String programDuration;  
    private String description;
    private String status; 
}
