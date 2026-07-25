package com.ss.mobile.billing.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL; 
import java.time.LocalDateTime;  
import java.util.HashMap;
import java.util.List;
import java.util.Map; 
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin; 
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ss.mobile.billing.model.BillDetailsResponse;
import com.ss.mobile.billing.model.BillExceptionsModal; 
import com.ss.mobile.billing.model.ConsumerDataFromLocal;
import com.ss.mobile.billing.model.ConsumerMasterData; 
import com.ss.mobile.billing.model.MeterReaderMeterReading;
import com.ss.mobile.billing.model.MeterReaderRouteModel;
import com.ss.mobile.billing.model.MeterReaderUser;
import com.ss.mobile.billing.model.MeterReadingParameters;
import com.ss.mobile.billing.repository.BillExceptionsRepository;
import com.ss.mobile.billing.repository.ConsumerMasterDataLocalRepository;
import com.ss.mobile.billing.repository.ConsumerMasterDataRepository; 
import com.ss.mobile.billing.repository.MeterReaderRouteRepository;
import com.ss.mobile.billing.repository.MeterReaderUserRepository;
import com.ss.mobile.billing.resources.APIKeyProperties; 
import com.ss.mobile.billing.resources.MessageDetails;
import com.ss.mobile.billing.resources.ValidateMeterData;
import com.ss.mobile.billing.service.MeterStatusService;

@CrossOrigin(origins = "*")
@RestController
public class MeterReaderLocalMeterDataController {
 	
	@Autowired
	private MeterReaderUserRepository meterReaderUserRepository;
	
	@Autowired
	private MeterStatusService meterStatusService;

	@Autowired
	private APIKeyProperties apiKeyProperties;
	
	@Autowired
	private MeterReaderRouteRepository meterReaderRouteRepository;
	
	
	@Autowired
	private ConsumerMasterDataRepository consumerMasterDataRepository;
 
	@Autowired
	private ConsumerMasterDataLocalRepository 	consumerMasterDataLocalRepository;
	
	@Autowired
	private BillExceptionsRepository billExceptionsRepository;
	
	private ConsumerDataFromLocal consumerDataFromLocal;
 	private BillExceptionsModal billExceptionsModal;
 
	
	@PostMapping("/api/v02/meterReader/mrGenbill/{bill}/{billType}")
	public ResponseEntity<?> saveReadingLocalData(@RequestBody MeterReaderMeterReading meterReaderReadingdata,
			@PathVariable String bill, @PathVariable String billType, 
			@RequestParam("appReleaseId") String appReleaseId,
			@RequestParam("appServiceKey") String appServiceKey, 
			@RequestParam("appUserName") String appUserName,
			@RequestParam("meterReaderCode") String meterReaderCode,
			@RequestParam("latitude") double latitude,
			@RequestParam("longitude") double longitude,			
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
		
		 	
			responseData = callMeterAPIForBilling(meterReaderReadingdata, meterStatus, latitude,  longitude, meterReaderUser.getUserid().toString());
			System.out.println("#Response from Bill Service : "+responseData);
		}
 		return new ResponseEntity<>(responseData, HttpStatus.CREATED);
	}
	     
	    /* Call Meter API */
	    public String callMeterAPIForBilling(MeterReaderMeterReading meterReaderMeterReading, String meterStatus, double lattitude, double  longitude, String meterReaderId )
	    {
	     	System.out.println("## CALLING METER API...............");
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
	    	    	
	    	    	URL url = new URL(apiKeyProperties.getMeteringUrl()+"/MeterRdgsMobApp.htm?&userkey=UPCL_RK_$UPCL_RK_$&userID=4007&mobrdgdata="+jsonStr);
	    	    	
 	    	        
	    	        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
	    	        connection.setRequestMethod("POST");
	    	        connection.setDoOutput(true);
	    			           
	    	        int responseCode = connection.getResponseCode();
	    	        
	    	        System.out.println("Meter API Response Code : "+responseCode);
	    	       
	    	        if (responseCode == HttpURLConnection.HTTP_OK) 
	    	        {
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
	    	            	 //billDetailsResponse.setUserId(Long.valueOf(meterReaderId));
	    	            	 billDetailsResponse.setInsertDate(LocalDateTime.now());
	    	            	 billDetailsResponse.setRowStatus(1);
	    	            	 System.out.println("## Inside Saving.........:: " +billDetailsResponse.toString());
	    	            	/* Commented Due to Not Required in DB2 Production */
	    	            	 // billDetailsDataRepository.save(billDetailsResponse);
	    	                 System.out.println("## Data Saved.........");
	    	                 billDetailsResponse.setUserId(null);
	    	                 consumerDataFromLocal = consumerMasterDataLocalRepository.getDataByAccountNumberForUpdate(billDetailsResponse.getAccountNumber());
	    	                  consumerDataFromLocal.setPreviousMeterReadingDate(billDetailsResponse.getPresentReadingDate());
	    	                  consumerDataFromLocal.setPreviousReadingKwh(""+billDetailsResponse.getCurrReadingKwh());
	    	                  consumerDataFromLocal.setPreviousReadingKvah(""+billDetailsResponse.getCurrReadingKvah());
	    	                  consumerDataFromLocal.setBillProcessFlag("Y");
	    	                  consumerDataFromLocal.setPreviousMeterStatus(billDetailsResponse.getBillBasis());
	    	                  try{
	    	                	  consumerDataFromLocal.setCmdKw(readingData.getPresentmd());
	    	                      consumerDataFromLocal.setPmdkw(readingData.getPresentmd());
	    	                      consumerDataFromLocal.setPmdkva(readingData.getPresentmd());
	    	                      consumerDataFromLocal.setPreviousCmdKw(readingData.getPresentmd()); 
	    	                      consumerDataFromLocal.setCappingUnits(""+billDetailsResponse.getRemainingCappingUnits());
	    	                  }
	    	                  catch(Exception e) {
	    	                   }
	    	                  try{
	    	                	  consumerMasterDataLocalRepository.save(consumerDataFromLocal);
	    	                  }
	    	                  catch(Exception e) {
	    	                	  billExceptionsModal = new BillExceptionsModal();
	    	                	  billExceptionsModal.setAccountNumber(meterReaderMeterReading.getAccountNumber());
	    	                	  billExceptionsModal.setBillDate(billDetailsResponse.getPresentReadingDate());
	    	                	  billExceptionsModal.setInsertDate(LocalDateTime.now());
	    	                	  billExceptionsRepository.save(billExceptionsModal);
	    	                  }
		    	            }
	    	             else {
	    	            	  System.out.println("## Response Returned In Else");
	    	            	  billExceptionsModal = new BillExceptionsModal();
    	                	  billExceptionsModal.setAccountNumber(meterReaderMeterReading.getAccountNumber());
    	                 	  billExceptionsModal.setInsertDate(LocalDateTime.now());
    	                	  billExceptionsRepository.save(billExceptionsModal);
    	               
	    	            	  return responseData;
	    	             }
	    	           }
	    	           catch(Exception e) {
	    	        	   System.out.println("## Error EB012: "+e);
	    	        	   System.out.println("## Response Returned at Error EB012: ");
	    	        	   billExceptionsModal = new BillExceptionsModal();
 	                	  billExceptionsModal.setAccountNumber(meterReaderMeterReading.getAccountNumber());
 	                 	  billExceptionsModal.setInsertDate(LocalDateTime.now());
 	                	  billExceptionsRepository.save(billExceptionsModal);
 	                  
	    	        	   return responseData;
	    	           }
	    	              
	    	        } else {
	    	            System.out.println("SERVICE NOT WORKED");
	    	            responseData = "{\"status\" : \"ERROR\", \"statusmsg\":\"Bill Service Not Responding\"}";
	    	            billExceptionsModal = new BillExceptionsModal();
	                	  billExceptionsModal.setAccountNumber(meterReaderMeterReading.getAccountNumber());
	                 	  billExceptionsModal.setInsertDate(LocalDateTime.now());
	                	  billExceptionsRepository.save(billExceptionsModal);
	                	  return responseData;
	    	        }
	    	    }
	    	    
	    	    catch(Exception e) {
     	         	System.out.println("## Error While calling..: "+e);
     	           billExceptionsModal = new BillExceptionsModal();
             	  billExceptionsModal.setAccountNumber(meterReaderMeterReading.getAccountNumber());
              	  billExceptionsModal.setInsertDate(LocalDateTime.now());
             	  billExceptionsRepository.save(billExceptionsModal);
            
     	         	return responseData;
	    	    }
	     		return responseData;
	     	 
	     }
	   /* End Meter API*/ 
	    
		
	    
	    
	      }
