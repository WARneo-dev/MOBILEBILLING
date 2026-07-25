package com.ss.mobile.billing.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Where;

import lombok.Data;

@Data
@Entity
@Table(name="METER_DATA")
@Where(clause = "ROW_STATUS=1")
public class MeterReaderMeterReading implements Serializable {
 
	private static final long serialVersionUID = -17586935586136957L;
	
	public MeterReaderMeterReading(){
		super();
	}
 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  meterid;
	
    private Integer subdivisionid; 
    private String accountNumber;
    private LocalDateTime initialReadingDate;
    private LocalDateTime finalReadingDate;
    private String meterStatus;
    private Long initialKwhReading;
 	private Long finalKwhReading;
    private Long initialKvahReading;
    private Long finalKvahReading;
    private Long initialKvaReading;
    private Long finalKvaReading;
    private Double currentMd;
    private Double currentCmd;
    private Double mfKwh;
    private Double mfKvah;
    private Long kwhUnits;
    private Long kvahUnits;
    private Long kwhUnitsWithMf;
    private Long kvahUnitsWithMf;
    private Long unitsAdd;
    private Long unitsMinus;
    private Integer categoryid;
    private Integer rowStatus;
    private LocalDateTime insertDate;
    private LocalDateTime updateDate;
    private Long userid; 
    private Integer meterMake;
    private Integer meterDirty;
    private Integer sealBroken;
    private Integer aboveDefinedFeet;
    private Integer meterByPassed;
    private Integer serviceCableCut;
    private Integer meterLocation;
    private Integer monthOf;
    private Integer yearOf;
    private String readingFor;
    
    private String imieNumber;
    private String userKey;
    private String employeeId;
    
    /* Solar */
    private double importpresentReadingkwh;
    private double importpresentReadingkvah;
    private double importpresentReadingCmd;
    private double exportpresentReadingkwh;
    private double exportpresentReadingkvah;
    private double exportpresentReadingCmd;
    private double importMd;
    private double exportMd;
    
    /* End Solar */
    
   }
