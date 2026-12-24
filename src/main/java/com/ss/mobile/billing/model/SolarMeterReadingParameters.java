package com.ss.mobile.billing.model;
 

import lombok.Data;

@Data 
public class SolarMeterReadingParameters {
 
	 
	public SolarMeterReadingParameters(){
		super();
	}
   
	private String accountNumber;
    private String presentStatus; 
    private Double importpresentReadingkwh;
    private Double importpresentReadingkvah;
    private Double importpresentReadingCmd;
    private Double exportpresentReadingkwh;
    private Double exportpresentReadingkvah;
    private Double exportpresentReadingCmd;
    private Double importMd;
    private Double exportMd; 
    private Double longitude;
    private Double lattitude;
    private String userimei;
    private String appReleaseId;
    private String appUserName;
    private String vendorFlag;
    private String meterReadingType;
}
