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
@Table(name="METER_PARAMETERS")
@Where(clause = "ROW_STATUS=1")
public class MeterParameters implements Serializable {
 
	private static final long serialVersionUID = 37586935586136957L;
	
	public MeterParameters(){
		super();
	}
 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  meterParametersId;
	private String accountNumber;
    private Integer rowStatus;
    private LocalDateTime insertDate;
    private LocalDateTime updateDate;
    private Long userid; 
    private Integer monthOf;
    private Integer yearOf;
    private Integer meterMake;
    private Integer meterDirty;
    private Integer sealBroken;
    private Integer aboveDefinedFeet;
    private Integer meterByPassed;
    private Integer serviceCableCut;
    private Integer meterLocation;
    private String imieNumber;
    private String userKey;
    private String employeeId;
    
    
}
