package com.numpyninja.batch.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.numpyninja.batch.enity.Batch;

import java.util.List;

@Repository
public interface BatchRepository extends JpaRepository<Batch, Long> {
    
    // You can add custom finder methods here
    // Spring translates this to: SELECT * FROM batches WHERE status = ?
    List<Batch> findByBatchStatus(String batchStatus);

    // This helps in your Saga when looking up by the Logical Reference
    List<Batch> findByBatchProgramId(Long programId);
}
