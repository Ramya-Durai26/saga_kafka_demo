package com.numpyninja.batch.enity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@EqualsAndHashCode
@Table(name = "tbl_batch")
public class Batch {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "batch_id_generator")
    @SequenceGenerator(name = "batch_id_generator", sequenceName = "tbl_batch_batch_id_seq", allocationSize = 1)
    @Column(name="batch_id")
    Integer batchId;
    
    @Column(name="batch_name")
    String batchName;
   
    @Column(name="batch_description")
    String batchDescription;
    
    @Column(name="batch_status")
    String batchStatus;

    @Column(name = "batch_program_id", nullable = false)
    private Long batchProgramId;                      
	
	@Column(name="failure_reason")
	private String failureReason;
	
}
