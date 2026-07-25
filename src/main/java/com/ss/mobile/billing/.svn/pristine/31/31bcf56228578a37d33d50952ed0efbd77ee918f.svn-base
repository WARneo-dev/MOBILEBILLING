package com.ss.mobile.billing.controller;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.ConsumerDataFromLocal;
import com.ss.mobile.billing.model.MeterReaderUser;
import com.ss.mobile.billing.repository.ConsumerMasterDataLocalRepository;
import com.ss.mobile.billing.repository.MeterReaderRouteRepository;
import com.ss.mobile.billing.repository.MeterReaderUserRepository;
import com.ss.mobile.billing.resources.APIKeyProperties;
import com.ss.mobile.billing.resources.GeneralKeys;
import com.ss.mobile.billing.resources.ValidateMeterData; 

@CrossOrigin(origins = "*")
@RestController
public class MeterReaderMeterDataLocalController {
   
	@Autowired
	private MeterReaderUserRepository meterReaderUserRepository;
 
	@Autowired
	private APIKeyProperties apiKeyProperties;
 	
	@Autowired
	private MeterReaderRouteRepository meterReaderRouteRepository;
  
	@Autowired
	private ConsumerMasterDataLocalRepository consumerMasterDataLocalRepository;
	  
	/* Consumer Details */
    @CrossOrigin(origins = "*")
    @PostMapping("api/v02/meterReaderData/getConsumerLocalDetailsByReader/RegLocalConsumer")
    public ResponseEntity<?> login(@RequestParam("accountNumber") String accountNumber, 
      		@RequestParam("scNo") String scNo,
    		@RequestParam("mtrNo") String mtrNo,
    		@RequestParam("meterReaderCode") String meterReaderCode,
    	 	@RequestParam("appReleaseId") String appReleaseId,
			@RequestParam("appServiceKey") String appServiceKey, 
			@RequestParam("appUserName") String appUserName,
			@RequestParam("latitude") double latitude,
			@RequestParam("longitude") double longitude,			
				HttpServletRequest request
     		 	)
    {
    	List<MeterReaderUser> meterReaderUserList;
        MeterReaderUser meterReaderUser;
        String readerOfficeId = "";
    	Map<String, String> statusMap = new HashMap<String, String>();

    	if(!ValidateMeterData.validateLocation(latitude, longitude))
	    {
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ERL01: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
     	 
     	ConsumerDataFromLocal consumerData = null;
    	System.out.println("# GET CONSUMER DETAILS By ACCNO , SCNO , METER NO From Local ::............: "+accountNumber+" # SCNO : "+scNo+" # MeterNo : "+mtrNo);
    	String apikay = apiKeyProperties.getApiKey();
		
		String releaseId = apiKeyProperties.getReleaseId();
		/* Check apiKey */
		
		if(appServiceKey == null || "".equals(appServiceKey.trim()) || appServiceKey.trim().length()<20)
		{
		//	Map<String, String> map = getRequestHeadersInMap(request);
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
	
		if(releaseId == null || "".equals(releaseId.trim()) || releaseId.trim().length()<2)
		{
		//	Map<String, String> map = getRequestHeadersInMap(request);
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER05: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		
		if(meterReaderCode == null || "".equals(meterReaderCode.trim()) || meterReaderCode.trim().length()<5)
		{
		//	Map<String, String> map = getRequestHeadersInMap(request);
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER02: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
	
		if(appUserName == null || "".equals(appUserName.trim()) || appUserName.trim().length()<2)
		{
		//	Map<String, String> map = getRequestHeadersInMap(request);
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER03: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		appServiceKey = appServiceKey.replace("%24","$");
		appServiceKey = appServiceKey.replace("%40","@");
	
		if(!apikay.equals(appServiceKey))
		{
			System.out.println("#### KEY MISMATCHED");
	//		Map<String, String> map = getRequestHeadersInMap(request);
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER04: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		
		/* Check App Version */
		if(!releaseId.equals(appReleaseId))
		{
			System.out.println("#### APP VERSION MISMATCHED");
			//getRequestHeadersInMap(request);
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "Please update app");
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
		System.out.println("## Metere Reader User Code :: "+meterReaderCode);
		if(meterReaderCode == null || meterReaderCode.trim().length()<=0)
    	{
    		return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    	}
    	else {
    		
    		    System.out.println("Getting Meter Reader User Details By Name : User name : "+appUserName+" ::: userCode : "+meterReaderCode); 
    		     try{
    		    	 String userCode = meterReaderCode;
    		    	 meterReaderUserList =  meterReaderUserRepository.getDataByUsernameAndUserCode(appUserName, userCode);
    		    	 meterReaderUser = meterReaderUserList.get(0);
 	     	     }
    		     catch(Exception e) {
    		    	 System.out.println("## Error At Meter Reader User :: "+e.getMessage());
    		    	 statusMap.put("status", "FAILED");
    					statusMap.put("statusmsg", "Error While accessing User Details");
    					return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
    		     }
    		     
    		  System.out.println("## Got Reader Details...");
    		     if(meterReaderUser == null ||  meterReaderUser.getActiveStatus()==null || meterReaderUser.getActiveStatus() != 1 ||  meterReaderUser.getRoleid()!=5)
    		    {
    		    	System.out.println("Inside Meter Reader NUll Condition"); 
	  //  	     	Map<String, String> map = getRequestHeadersInMap(request);
    				statusMap.put("status", "FAILED");
    				statusMap.put("statusmsg", "ER06: Please avoid anauthorized access");
    	 	    	return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
    		    }
    		   // System.out.println("## Meter Reader Details Available"); 
    		 
    		   // readerOfficeId =    meterReaderRouteRepository.getOfficeByUserId(meterReaderUser.getUserid());
    		  //  System.out.println("# Got Office Id : "+readerOfficeId);
    		     
    	}
    	 
    //	System.out.println("@ Account Number : "+accountNumber);
    
    	if((accountNumber != null && accountNumber.trim().length()>= GeneralKeys.CONSUMER_ACCOUNT_NUMBER_MIN_LENGTH && accountNumber.trim().length()<= GeneralKeys.CONSUMER_ACCOUNT_NUMBER_MAX_LENGTH)
    		||	(scNo != null && scNo.trim().length()== 10)
    		||	(mtrNo != null && mtrNo.trim().length()>= 5 && accountNumber.trim().length()<= 15)
     		)
    	{  
    		try
    	    {
    			
    			if(accountNumber == null || accountNumber.trim().equalsIgnoreCase("NULL") || accountNumber.trim().length() < GeneralKeys.CONSUMER_ACCOUNT_NUMBER_MIN_LENGTH)
    			{
    				accountNumber = "ALL";
    			}
    			else {
    				scNo = "ALL";
    				mtrNo = "ALL";
    			}
    			
    			if(scNo == null || scNo.trim().equalsIgnoreCase("NULL") || scNo.trim().length() < 10 || !accountNumber.equalsIgnoreCase("ALL") )
    			{
    				scNo = "ALL";
    			}
    			if(mtrNo == null || mtrNo.trim().equalsIgnoreCase("NULL") || mtrNo.trim().length() < 5)
    			{
    				mtrNo = "ALL";
    			}
    			
    			System.out.println("# GOING TO GER CONSUMER ACCNO From Local ::............: "+accountNumber+" # SCNO : "+scNo+" # MeterNo : "+mtrNo);
    		    
    			if(!accountNumber.equalsIgnoreCase("ALL"))
    			{
    	           consumerData = consumerMasterDataLocalRepository.getDataByAccountNumberTypeAndReaderNew (accountNumber, "REGULAR", meterReaderUser.getUserid().toString());
    			}
    			else if(!scNo.equalsIgnoreCase("ALL"))
    			{
     	           consumerData = consumerMasterDataLocalRepository.getDataByServiceNumberTypeAndReader(scNo, "REGULAR", meterReaderUser.getUserid().toString());
     			}
    			else if(!mtrNo.equalsIgnoreCase("ALL"))
    			{
     	           consumerData = consumerMasterDataLocalRepository.getDataByMeterNumberTypeAndReader(mtrNo, "REGULAR", meterReaderUser.getUserid().toString());
     			}
    			
    		  
    	        System.out.println("### Consumer Data From Local Before IF :: "+consumerData);    	        
    	        if(consumerData != null && consumerData.getAccountNumber() != null)
    	          {

        	        System.out.println("### Consumer Data From Local :: "+consumerData.toString());
    	        	LocalDate ld = LocalDate.now();
    	        	String month = (""+ld.getMonth()).substring(0,3);
    	         	int year = ld.getYear();
    	        	
    	         	String readingDateTemp[] = consumerData.getPreviousMeterReadingDate().split("-");
    	        	String readingDate = ""+readingDateTemp[1]+"-"+readingDateTemp[2];
    	        	String systemDate =  month+"-"+year;
    	        	 
    	        	System.out.println("## RDFG DATE : "+readingDate+" # Local Date : "+systemDate);
    	        	if(readingDate.trim().equalsIgnoreCase(systemDate.trim()))
    	        	{
    	        		consumerData.setRdgAvailable("1");
    	        	}
    	        	else {
    	        		consumerData.setRdgAvailable("0");
    	        	}
    	        	
    	        	SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
    	        	 Date firstDate_rdgDate = sdf1.parse(consumerData.getPreviousMeterReadingDate());
    	        	 Date secondDate_localDate = new Date();
    	        	
    	        	 long diffInMillies = Math.abs(secondDate_localDate.getTime() - firstDate_rdgDate.getTime());
    	        	
    	        	 long days_diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
    	        	 
    	        	 consumerData.setNoOfDifferenceDays(""+(days_diff+1));
    	         	 if(consumerData.getMeterChangeDate() == null || consumerData.getMeterChangeDate().trim().equalsIgnoreCase("NULL") )
    	         	 {
    	         		consumerData.setMeterChangeDate("");
    	         	 }
	            	   consumerData.setSTATUS("success");
	            	   consumerData.setSTATUSMSG("success");
	             	   
    	           } 	               
     	               
    	               System.out.println("#### User Details With Capping Units: "+consumerData.toString());
    	     }
    	     catch(Exception e) {
    	    	 
 	         	System.out.println("## Error While calling..: "+e);
 	          	
 	           statusMap.put("status", "FAILED");
    		   statusMap.put("statusmsg", e.getMessage());
    			
	    		return new ResponseEntity<>(statusMap,HttpStatus.OK);
    	    }
     		return new ResponseEntity<>(consumerData,HttpStatus.OK);
     	}
    	else {
	           statusMap.put("status", "FAILED");
    	 statusMap.put("statusmsg", "Consumer Details Not submitted to get Details");

    		return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
    	}
     }
/* End Consumer Details*/
	    
	      
 }
