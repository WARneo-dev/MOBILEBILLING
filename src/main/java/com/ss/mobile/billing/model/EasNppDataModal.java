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
@Table(name="eas_nppData") 
public class EasNppDataModal implements Serializable {

	private static final long serialVersionUID = 35586136957L;
	
	public EasNppDataModal(){
		super();
	}
 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  id;
	
	private String prTown;
	private String	ssName;
	private String	feederCode;
	private String	feederName;
	private String	feederType;
	private String	billPeriodFrom;
	private String	billPeriodTo;
	private String	noOfPowerFailure;
	private String	durationOfPowerFailure;
	private String	minimumVoltage;
	private String	maxCurrent;
	private Double	inputEnergyKwh;
	private Double	expotEnergyKwh;
	private Double	netInputEnergyKwh;
	private Double	htITS;
	private Double	htCTS;
	private Double	ltITS;
	private Double	ltCTS;
	private Double	ltDTS;
	private Double	gvtTS;
	private Double	agTS;
	private Double	oTS;
	private Double	totScs;
	private Double	htIUnits;
	private Double	htCUnits;
	private Double	ltIUnits;
	private Double	ltCUnits;
	private Double	ltDUnits;
	private Double	gvtUnits;
	private Double	agUnits;
	private Double	oUnits;
	private Double	billUnits;
	private Double	htICd;
	private Double	htCCd;
	private Double	ltICd;
	private Double	ltCCd;
	private Double	ltDCd;
	private Double	gvtCd;
	private Double	agCd;
	private Double	oCd;
	private Double	currDemand;
	private Double	htITp;
	private Double	htCTp;
	private Double	ltITp;
	private Double	ltCTp;
	private Double	ltDTp;
	private Double	gvtTp;
	private Double	agTp;
	private Double	oTp;
	private Double	totalPayment;
	private Double	be;
	private Double	ceWithArrear;
	private Double	atcLossWithArrear;
   }
