package com.ss.mobile.billing.model;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name="mobile_consumer_data")
public class ConsumerDataFromLocal implements Serializable {
		
	private static final long serialVersionUID = 1L;

	public ConsumerDataFromLocal(){
		super();
	}
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  id;
	 
    private String officeId;
	private String previousMeterReadingDate;
  	private String loadType;
  	private String idfKvaConsumption;
  //	private String IdfTODAvg;
  	private String supplyVoltage;
    private String categoryName;
    private String mcOldKvahReading;
    private String noOfDifferenceDays;
    private String previousReadingKwh;
    private String rdfKvahConsumption;
    private String rdfKvaConsumption;
    private String meterChangeDate;
   	private String accountNumber;
   	private String accounno;
    private String mcNewKwhReading;
    private String categoryCode;
    private String mcOldKwhReading;
    private String pmdkva;
    private String idfKwhConsumption;
    private String naKvaConsumption;
    private String serviceNumber;
    private String email;
    private String rdfKwhConsumption;
    private String previousMeterStatus;
    private String load;
    private String pmdkw;
    private String supplyType;
    private String phase;
    private String idfKvahConsumption;
    private String officeCode;
    private String meterNo;
    private String previousReadingKvah;
    private String consumerBillGroup;
    private String loadUnit;
    private String consumerName;
    private String mcNewKvahReading;
    private String division;
    private String subDivision;
    private String naKvahConsumption;
    private String mf;
    private String billingStatus;
    private String consumerType;
    private String naKwhConsumption;
    private String supplyReleaseDate;
    private String mcOldMf;
    private String billProcessFlag;
    private String mcTotalchangedUnits;
    private String meterChangeFlag;
    private String address;
    private String voltageUnit;
    private String mobileNumber;
	private String name; 
  	private String keyValue;
    private String STATUS;
    private String STATUSMSG;
    private String rdgAvailable;
    private String previousCmdKw;
    private String roleId; 
    private String cappingUnits;
   // private String remainCappingUnits;
    private String bookId;
    private String categoryId;   
    private String cmdKw;
  }
