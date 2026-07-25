package com.ss.mobile.billing.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.Where;

import lombok.Data;

@Entity
@Table(name = "METER_OBSERVATIONS_M")
@Where(clause = "RECORD_STATUS=1")
@Data
public class MeterObservationsMModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "METER_OBSERVATION_ID_SEQUENCE")
	@SequenceGenerator(name = "METER_OBSERVATION_ID_SEQUENCE", sequenceName = "METER_OBSERVATION_ID_SEQ")
	private Long  id;
	
	private String observation;
	private String displayFlag; 
	private LocalDate createDate = LocalDate.now();
	private LocalDateTime updateDate;
	private Integer recordStatus=1;
	private String checkCondition; 
	

}
