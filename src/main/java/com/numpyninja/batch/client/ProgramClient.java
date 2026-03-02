package com.numpyninja.batch.client;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.numpyninja.batch.dto.ProgramResponse;// Local DTO matching Program structure

@FeignClient(name = "PROGRAM-SERVICE") 
public interface ProgramClient {

    @GetMapping("/api/programs/{id}")
    ProgramResponse getProgramById(@PathVariable("id") Long id);
}
