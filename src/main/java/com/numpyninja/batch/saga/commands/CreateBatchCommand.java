package com.numpyninja.batch.saga.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateBatchCommand {
    private String batchName;
    private Long programId;
}
