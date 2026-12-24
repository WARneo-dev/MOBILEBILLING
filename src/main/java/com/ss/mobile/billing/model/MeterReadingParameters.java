package com.ss.mobile.billing.model;
 

import lombok.Data;

@Data 
public class MeterReadingParameters {
 
	 
	public MeterReadingParameters(){
		super();
	}
   
	private String accountNumber;
    private String presentStatus;
    private String presentReadingkwh;
    private String presentReadingkvah;
    private String presentmd;
    private Double longitude;
    private Double lattitude;    
    private String userimei;
    private String appReleaseId;
    private String appUserName;
    private String vendorFlag;
    private String meterReadingType;
}
