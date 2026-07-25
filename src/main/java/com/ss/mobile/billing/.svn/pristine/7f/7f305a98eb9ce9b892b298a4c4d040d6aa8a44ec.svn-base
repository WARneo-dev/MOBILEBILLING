package com.ss.mobile.billing.model;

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
@Table(name = "METER_OBSERVATIONS_T")
@Where(clause = "RECORD_STATUS=1")
@Data
public class MeterObservationsTModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "METER_OBSERVATION_ID_SEQUENCE")
	@SequenceGenerator(name = "METER_OBSERVATION_ID_SEQUENCE", sequenceName = "METER_OBSERVATION_ID_SEQ")
	private Long  id;
	
	private String observationType;
	private String meterUserId; 
	private String consumerNo;
	private String remarks;
	private String lonitude;
	private String latitude;
	private String imei;
	private LocalDateTime createDate;
	private LocalDateTime updateDate;
	private String checkCondition;
	private String imageId;
	private Integer recordStatus=1;
	
}
