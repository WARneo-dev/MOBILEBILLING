package com.ss.mobile.billing.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ss.mobile.billing.model.BillDetailsResponse;
import com.ss.mobile.billing.model.ConsumerData;
import com.ss.mobile.billing.model.ConsumerMasterData;
import com.ss.mobile.billing.model.MeterReaderMeterReading;
import com.ss.mobile.billing.model.MeterReaderRouteModel;
import com.ss.mobile.billing.model.MeterReaderUser;
import com.ss.mobile.billing.model.MeterReadingParameters;
import com.ss.mobile.billing.model.OldBillPreviewModel;
import com.ss.mobile.billing.repository.ConsumerMasterDataRepository;
import com.ss.mobile.billing.repository.MeterReaderRouteRepository;
import com.ss.mobile.billing.repository.MeterReaderUserRepository;
import com.ss.mobile.billing.resources.APIKeyProperties;
import com.ss.mobile.billing.resources.GeneralKeys;
import com.ss.mobile.billing.resources.MessageDetails;
import com.ss.mobile.billing.resources.ValidateMeterData;
import com.ss.mobile.billing.service.MeterStatusService;

@RestController
public class MeterReaderMeterDataController {
	
	@Autowired
	private MeterReaderUserRepository meterReaderUserRepository;
	
	@Autowired
	private MeterStatusService meterStatusService;

	@Autowired
	private APIKeyProperties apiKeyProperties;
	/*
	 * @Autowired private BillDetailsDataRepository billDetailsDataRepository;
	 */
	@Autowired
	private MeterReaderRouteRepository meterReaderRouteRepository;
	
	
	@Autowired
	private ConsumerMasterDataRepository consumerMasterDataRepository;
 
	/*
	 * @Autowired private ConsumerMasterDataLocalRepository
	 * consumerMasterDataLocalRepository;
	 */
	
	@PostMapping("/api/v01/meterReader/mrGenbill/{bill}/{billType}")
	public ResponseEntity<?> saveReadingData(@RequestBody MeterReaderMeterReading meterReaderReadingdata,
			@PathVariable String bill, @PathVariable String billType, 
			@RequestParam("appReleaseId") String appReleaseId,
			@RequestParam("appServiceKey") String appServiceKey, 
			@RequestParam("appUserName") String appUserName,
			@RequestParam("meterReaderCode") String meterReaderCode,
			@RequestParam("latitude") double latitude,
			@RequestParam("longitude") double longitude,
			@RequestParam("userimei") String userimei,
            @RequestParam(value = "meterReadingType", required = false) String meterReadingType ,
            HttpServletRequest request
			)
	{
		/*String ipAddress = request.getHeader("X-FORWARDED-FOR");  
		if (ipAddress == null || "".equals(ipAddress)) {  
		    ipAddress = request.getRemoteAddr();  
		}*/
		MeterReaderUser meterReaderUser;
		List<MeterReaderUser> meterReaderUserList =  null;
	
		Map<String, String> statusMap = new HashMap<String, String>();
		
		if(!ValidateMeterData.validateLocation(latitude, longitude))
		{
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ERL01: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		
		}
		
		String apikay = apiKeyProperties.getApiKey();
		
		String releaseId = apiKeyProperties.getReleaseId();
	
		if(appUserName == null || "".equals(appUserName.trim()) || appUserName.trim().length()<2)
		{
		//	Map<String, String> map = getRequestHeadersInMap(request);
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER03: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		if(meterReaderCode == null || "".equals(meterReaderCode.trim()) || meterReaderCode.trim().length()<5)
		{
		//	Map<String, String> map = getRequestHeadersInMap(request);
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER02: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		else {
			String userCode = meterReaderCode;
			try{
					meterReaderUserList = meterReaderUserRepository.getDataByUsernameAndUserCode(appUserName, userCode);
					meterReaderUser =meterReaderUserList.get(0);
			    }
				catch(Exception e){
					System.out.println("ERROR While Fetching Meter Reader Details AT READER CODE : "+meterReaderCode+" ## Error Is :  "+e);
		 			meterReaderUser = null;
		 			statusMap.put("status", "FAILED");
					statusMap.put("statusmsg", "Error While Fetching Meter Reader User Details");
			     	return new ResponseEntity<>(statusMap, HttpStatus.OK);
			
				}
		    if(meterReaderUser == null || meterReaderUser.getActiveStatus()==null || meterReaderUser.getActiveStatus() != 1 )
		    {
		    //	Map<String, String> map = getRequestHeadersInMap(request);
				statusMap.put("status", "FAILED");
				statusMap.put("statusmsg", "ER06: Please avoid anauthorized access");
				
		    	return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		    }
	}
		appServiceKey = appServiceKey.replace("%24","$");
		appServiceKey = appServiceKey.replace("%40","@");
	
		/* Check apiKey */
		if(!apikay.equals(appServiceKey))
		{
			System.out.println("#### KEY MISMATCHED");
		//	Map<String, String> map = getRequestHeadersInMap(request);
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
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
		
		String responseData="";
		Map<String, String> messageMap = ValidateMeterData.validateReadingData(meterReaderReadingdata, "MeterReader");
		System.out.println("## Start Message Got...");
		
		
		if(messageMap == null || messageMap.get("statusCode").equalsIgnoreCase("ERROR"))
		{
			return new ResponseEntity<>(messageMap, HttpStatus.EXPECTATION_FAILED);
		}
		System.out.println("## End Message Got...");
	//	Optional<LTMeterReading> existingData = null;
	//	Calendar calendar = Calendar.getInstance();
		
//		int month = calendar.get(Calendar.MONTH);
	//	int  year = calendar.get(Calendar.YEAR);
	/*	try{
			existingData = meterReadingRepository.findLatestMeterReacord(meterReaderReadingdata.getAccountNumber(), month,year);
			System.out.println("# Existing Data : "+existingData.toString());
			
		}
		catch(Exception e) {
			System.out.println("# Existing Meter Record Error : "+e);
			existingData = null;
		}
		
		if(existingData != null && existingData.isPresent())
		{
			System.out.println("Meter Data Already Exists");
			MessageDetails messageDetails = new MessageDetails();
			return new ResponseEntity<>(messageDetails.getMessage("Error",MessageDetails.READING_EXISTS), HttpStatus.OK);
		}
	*/	
		
		if(bill.equals("BILL"))
		{
 		  System.out.println("# Meter Data BILL : "+meterReaderReadingdata.toString());
		}
		
		if(bill.equals("NOBILL"))
		{
 		  System.out.println("# Meter Data NO BILL: "+meterReaderReadingdata.toString());
		} 
		
		if(billType.equals("LTBILL"))
		{
			
			List<ConsumerMasterData> consumerMasterDataList = null;
			ConsumerMasterData  consumerMasterData=null;
			try{
				consumerMasterDataList = consumerMasterDataRepository.getDataByAccountNumber(meterReaderReadingdata.getAccountNumber());
				consumerMasterData = consumerMasterDataList.get(0);
			}
			catch(Exception e) 
			{
				consumerMasterDataList = null;
				System.out.println("Error While fetching Consumer Details ::: User Name : "+appUserName+" # Consumer Account Number :: "+ meterReaderReadingdata.getAccountNumber());
				statusMap.put("status", "FAILED");
				statusMap.put("statusmsg", "E05 : Error While fetching conusmer Details");
				return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
	 		}
			if(consumerMasterDataList == null || consumerMasterDataList.isEmpty()) {
				statusMap.put("status", "FAILED");
				statusMap.put("statusmsg", "E05 : Consumer Details Not Found");
				return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
	 	 	}
			
			
			
	 		
			List<MeterReaderRouteModel> meterReaderRouteList = null;
		 	
			try{
				System.out.println("########## CHECK USER #####");
				System.out.println("USER ID :: "+meterReaderUser.getUserid());

				System.out.println("OFFICE ID :: "+consumerMasterData.getOfficeId());
				System.out.println("AREA ID :: "+consumerMasterData.getAreaCode());

				System.out.println("GROUP ID :: "+consumerMasterData.getGroupId());
				
				if(!consumerMasterData.getOfficeId().startsWith("100-"))
				{
					consumerMasterData.setOfficeId("100-"+consumerMasterData.getOfficeId());
				}
				//meterReaderRouteList = meterReaderRouteRepository.getDataByReaderRoute(meterReaderUser.getUserid(), consumerMasterData.getOfficeId(), consumerMasterData.getAreaCode(), consumerMasterData.getGroupId());
				meterReaderRouteList = meterReaderRouteRepository.getDataByReaderRouteOfiiceId(meterReaderUser.getUserid(), consumerMasterData.getOfficeId());
		 	}
			catch(Exception e) {
				meterReaderRouteList = null;
		 		statusMap.put("status", "FAILED");
				statusMap.put("statusmsg", "E06 : Error while fetching Route for you.Please check with helpdesk team");
				return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
			}
	
		 	if(meterReaderRouteList == null || meterReaderRouteList.isEmpty())
			{
		 		statusMap.put("status", "FAILED");
				statusMap.put("statusmsg", "E07 : Route Not found for the given account number. Please check with helpdesk team.");
				return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
	 		}
	 		
			
			String meterStatus = null;
			try{
				meterStatus = meterStatusService.getMeterStatusIdByCode(meterReaderReadingdata.getMeterStatus());
			}
			catch(Exception e) {
				meterStatus = null;
			}
			
			if(meterStatus == null || meterStatus.trim().equals(""))
			{
				return new ResponseEntity<>(MessageDetails.WRONG_METER_STATUS, HttpStatus.BAD_REQUEST);
			}
		
		    /* Save Meter Data*/
			/*
			 * System.out.println("# Meter Data LT BILL: "+meterReaderReadingdata.toString());
			meterReaderReadingdata.setInsertDate(LocalDateTime.now());
			meterReaderReadingdata.setRowStatus(1);
			System.out.println("## Month Value :: "+LocalDateTime.now().getMonthValue());
			System.out.println("## Month :: "+LocalDateTime.now().getMonth());
			
			meterReaderReadingdata.setMonthOf(LocalDateTime.now().getMonthValue());
			meterReaderReadingdata.setYearOf(LocalDateTime.now().getYear());
			meterReadingRepository.save(meterReaderReadingdata);
			*/
			
			responseData = callMeterAPIForBilling(meterReaderReadingdata, meterStatus, latitude,  longitude, meterReaderUser.getUserid().toString(),userimei,releaseId,appUserName,meterReadingType);
			System.out.println("Response from Bill Service : "+responseData);
		}
		/*Map<String, String> message = new HashMap<String, String>();
		message.put("STATUS", "SUCCESS")*/;
		return new ResponseEntity<>(responseData, HttpStatus.CREATED);
	}
	
	/* Consumer Details */
	    @GetMapping("api/v01/meterReaderData/getConsumerDetailsByReader/RegConsumer")
	    public ResponseEntity<?> login(@RequestParam("accountNumber") String accountNumber, 
	      		@RequestParam("scNo") String scNo,
	    		@RequestParam("mtrNo") String mtrNo,
	    		@RequestParam("meterReaderCode") String meterReaderCode,
	    	 	@RequestParam("appReleaseId") String appReleaseId,
				@RequestParam("appServiceKey") String appServiceKey, 
				@RequestParam("appUserName") String appUserName,
				@RequestParam("latitude") double latitude,
				@RequestParam("longitude") double longitude,
				@RequestParam("readerOfficeId") String readerCurrentOfficeId,
				@RequestParam(name = "userName",required = false) String userName,
				@RequestParam(name= "mobileNo",required = false) String mobileNo,
 				HttpServletRequest request
	     		 	)
	    {
	    	List<MeterReaderUser> meterReaderUserList;
	        MeterReaderUser meterReaderUser;
	        String readerOfficeIds = "";
	        List<Object> readerOffices = null;
	    	Map<String, String> statusMap = new HashMap<String, String>();

		if(!ValidateMeterData.validateLocation(latitude, longitude))
		{
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ERL01: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
 		}

	    	String responseData=null;
	     	ConsumerData consumerData =  new ConsumerData();
	    
	     	System.out.println("# GET CONSUMER DETAILS ::Account Number : "+accountNumber+" # SCNO : "+scNo+" # mtrNo: "+mtrNo+" # readerOfficeId : "+readerCurrentOfficeId+" # userName : "+userName+" # MobileNo : "+mobileNo);
	    	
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
			if(readerCurrentOfficeId == null || "".equals(readerCurrentOfficeId) || readerCurrentOfficeId.equalsIgnoreCase("NULL") || readerCurrentOfficeId.trim().length()<1 )
			{
 				statusMap.put("status", "FAILED");
				statusMap.put("statusmsg", "ERNOF: You Cannot generate bill now. Please contact support team.");
				return new ResponseEntity<>(statusMap, HttpStatus.OK);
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
	    		     if(meterReaderUser == null ||  meterReaderUser.getActiveStatus()==null || meterReaderUser.getActiveStatus() != 1 )
	    		    {
	    		    	System.out.println("Inside Meter Reader NUll Condition"); 
		  //  	     	Map<String, String> map = getRequestHeadersInMap(request);
	    				statusMap.put("status", "FAILED");
	    				statusMap.put("statusmsg", "ER06: Please avoid anauthorized access");
	    	 	    	return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
	    		    }
	    		    System.out.println("## Meter Reader Details Available"); 
	    		    
	    		    readerOffices = meterReaderRouteRepository.getOfficeByUserId(meterReaderUser.getUserid(), readerCurrentOfficeId);
	    		    for(int ofc=0; ofc<readerOffices.size(); ofc++)
	    		    {
	    		    	Object obj = readerOffices.get(ofc);
	    		    	
	    		    	readerOfficeIds += obj.toString();
	    		    }
	    		    System.out.println("# Got Reader Offices : "+readerOfficeIds);
	    		     
	    	}
	    	 //  readerOfficeId
	    	System.out.println("@ Account Number : "+accountNumber);
	    
	    	if((accountNumber != null && accountNumber.trim().length()>= GeneralKeys.CONSUMER_ACCOUNT_NUMBER_MIN_LENGTH && accountNumber.trim().length()<= GeneralKeys.CONSUMER_ACCOUNT_NUMBER_MAX_LENGTH)
	    		||	(scNo != null && scNo.trim().length()== 10)
	    		||	(mtrNo != null && mtrNo.trim().length()>= 5 && mtrNo.trim().length()<= 15)
	    		||  (mobileNo != null && mobileNo.trim().length()== 10)
	    		||  (userName != null && userName.trim().length()>=5)
	     		)
	    	{ 
	     		BufferedReader reader = null;
	    		try
	    	    {
	    	    //	String params ="&userkey=UPCL_RK_$UPCL_RK_$&userID=4007&scNo="+scNo+"&mtrNo="+mtrNo+"&divCode=&officeId="+readerOfficeId;
	    	    	
	    			if(!readerCurrentOfficeId.startsWith("100-"))
	    			{
	    				readerCurrentOfficeId = "100-"+readerCurrentOfficeId;
	    			}
	    			
	    			if(userName!=null && userName.trim().length()>1) {
		    			userName = userName.replace(" ","%20");
	    			}
	    			
	    			String params ="&userkey=UPCL_RK_$UPCL_RK_$&userID=4007&mobileNo="+mobileNo+"&name="+userName+"&scNo="+scNo+"&mtrNo="+mtrNo+"&divCode=&officeId="+readerCurrentOfficeId;
	    	    	String urlString = apiKeyProperties.getMeteringUrl()+"/consumerinfo.htm?accNo="+accountNumber+params;
	    	    
	    	    	System.out.println("# Calling Consumer Details :: "+urlString);
		    	    
	    	    	URL url = new URL(urlString);
	    	    	
	    	    	//String readLine = null;
	    	        
	    	    	HttpURLConnection connection = (HttpURLConnection) url.openConnection();
	    	        connection.setRequestMethod("GET");
	    	        connection.setDoOutput(true);
	    			           
	    	        int responseCode = connection.getResponseCode();
	    	        
	    	        																																							
	    	        System.out.println("REsponse Code : "+responseCode);
	    	       
	    	        if (responseCode == HttpURLConnection.HTTP_OK) 
	    	        {
	    	        	// Map<String,String> dataToSend = new HashMap<String,String>();
	    	   	        // String encodedStr = getEncodedData(dataToSend);
	    	   	     
	    	        	/*   OutputStreamWriter writer = new OutputStreamWriter(conection.getOutputStream());
	    	     	      writer.write(encodedStr);
	    	     	      writer.flush();
	    	     	    */  
	    	        	   StringBuilder sb = new StringBuilder();
	    	               reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
	    	              
	    	               while((responseData = reader.readLine()) != null) 
	    	               { 
	    	                   sb.append(responseData + "\n");     
	    	               }
	    	               responseData = sb.toString();
	    	               System.out.println("#### Response : "+responseData);
		    	            
	    	               ObjectMapper objectMapper = new ObjectMapper();
	    	               objectMapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
	    	               objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
	    	               consumerData = objectMapper.readValue(responseData, ConsumerData.class);
	    	               
	    	               System.out.println("### Consumer Data :: "+consumerData.toString()); 
	    	               
	    	               if(consumerData != null && consumerData.getAccounno() != null)
	    	               {
	    	            	   consumerData.setSTATUS("success");
	    	            	   consumerData.setSTATUSMSG("success");
	    	            	   
	    	            	   System.out.println("### Inside Consumer Data :: "); 
	  	    	             	   
	    	            	   String officeId, bookId, groupId;
		    	               
	    	            	   try{
	    	            		   officeId = consumerData.getOfficeId();
	    	            		   bookId = consumerData.getBookId();
	    	            		   groupId = consumerData.getConsumerBillGroup();
	    	            		   System.out.println("## Reader Offices : "+readerCurrentOfficeId+" # officeId : "+officeId);
	    	            		   System.out.println("## Reader Offices Index Of Office Id: "+readerOfficeIds.indexOf(officeId));
	    	            		   
	    	            		   
	    	            		   if(readerCurrentOfficeId.indexOf(officeId) < 0)
	    	            		   {
	    	            			   
	    	            			  statusMap.put("status", "FAILED");
	    	            			  statusMap.put("statusmsg", "(ERRT01) Route Not Configured for entered Consumer. Please contact Support Team");
	    	            		  	  return new ResponseEntity<>(statusMap,HttpStatus.OK);
  	    	            		   }
	    	            	   }
	    	            	   catch(Exception e) {
	    	            		   System.out.println("## Error at Consumer Office Id: "+e);
	    	            		 
	    	            		   statusMap.put("status", "FAILED");
	    		    				statusMap.put("statusmsg", "Something went wrong in Consumer Data. Please contact Support Team");
	    		    				 
			    		    		return new ResponseEntity<>(statusMap,HttpStatus.OK);
			    	     	   }
	    	            	   System.out.println("## Checking Meter Reader Office....");
		    	               List<MeterReaderRouteModel> meterReaderRoute =  null;
		    	               try{
		    	            	   
		    	            	   System.out.println("# User ID :: "+meterReaderUser.getUserid());
		    	            	   System.out.println("# User officeId :: "+officeId+"OF");
		    	            	   
		    	            	   System.out.println("# User bookId :: "+bookId+"BI");
		    	            	   System.out.println("# User groupId :: "+groupId+"GP");
		    	            	   //meterReaderRoute = meterReaderRouteRepository.getDataByReaderRoute(meterReaderUser.getUserid(), officeId, bookId, groupId);
		    	            	   meterReaderRoute = meterReaderRouteRepository.getDataByReaderRouteOfiiceId(meterReaderUser.getUserid(), officeId);
		    	               }
		    	               catch(Exception e) {
		    	            	   meterReaderRoute = null;
		    	            	   System.out.println("## Route Exception for User: "+meterReaderUser.getUserid()+" # Office : "+officeId+" # Book: "+bookId+" # groupId : "+groupId+" # Error : "+e.getMessage());
		    	               }
		    	               System.out.println("## Checking Meter Reader Route IF....");
		    	               
		    	               if(meterReaderRoute == null || meterReaderRoute.isEmpty() || meterReaderRoute.size()<=0) 
		    	               {
		    	            	   System.out.println("## Inside Meter Reader Null....");
		    	           
		         	           statusMap.put("status", "FAILED");
   		    				   statusMap.put("statusmsg", "You are not authorized to process bills for consumers of this area ");
   		    			
		         	         	
		         	         	return new ResponseEntity<>(statusMap,HttpStatus.OK);
		    	    	
		    	               }
		    	               
		    	            } 	               
	    	               
	    	            //   userDetails.setIdfTODAvg("0.0");
	    	               
	    	               System.out.println("#### User Details With Capping Units: "+consumerData.toString());
	    	      
	    	        } else {
	    	            System.out.println("GET NOT WORKED");
	    	        }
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
	    
	    
	    /* Call Meter API */
	    public String callMeterAPIForBilling(MeterReaderMeterReading meterReaderMeterReading, String meterStatus, double lattitude, double  longitude, String meterReaderId,String userimei,String releaseId,String appUserName, String meterReadingType )
	    {
	     	System.out.println("## CALLING METER API..............."+userimei+" ," +releaseId);
	     //	ConsumerDataFromLocal consumerDataFromLocal;
	     	String responseData=null;
	     	BufferedReader reader = null;
	    		try
	    	    {
	    			MeterReadingParameters readingData = new MeterReadingParameters();
	    			readingData.setAccountNumber(meterReaderMeterReading.getAccountNumber());
	    			readingData.setPresentmd(""+meterReaderMeterReading.getCurrentCmd());
	    			readingData.setPresentReadingkvah(""+meterReaderMeterReading.getFinalKvahReading());
	    			readingData.setPresentReadingkwh(""+meterReaderMeterReading.getFinalKwhReading());
	    			readingData.setPresentStatus(meterStatus);
	    			readingData.setLattitude(lattitude);
	    			readingData.setLongitude(longitude);
	    			readingData.setAppUserName(appUserName);
	    			readingData.setAppReleaseId(releaseId);
	    			readingData.setUserimei(userimei);
	    			readingData.setVendorFlag("ABC");
                    readingData.setReadingData(meterReadingType);
	    			
	    	    	System.out.println("# Calling Meter Details : "+readingData.toString());
	    	    	String jsonStr="";
	    	    	ObjectMapper Obj = new ObjectMapper();
	    	    	try {
	    	    		 
	    	             jsonStr = Obj.writeValueAsString(readingData);
	    	 
	    	            // Displaying JSON String
	    	            System.out.println(jsonStr);
	    	        }
	    	 
	    	        catch (IOException e) {
	    	            e.printStackTrace();
	    	        }
	    	    	
	    	    	URL url = new URL(apiKeyProperties.getMeteringUrl()+"/MeterRdgsMobApp.htm?&userkey=UPCL_RK_$UPCL_RK_$&userID="+meterReaderId+"&mobrdgdata="+jsonStr);
	    	    	System.out.println("Url: "+url);
	    	     //   String readLine = null;
	    	        
	    	        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
	    	        connection.setRequestMethod("POST");
	    	        connection.setDoOutput(true);
	    			           
	    	        int responseCode = connection.getResponseCode();
	    	        
	    	        System.out.println("Meter API Response Code : "+responseCode);
	    	       
	    	        if (responseCode == HttpURLConnection.HTTP_OK) 
	    	        {
	    	        	// Map<String,String> dataToSend = new HashMap<String,String>();
	    	   	          StringBuilder sb = new StringBuilder();
	    	              reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
	    	              
	    	               while((responseData = reader.readLine()) != null) 
	    	               { 
	    	                   sb.append(responseData + "\n");     
	    	               }
	    	               responseData = sb.toString();
	    	               System.out.println("#### Response : "+responseData);
	    	               System.out.println("#### Setting Bill Details....");
		    	            
	    	               ObjectMapper objectMapper = new ObjectMapper();
	    	               objectMapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
	    	               objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
	    	           try {
	    	               BillDetailsResponse  billDetailsResponse = objectMapper.readValue(responseData, BillDetailsResponse.class);
	    	               System.out.println("## Going To Save.........");
	    	             if(billDetailsResponse != null && billDetailsResponse.getStatus() != null && !billDetailsResponse.getStatus().equals("FAIL") && billDetailsResponse.getAccountNumber() != null && billDetailsResponse.getScno() != null)
	    	               {
	    	            	 billDetailsResponse.setLongitude(longitude);
	    	            	 billDetailsResponse.setLatitude(lattitude);
	    	            	// billDetailsResponse.setUserId(Long.valueOf(meterReaderId));
	    	            	 billDetailsResponse.setInsertDate(LocalDateTime.now());
	    	            	 billDetailsResponse.setRowStatus(1);
	    	            	 /* Commented Due to Not Required in DB2 Production */
	    	            	 // System.out.println("## Inside Saving.........:: " +billDetailsResponse.toString());
	    	            	// billDetailsDataRepository.save(billDetailsResponse);
	    	                 System.out.println("## Data Saved.........");
	    	                 billDetailsResponse.setUserId(null); 
		    	            }
	    	             else {
	    	            	  System.out.println("## Response Returned In Else");
	    	            	 return responseData;
	    	             }
	    	           }
	    	           catch(Exception e) {
	    	        	   System.out.println("## Error EB012: "+e);
	    	        	   System.out.println("## Response Returned at Error EB012: ");
	    	        	   
	    	        	   return responseData;
	    	           }finally {
	    	        	   connection.disconnect();
	    	           }
	    	              
	    	        } else {
	    	            System.out.println("SERVICE NOT WORKED");
	    	            responseData = "{\"status\" : \"ERROR\", \"statusmsg\":\"Bill Service Not Responding\"}";
	    	        }
	    	    }
	    	    
	    	    catch(Exception e) {
     	         	System.out.println("## Error While calling..: "+e);
	    	 		return responseData;
	    	    }
	     		return responseData;
	     	 
	     }
	   /* End Meter API*/ 
	   
	    @GetMapping("/api/v01/meterReader/getBillDetailsByReader")
		public ResponseEntity<?> getRegularBillDetails(
				@RequestParam("meterReaderCode") String meterReaderCode,
	    	 	@RequestParam("appReleaseId") String appReleaseId,
				@RequestParam("appServiceKey") String appServiceKey, 
				@RequestParam("appUserName") String appUserName,
				@RequestParam ("billMonth") String billMonth,
				@RequestParam ("billYear") String billYear,
				@RequestParam ("accountNumber") String accountNumber,
				@RequestParam ("userimei") String userimei,
				@RequestParam("latitude") double latitude,
				@RequestParam("longitude") double longitude,
 				HttpServletRequest request
  				)
		 {
	     
	    	   Calendar cal = Calendar.getInstance();
	           cal.setTime(new Date());
	           cal.set(Calendar.HOUR,0);
	           cal.set(Calendar.MINUTE, 0);
	           cal.set(Calendar.SECOND,0);
	           MeterReaderUser meterReaderUser;
	           
	           Map<String, String> statusMap = new HashMap<String, String>();

				if(!ValidateMeterData.validateLocation(latitude, longitude))
				{
					statusMap.put("status", "FAILED");
					statusMap.put("statusmsg", "ERL01: Please avoid anauthorized access");
					return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
				
				}
				
	         	
	         // 	ConsumerData consumerData =  new ConsumerData();
		    	System.out.println("# GET CONSUMER DETAILS ::.............."+accountNumber);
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
				//	Map<String, String> map = getRequestHeadersInMap(request);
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
				if(meterReaderCode == null || meterReaderCode.trim().length()<=0)
		    	{
					statusMap.put("status", "FAILED");
					statusMap.put("statusmsg", "(ER11) Please avoid anauthorized access");
		 			return new ResponseEntity<>(statusMap,HttpStatus.UNAUTHORIZED);
		    	}
		    	else {
		    			String userCode =meterReaderCode;
		    			List<MeterReaderUser> meterReaderUserList;
		    			 
		    		    try {
		    		    	meterReaderUserList =  meterReaderUserRepository.getDataByUsernameAndUserCode(appUserName, userCode);
		    		    	meterReaderUser = 	meterReaderUserList.get(0);	    		    
		    		    }		    		    
		    		    catch(Exception e)
		    		    {
		    		    	meterReaderUser = null;
		    		    	statusMap.put("status", "FAILED");
							statusMap.put("statusmsg", "(ERB1) Error while getting User data");
				 			return new ResponseEntity<>(statusMap,HttpStatus.UNAUTHORIZED);
		    		    	
		    		    }
		    		    if(meterReaderUser == null || meterReaderUser.getActiveStatus()==null || meterReaderUser.getActiveStatus() != 1 )
		    		    {
		    		//    	Map<String, String> map = getRequestHeadersInMap(request);
		    				statusMap.put("status", "FAILED");
		    				statusMap.put("statusmsg", "ER06: Please avoid anauthorized access");
		    		     	return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		    		    }
		    	}
		             
	             
	              
	             
	    	System.out.println("Get Bill Details : "+appUserName+","+billMonth+","+billYear+","+accountNumber);
	    	String responseData=null; 
           
	     	OldBillPreviewModel oldBillPreviewModel = null;
			   
		  
	     	/* Date Vaidation */
			System.out.println("BillPreview : KKKKKKKKKKKK");
	     	 int mm=0, yy=0;
             String date_selected = "";
             Integer year = cal.get(Calendar.YEAR);
             try{
                 mm = Integer.parseInt(billMonth.trim());
             }
             catch (Exception e){ 
            	 System.out.println("ERROR : BillPreview : LLL : "+e);
            	 statusMap.put("status", "ERROR");
				 statusMap.put("statusmsg", "Please Enter Bill Month (1 to 12)");
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
             
             }
             try{
                 yy = Integer.parseInt(billYear.trim());
                 
             }
             catch (Exception e){
            	 System.out.println("ERROR : BillPreview 1 : "+e);
            	 statusMap.put("status", "ERROR");
				 statusMap.put("statusmsg", "Bill Year Not Found");
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
             
             }
             System.out.println("BillPreview : OOOOOOOOOOOOAAAAAA");
             if(mm<=0 || mm>12){
            	 System.out.println("BillPreview : PPPPPPPPPPPPP");
            	 statusMap.put("status", "ERROR");
				 statusMap.put("statusmsg", "Please Enter Proper Bill Month (1 to 12)");
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
             
             } 
             if(yy<=2009 || yy>year){
            	 System.out.println("BillPreview : QQQQQQQQQQQQQQ");
            	 statusMap.put("status", "ERROR");
				 statusMap.put("statusmsg", "Please Enter Proper Bill Year)");
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
             
              }
             if((""+mm).length()<2)
             {
               date_selected = yy+"0"+mm;
             }
              Calendar selectedDate = Calendar.getInstance();
             selectedDate.setTime(new Date());
             selectedDate.set(Calendar.YEAR, yy);
             selectedDate.set(Calendar.MONTH, (mm-1));
           
             selectedDate.set(Calendar.HOUR,0);
             selectedDate.set(Calendar.MINUTE, 0);
             selectedDate.set(Calendar.SECOND,0);
             System.out.println("BillPreview : RRRRRRRRRRRRRRRR");
             System.out.println("Cal : "+cal.getTime()+"\n Selected : "+selectedDate.getTime());
             System.out.println("Cal Time : "+cal.getTimeInMillis()+" Selected Time : "+selectedDate.getTimeInMillis()+" = "+(cal.getTimeInMillis() - selectedDate.getTimeInMillis()));

             String today_month = ""+cal.get(Calendar.MONTH);
             if(today_month.length()<2) 
             {
            	 today_month = "0"+today_month;
             }
             String selected_month = ""+selectedDate.get(Calendar.MONTH);
             if(selected_month.length()<2) 
             {
            	 selected_month = "0"+selected_month;
             }
             int todayMonthYear = Integer.parseInt(""+cal.get(Calendar.YEAR)+""+today_month);
             int selectedMonthYear = Integer.parseInt(""+selectedDate.get(Calendar.YEAR)+""+selected_month);
         
             System.out.println("TODAY Cal MONTHYEAR: "+todayMonthYear+" Selected Time : "+selectedMonthYear+" = "+(todayMonthYear - selectedMonthYear));

             if(todayMonthYear < selectedMonthYear){
            	 statusMap.put("status", "ERROR");
				 statusMap.put("statusmsg", "101: Bill Month/Year should not be greater than current month Year.");
			 	 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
               }
	     	/* End Date Validation*/
	     	
	    	System.out.println("# GET Bill Details Of :: "+accountNumber+" ## Bill MM/YY :: "+billMonth+"/"+billYear);
	      
	    	System.out.println("@ Account Number : "+accountNumber+"  (LENGTH) :"+accountNumber.trim().length()+" (MINLNGHT) : "+GeneralKeys.CONSUMER_ACCOUNT_NUMBER_MIN_LENGTH);
	    	if(accountNumber != null && accountNumber.trim().length()>= GeneralKeys.CONSUMER_ACCOUNT_NUMBER_MIN_LENGTH && accountNumber.trim().length()<= GeneralKeys.CONSUMER_ACCOUNT_NUMBER_MAX_LENGTH)
	    	{ 
	    		BufferedReader reader = null;
	    		try
	    	    {
	    	    	System.out.println("# Calling Consumer Details");
	    	    	String params ="&accountNumber="+accountNumber+"&billMonth="+billMonth+"&billYear="+billYear;
	    	    	
	    	    	URL url = new URL(apiKeyProperties.getBillingUrl()+"/billPreviewDetails.htm?accNo="+accountNumber+params);
	    	    	
	    	    	//String readLine = null;
	    	        
	    	    	HttpURLConnection connection = (HttpURLConnection) url.openConnection();
	    	        connection.setRequestMethod("GET");
	    	        connection.setDoOutput(true);
	    			           
	    	        int responseCode = connection.getResponseCode();
	    	        
	    	        System.out.println("REsponse Code : "+responseCode);
	    	       
	    	        if (responseCode == HttpURLConnection.HTTP_OK) 
	    	        {
	    	        	// Map<String,String> dataToSend = new HashMap<String,String>();
	    	   	        // String encodedStr = getEncodedData(dataToSend);
	    	   	     
	    	        	/*   OutputStreamWriter writer = new OutputStreamWriter(conection.getOutputStream());
	    	     	      writer.write(encodedStr);
	    	     	      writer.flush();
	    	     	    */  
	    	        	   StringBuilder sb = new StringBuilder();
	    	               reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
	    	              
	    	               while((responseData = reader.readLine()) != null) 
	    	               { 
	    	                   sb.append(responseData + "\n");     
	    	               }
	    	               responseData = sb.toString();
	    	               System.out.println("#### Response : "+responseData);
		    	            
	    	               ObjectMapper objectMapper = new ObjectMapper();
	    	               objectMapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
	    	               objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
	    	               oldBillPreviewModel  = objectMapper.readValue(responseData, OldBillPreviewModel.class);
	    	               
	    	               if(oldBillPreviewModel.getStatusMessage() != null)
	    	               {
	    	            	   oldBillPreviewModel.setStatusmsg(oldBillPreviewModel.getStatusMessage());
	    	               }
	    	            //   userDetails.setIdfTODAvg("0.0");
	    	               System.out.println("#### Old BillPreview Data : "+oldBillPreviewModel.toString());
	    	               return new ResponseEntity<>(oldBillPreviewModel,HttpStatus.OK);
	    	        } else {
	    	            System.out.println("GET NOT WORKED");
	    	        }
	    	    }
	    	    
	    	    catch(Exception e) {
     	         	System.out.println("## Error While calling..: "+e);
     	         	 statusMap.put("status", "ERROR");
    				 statusMap.put("statusmsg", "E01 : "+e.getMessage());
    				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
                  
	    	    }
	     		return new ResponseEntity<>(oldBillPreviewModel,HttpStatus.OK);
	     	}
	    	else {
	    					System.out.println("BILL PREVIIEW : INVALID ACCOUNT NUMBER : "+accountNumber);
	    		 statusMap.put("status", "ERROR");
				 statusMap.put("statusmsg", "Account Number Not Valid");
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
	    	}
	     }
}
