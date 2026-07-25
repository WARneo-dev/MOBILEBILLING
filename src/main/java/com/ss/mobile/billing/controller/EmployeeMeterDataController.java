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
import java.util.Map;
import java.util.Optional;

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
import com.ss.mobile.billing.model.LTMeterReading;
import com.ss.mobile.billing.model.MeterReading;
import com.ss.mobile.billing.model.MeterReadingParameters;
import com.ss.mobile.billing.model.OldBillPreviewModel;
import com.ss.mobile.billing.model.User;
import com.ss.mobile.billing.model.UserData;
import com.ss.mobile.billing.repository.MeterReadingRepository;
import com.ss.mobile.billing.repository.UserRepository;
import com.ss.mobile.billing.resources.APIKeyProperties;
import com.ss.mobile.billing.resources.GeneralKeys;
import com.ss.mobile.billing.resources.MessageDetails;
import com.ss.mobile.billing.resources.ValidateMeterData;
import com.ss.mobile.billing.service.MeterStatusService;

@RestController
public class EmployeeMeterDataController {

 
	@Autowired
	private MeterReadingRepository meterReadingRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private MeterStatusService meterStatusService;
	
	@Autowired
	private APIKeyProperties apiKeyProperties; 

	@PostMapping("/api/v1/meterdata/genbill/{bill}/{billType}")
	public ResponseEntity<?> saveReadingData(@RequestBody MeterReading readingdata,
			//@PathVariable MeterParameters meterParameters,
			@PathVariable String bill, @PathVariable String billType)
	{
		String responseData="";
		Map<String, String> messageMap = ValidateMeterData.validateReadingData(readingdata);
		System.out.println("## Start Message Got...");
		if(messageMap == null || messageMap.get("statusCode").equalsIgnoreCase("ERROR"))
		{
			return new ResponseEntity<>(messageMap, HttpStatus.EXPECTATION_FAILED);
		}
		System.out.println("## End Message Got...");
		Optional<LTMeterReading> existingData = null;
		int month = 12, year = 2020;
		try{
			existingData = meterReadingRepository.findLatestMeterReacord(readingdata.getAccountNumber(), month,year);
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
			return new ResponseEntity<>(messageDetails.getMessage("Error",MessageDetails.READING_EXISTS), HttpStatus.BAD_REQUEST);
		}
		
		
		if(bill.equals("BILL"))
		{
 		  System.out.println("# Meter Data BILL : "+readingdata.toString());
		}
		
		if(bill.equals("NOBILL"))
		{
 		  System.out.println("# Meter Data NO BILL: "+readingdata.toString());
		} 
		
		if(billType.equals("LTBILL"))
		{
			String meterStatus = null;
			try{
				meterStatus = meterStatusService.getMeterStatusIdByCode(readingdata.getMeterStatus());
			}
			catch(Exception e) {
				meterStatus = null;
			}
			
			if(meterStatus == null || meterStatus.trim().equals(""))
			{
				return new ResponseEntity<>(MessageDetails.WRONG_METER_STATUS, HttpStatus.BAD_REQUEST);
			}
		
		    
			System.out.println("# Meter Data LT BILL: "+readingdata.toString());
			readingdata.setInsertDate(LocalDateTime.now());
			readingdata.setRowStatus(1);
			System.out.println("## Month Value :: "+LocalDateTime.now().getMonthValue());
			System.out.println("## Month :: "+LocalDateTime.now().getMonth());
			
			readingdata.setMonthOf(LocalDateTime.now().getMonthValue());
			readingdata.setYearOf(LocalDateTime.now().getYear());
			meterReadingRepository.save(readingdata);
			responseData = callMeterAPIForBilling(readingdata, meterStatus );
			System.out.println("#Response from Bill Service : "+responseData);
		}
		/*Map<String, String> message = new HashMap<String, String>();
		message.put("STATUS", "SUCCESS")*/;
		return new ResponseEntity<>(responseData, HttpStatus.CREATED);
	}
	
	/* Consumer Details */
	    @PostMapping("api/v1/meterdata/getConsumerDetails/LTConsumer")
	    public ResponseEntity<?> login(@RequestParam("accountNumber") String accountNumber, 
	    		@RequestParam("serviceValue") String serviceValue,
	    		@RequestParam("userCode") String userCode, 
	    		@RequestParam("scNo") String scNo,
	    		@RequestParam("mtrNo") String mtrNo,
	    		@RequestParam("divCode") String divCode,
	    		@RequestParam("officeId") String officeId
	    		 	)
	    {
	    	 
	    	
	     	String responseData=null;
	     	UserData userDetails =  new UserData();
	    	System.out.println("# GET CONSUMER DETAILS ::.............."+accountNumber);
	     /*	if(serviceValue == null || serviceValue.trim().length()<=0  )
	    	{
	    		return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
	    	}
	     	else {
	     			serviceValue = serviceValue.replace("%24","$");
	     			serviceValue = serviceValue.replace("%40","@");
	     			if(!serviceValue.equals(GeneralKeys.APP_KEY))
	     			{
	     				return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
	     			 }
	     		  }
	    	
	    */	/*if(userCode == null || userCode.trim().length()<=0)
	    	{
	    		return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
	    	}
	    	else {
	    		    Optional<User> user =  userRepository.findByUserCode(userCode);
	    		    if(user == null || user.get() == null || user.get().getActiveStatus()==null || user.get().getActiveStatus() != 1 )
	    		    {
	    		    	return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
	    		    }
	    	}
	    	*/
	    	System.out.println("@ Account Number : "+accountNumber);
	    	if(accountNumber != null && accountNumber.trim().length()>= GeneralKeys.CONSUMER_ACCOUNT_NUMBER_MIN_LENGTH && accountNumber.trim().length()<= GeneralKeys.CONSUMER_ACCOUNT_NUMBER_MAX_LENGTH)
	    	{ 
	    		BufferedReader reader = null;
	    		try
	    	    {
	    	    	System.out.println("# Calling Consumer Details");
	    	    	String params ="&userkey=UPCL_RK_$UPCL_RK_$&userID=4007&scNo="+scNo+"&mtrNo="+mtrNo+"&divCode="+divCode+"&officeId="+officeId;
	    	    	
	    	    	URL url = new URL(apiKeyProperties.getMeteringUrl()+"/consumerinfo.htm?accNo="+accountNumber+params);
	    	    	
	    	    	//String readLine = null;
	    	        
	    	    	HttpURLConnection connection = (HttpURLConnection) url.openConnection();
	    	        connection.setRequestMethod("GET");
	    	        connection.setDoOutput(true);
	    			           
	    	        int responseCode = connection.getResponseCode();
	    	        
	    	        System.out.println("REsponse Code : "+responseCode);
	    	       
	    	        if (responseCode == HttpURLConnection.HTTP_OK) 
	    	        {
	    	        	 Map<String,String> dataToSend = new HashMap<String,String>();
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
	    	               userDetails = objectMapper.readValue(responseData, UserData.class);
	    	            //   userDetails.setIdfTODAvg("0.0");
	    	               System.out.println("#### User Details With Capping Units: "+userDetails.toString());
	    	      
	    	        } else {
	    	            System.out.println("GET NOT WORKED");
	    	        }
	    	    }
	    	    
	    	    catch(Exception e) {
     	         	System.out.println("## Error While calling..: "+e);
	    	    	userDetails.setSTATUS("FAILED");
	    	    	userDetails.setSTATUSMSG("Error : "+e.getMessage());
		    		return new ResponseEntity<>(userDetails,HttpStatus.OK);
	    	    }
	     		return new ResponseEntity<>(userDetails,HttpStatus.OK);
	     	}
	    	else {
	    		return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);
	    	}
	     }
	/* End Consumer Details*/
	    
	    
	    /* Call Meter API */
	    public String callMeterAPIForBilling(MeterReading meterReadingData, String meterStatus )
	    {
	     	System.out.println("## CALLING METER API...............");
	     	String responseData=null;
	     	BufferedReader reader = null;
	    		try
	    	    {
	    			MeterReadingParameters readingData = new MeterReadingParameters();
	    			readingData.setAccountNumber(meterReadingData.getAccountNumber());
	    			readingData.setPresentmd(""+meterReadingData.getCurrentCmd());
	    			readingData.setPresentReadingkvah(""+meterReadingData.getFinalKvahReading());
	    			readingData.setPresentReadingkwh(""+meterReadingData.getFinalKwhReading());
	    			readingData.setPresentStatus(meterStatus);
	    			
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
	    	    	
	    	        String readLine = null;
	    	        
	    	        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
	    	        connection.setRequestMethod("POST");
	    	        connection.setDoOutput(true);
	    			           
	    	        int responseCode = connection.getResponseCode();
	    	        
	    	        System.out.println("Meter API Response Code : "+responseCode);
	    	       
	    	        if (responseCode == HttpURLConnection.HTTP_OK) 
	    	        {
	    	        	 Map<String,String> dataToSend = new HashMap<String,String>();
	    	   	          StringBuilder sb = new StringBuilder();
	    	              reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
	    	              
	    	               while((responseData = reader.readLine()) != null) 
	    	               { 
	    	                   sb.append(responseData + "\n");     
	    	               }
	    	               responseData = sb.toString();
	    	               System.out.println("#### Response : "+responseData);
		    	            
	    	            /*   ObjectMapper objectMapper = new ObjectMapper();
	    	               objectMapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
	    	               objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
	    	               userDetails = objectMapper.readValue(responseData, UserData.class);
	    	                System.out.println("#### User Details: "+userDetails.toString());*/
	    	      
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
	   
	    @PostMapping("/api/v1/employee/getBillDetails")
		public ResponseEntity<?> getBillEmployeeBillDetails(@RequestParam ("username") String user,
				@RequestParam ("KeyValue") String keyValue,
				@RequestParam ("billMonth") String billMonth,
				@RequestParam ("billYear") String billYear,
				@RequestParam ("accountNumber") String accountNumber,
				@RequestParam ("userimei") String userimei
				)
		 {
	     
	    	   Calendar cal = Calendar.getInstance();
	             cal.setTime(new Date());
	             cal.set(Calendar.HOUR,0);
	             cal.set(Calendar.MINUTE, 0);
	             cal.set(Calendar.SECOND,0);
	          
	    	System.out.println("Get Bill Details : "+user+","+billMonth+","+billYear+","+accountNumber);
	    	String responseData=null; 
           
	     	OldBillPreviewModel oldBillPreviewModel = null;
			Map<String, String> statusMap = new HashMap<String, String>();
			System.out.println("BillPreview : AAAAAAAAAAAA");
			if(keyValue != null)
			{
			   keyValue = keyValue.replace("%24", "$");
				keyValue = keyValue.replace("%40", "@");
				
			}
			System.out.println("BillPreview : BBBBBBBBBB");
			/*
			 * if(keyValue== null || !keyValue.trim().equals(GeneralKeys.APP_KEY))
			 {
				System.out.println("BillPreview : CCCCCCCCCCCC");
				statusMap.put("STATUS", "ERROR");
				 statusMap.put("STATUSMSG", "Not allowed to change now.");
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
			 }
		*/	
			 if(user == null || user.trim().equals("")) {
				 System.out.println("BillPreview : DDDDDDDDDDDDD");
				 statusMap.put("STATUS", "ERROR");
				 statusMap.put("STATUSMSG", "Please re-login application ");
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
		 	 }
		
			 else if(userimei== null || userimei.trim().length()<8) {
				 System.out.println("BillPreview : EEEEEEEEEEE");
				 statusMap.put("STATUS", "ERROR");
				 statusMap.put("STATUSMSG", "Request Values is Not Valid");
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
		 	 }
			 else  {
				 System.out.println("BillPreview : FFFFFFFFFFFFF");
		         Optional<User> userData = null;
		         try{
		        	 userData = userRepository.findByUsername(user);
		        	 System.out.println("BillPreview : GGGGGGGGGGGG");
		        	 if(userData == null || !userData.isPresent())
		        	 {
		        		 System.out.println("BillPreview : HHHHHHHHHHHH");
		        		 statusMap.put("STATUS", "ERROR");
						 statusMap.put("STATUSMSG", "User Data Not Found");
						 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
		        	 }
		         }
		         catch(Exception e) {
		        	 System.out.println("ERROR ..BillPreview :: "+e);
		    		 statusMap.put("STATUS", "ERROR");
					 statusMap.put("STATUSMSG", "Error In User Details.");
					 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
	               }
			   }
		  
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
            	 statusMap.put("STATUS", "ERROR");
				 statusMap.put("STATUSMSG", "Please Enter Bill Month (1 to 12)");
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
             
             }
             try{
                 yy = Integer.parseInt(billYear.trim());
                 
             }
             catch (Exception e){
            	 System.out.println("ERROR : BillPreview 1 : "+e);
            	 statusMap.put("STATUS", "ERROR");
				 statusMap.put("STATUSMSG", "Bill Year Not Found");
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
             
             }
             System.out.println("BillPreview : OOOOOOOOOOOOAAAAAA");
             if(mm<=0 || mm>12){
            	 System.out.println("BillPreview : PPPPPPPPPPPPP");
            	 statusMap.put("STATUS", "ERROR");
				 statusMap.put("STATUSMSG", "Please Enter Proper Bill Month (1 to 12)");
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
             
             } 
             if(yy<=2009 || yy>year){
            	 System.out.println("BillPreview : QQQQQQQQQQQQQQ");
            	 statusMap.put("STATUS", "ERROR");
				 statusMap.put("STATUSMSG", "Please Enter Proper Bill Year)");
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
            	 statusMap.put("STATUS", "ERROR");
				 statusMap.put("STATUSMSG", "101: Bill Month/Year should not be greater than current month Year.");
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
	    	        	 Map<String,String> dataToSend = new HashMap<String,String>();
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
	    	            //   userDetails.setIdfTODAvg("0.0");
	    	               System.out.println("#### Old BillPreview Data : "+oldBillPreviewModel.toString());
	    	               return new ResponseEntity<>(oldBillPreviewModel,HttpStatus.OK);
	    	        } else {
	    	            System.out.println("GET NOT WORKED");
	    	        }
	    	    }
	    	    
	    	    catch(Exception e) {
     	         	System.out.println("## Error While calling..: "+e);
     	         	 statusMap.put("STATUS", "ERROR");
    				 statusMap.put("STATUSMSG", "E01 : "+e.getMessage());
    				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
                  
	    	    }
	     		return new ResponseEntity<>(oldBillPreviewModel,HttpStatus.OK);
	     	}
	    	else {
	    					System.out.println("BILL PREVIIEW : INVALID ACCOUNT NUMBER : "+accountNumber);
	    		 statusMap.put("STATUS", "ERROR");
				 statusMap.put("STATUSMSG", "Account Number Not Valid");
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
	    	}
	     }
		
}
