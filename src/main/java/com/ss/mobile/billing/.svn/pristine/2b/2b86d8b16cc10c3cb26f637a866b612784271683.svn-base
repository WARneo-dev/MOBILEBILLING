package com.ss.mobile.billing.model;

import java.io.Serializable;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import lombok.Data;

@Data
public class MeterReaderUserData implements Serializable {
		
	private static final long serialVersionUID = 1L;

	public MeterReaderUserData(){
		super();
	}
	
    private String mobileNumber;
   	private String userCode;
	private String username;
	private String name; 
  	private String keyValue;
    private String releaseId;
  	private String STATUS;
    private String STATUSMSG;
    private String roleid; 
    private String commonMessageInBillPrint;
    private String officeDetails;
    @Enumerated(EnumType.STRING)
  	private Role role;
    
    private String loginTime;
    private String logoutTime;
	private String accessto;
	private String exportBillData;
	private String dViolenceMsg;



}
