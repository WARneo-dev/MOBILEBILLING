package com.ss.mobile.billing.model;

import java.io.Serializable;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import lombok.Data;

@Data
public class UserData implements Serializable {
		
	private static final long serialVersionUID = 1L;

	public UserData(){
		super();
	}
	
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
   	private String Accounno;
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
   	private String userCode;
	private String  username;
	private String name; 
  	private String keyValue;
    private String STATUS;
    private String STATUSMSG;
    private String rdgAvailable;
    private String previousCmdKw;
    private String roleid; 
    private String cappingUnits;
    private String bookId;
    private String categoryId; 
    // private String consumerName":"Mr.DINESH SINGH TOMAR","mcNewKvahReading":"0","division":"VIKASNAGAR","subDivision":"EDSD Dakpathar","naKvahConsumption":400.0,"mf":"1","billingStatus":"L","consumerType":"REGULAR","naKwhConsumption":236.0,"supplyReleaseDate":"19-MAY-2012","mcOldMf":"1","billProcessFlag":0,"mcTotalchangedUnits":"0","meterChangeFlag":"N","address":"S\/O.BARFIYA SINGH TOMAR,VILL BHOOD TOLLI LANGHA,VIKASNAGAR","voltageUnit":"V","mobileNumber":"7895907201"}
  	@Enumerated(EnumType.STRING)
  	private Role role;
}
