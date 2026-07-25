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
@Table(name = "CONS_MR_MTR_T")
@Where(clause = "RECORD_STATUS=1")
@Data
public class ConsMrMtrTModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "METER_OBSERVATION_ID_SEQUENCE")
	@SequenceGenerator(name = "METER_OBSERVATION_ID_SEQUENCE", sequenceName = "METER_OBSERVATION_ID_SEQ")
	private Long  id;
	
	 private String consId;    
     private String mtrReaderId;
     private String prstKwh;    
     private String prstKvah;       
     private String cmd;      
     private String mtrStatus;      
     private LocalDateTime rdgDate;     
     private String remarks;       
     private String mtrImageId;    
     private String logitude;      
     private String latitude;       
     private String officeId;       
     private String imei;       
     private LocalDateTime createDate;     
     private LocalDateTime updateDate;     
     private Integer recordStatus=1; 
     private String checkCondition; 
     private String flag1;          
     private String flag2;
	
}
