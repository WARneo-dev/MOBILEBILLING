package com.ss.mobile.billing.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.MeterReaderRouteModel;
import com.ss.mobile.billing.repository.BookGroupRepository;
import com.ss.mobile.billing.repository.MeterReaderRouteRepository;
import com.ss.mobile.billing.resources.APIKeyProperties;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class OffLineBillprocessController {
	
	private final APIKeyProperties apiKeyProperties;
	
	private final MeterReaderRouteRepository meterReaderRouteRepository;
	
	@GetMapping("/api/v1/offLineBookDetails/getData")
    public ResponseEntity<?> offLineBookDetails(
    		@RequestParam("appReleaseId") String appReleaseId,
			@RequestParam("appServiceKey") String appServiceKey, 
			@RequestParam("appUserName") String appUserName,
			@RequestParam("appUserValue") String appUserValue,
			@RequestParam("userCode") String userCode,
			@RequestParam("userimei") String userimei,
			@RequestParam("latitude") double latitude,
			@RequestParam("longitude") double longitude,
			@RequestParam("officeId") String officeId,
			@RequestParam("billGroup") String billGroup,
			@RequestParam("categoryId") String categoryId,
			@RequestParam("meterReaderCode") String meterReaderCode,
			@RequestParam("readerOfficeId") String readerCurrentOfficeId)
	{

		String responseData = "";
		Map<String, String> statusMap = new HashMap<String, String>();
		BufferedReader reader = null;

		List<MeterReaderRouteModel> findBookIdByReader = null;

		String apikay = apiKeyProperties.getApiKey();

		String releaseId = apiKeyProperties.getReleaseId();
		/* Check apiKey */
		if (appServiceKey == null || "".equals(appServiceKey.trim()) || appServiceKey.trim().length() < 20) {
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}

		if (releaseId == null || "".equals(releaseId.trim()) || releaseId.trim().length() < 2) {
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER05: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}

		if (meterReaderCode == null || "".equals(meterReaderCode.trim()) || meterReaderCode.trim().length() < 5) {
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER02: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}

		if (appUserName == null || "".equals(appUserName.trim()) || appUserName.trim().length() < 2) {
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER03: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		if (readerCurrentOfficeId == null || "".equals(readerCurrentOfficeId)
				|| readerCurrentOfficeId.equalsIgnoreCase("NULL") || readerCurrentOfficeId.trim().length() < 1) {
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ERNOF: You Cannot generate bill now. Please contact support team.");
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		appServiceKey = appServiceKey.replace("%24", "$");
		appServiceKey = appServiceKey.replace("%40", "@");

		if (!apikay.equals(appServiceKey)) {
			System.out.println("#### KEY MISMATCHED");
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER04: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}

		/* Check App Version */
		if (!releaseId.equals(appReleaseId)) {
			System.out.println("#### APP VERSION MISMATCHED");
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "Please update app");
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
		System.out.println("## Metere Reader User Code :: " + meterReaderCode);
		if (meterReaderCode == null || meterReaderCode.trim().length() <= 0) {
			return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
		}

		try {
			findBookIdByReader = meterReaderRouteRepository.findBookIdByReader(appUserName,officeId);
		} catch (Exception e) {
			System.out.println("## Error While calling..: " + e);
			statusMap.put("status", "ERROR");
			statusMap.put("statusmsg", "E01 : " + e.getMessage());
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}

		try {

			if (findBookIdByReader != null && findBookIdByReader.size() > 0
					&& findBookIdByReader.get(0).getBookId() == null) {

				URL url = null;
				System.out.println("# Calling offLine Book Details API Details");
				url = new URL(apiKeyProperties.getMeteringUrl() + "/OfflineRdgDetailsAPI.htm?officeId=" + officeId + "&billGroup=" + billGroup + "&categoryId=" + categoryId);
				System.out.println("Url :" + url);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();
				connection.setRequestMethod("GET");
				connection.setDoOutput(true);

				int responseCode = connection.getResponseCode();
				System.out.println("Response Code : " + responseCode);

				if (responseCode == HttpURLConnection.HTTP_OK) {
					StringBuilder sb = new StringBuilder();
					System.out.println("GET NOT WORKED");
					reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

					while ((responseData = reader.readLine()) != null) {
						sb.append(responseData + "\n");
					}
					responseData = sb.toString();
					System.out.println("#### Response : " + responseData);
					return new ResponseEntity<>(responseData, HttpStatus.OK);

				} else {
					statusMap.put("status", "ERROR");
					statusMap.put("statusmsg", "offLine Book Details service failed.");
					return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
				}

			} else {
				
				List<Object> bookIdsList = new ArrayList<Object>();
				
				findBookIdByReader.stream()
				.filter(meterReaderRouteModel -> billGroup.equals(meterReaderRouteModel.getBillGroup()))
				.forEach(filterMeterReaderRouteModel-> bookIdsList.add(filterMeterReaderRouteModel.getBookNo()));

//				for (MeterReaderRouteModel meterReaderRouteModel : findBookIdByReader) {
//					List<BookGroupDataModel> findByBookId = bookGroupRepository.findByBookId(meterReaderRouteModel.getBookId());
//					if (!findByBookId.isEmpty() && findByBookId.get(0) != null) {
//						bookIdsList.add(findByBookId.get(0).getBookCode());
//					}
//				}
				
				System.out.println("#### Response : " + bookIdsList);

				HashMap<String, Object> bookIdsMap = new HashMap<>();
				
				bookIdsMap.put("status", "SUCCESS");
				bookIdsMap.put("bookList", bookIdsList);

				return new ResponseEntity<>(bookIdsMap, HttpStatus.OK);
			}

		} catch (Exception e) {
			System.out.println("## Error While calling..: " + e);
			statusMap.put("status", "ERROR");
			statusMap.put("statusmsg", "E01 : " + e.getMessage());
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
	}
	
	@PostMapping("/api/v1/offLineUploadService/getData")
    public ResponseEntity<?> offLineUploadData(
    		@RequestParam("appReleaseId") String appReleaseId,
			@RequestParam("appServiceKey") String appServiceKey, 
			@RequestParam("appUserName") String appUserName,
			@RequestParam("appUserValue") String appUserValue,
			@RequestParam("userimei") String userimei,
			@RequestParam("officeId") String officeId,
			@RequestParam("bookId") String bookId,
			@RequestParam("group") String group,
			@RequestParam("accountNumber") String accountNumber)
	{
		 
		String responseData="";
		Map<String, String> statusMap = new HashMap<String, String>();
		BufferedReader reader = null;
		String apikay = apiKeyProperties.getApiKey();
		
		String releaseId = apiKeyProperties.getReleaseId();
		/* Check apiKey */		
		if(appServiceKey == null || "".equals(appServiceKey.trim()) || appServiceKey.trim().length()<20)
		{
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
	
		if(releaseId == null || "".equals(releaseId.trim()) || releaseId.trim().length()<2)
		{
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER05: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		
		if(appUserName == null || "".equals(appUserName.trim()) || appUserName.trim().length()<2)
		{
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER03: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		
		appServiceKey = appServiceKey.replace("%24","$");
		appServiceKey = appServiceKey.replace("%40","@");
	
		if(!apikay.equals(appServiceKey))
		{
			System.out.println("#### KEY MISMATCHED");
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER04: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		
		/* Check App Version */
		if(!releaseId.equals(appReleaseId))
		{
			System.out.println("#### APP VERSION MISMATCHED");
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "Please update app");
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
		
 		try {	
				URL url= null;
		    	System.out.println("# Calling offLine Upload API Service.");
		    	url = new URL(apiKeyProperties.getBillingUrl()+"/OffLineMobileUploadData.htm?officeId="+officeId+"&bookId="+bookId+"&grp="+group+"&accountNumber="+accountNumber);
		    	System.out.println("Url :"+url);
		    	HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		        connection.setRequestMethod("GET");
		        connection.setDoOutput(true);
				           
		        int responseCode = connection.getResponseCode();
		        System.out.println("Response Code : "+responseCode);
		        
		        if (responseCode == HttpURLConnection.HTTP_OK) 
		        {
		        	StringBuilder sb = new StringBuilder();
		        	System.out.println("GET NOT WORKED");
   	               	reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
   	              
	   	               while((responseData = reader.readLine()) != null) 
	   	               { 
	   	                   sb.append(responseData + "\n");     
	   	               }
	   	               responseData = sb.toString();
	   	               System.out.println("#### Response : "+responseData);	  
	   	            
	   	               if(responseData!=null && responseData.length() < 4) {
		   	            	statusMap.put("status", "FAILED");
		   	            	statusMap.put("statusmsg", "Upload data not available for give input data.");
		   	            	return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
	   	               }else {
		   	            	return new ResponseEntity<>(responseData, HttpStatus.OK);
	   	               }
		   	            /*
		   	            // Encoding string  
		   	            Base64.Encoder encoder = Base64.getEncoder();     
		   	            String str = encoder.encodeToString(responseData.getBytes());  
		   	            System.out.println("Encoded string: "+str);  
	   	            
	   	          
		   	            // Decoding string  
			   	         Base64.Decoder decoder = Base64.getDecoder();
			   	         String dStr = new String(decoder.decode(str));  
			   	         System.out.println("Decoded string: "+dStr);  
			   	       */	
		        } else {
		            statusMap.put("status", "ERROR");
	   				statusMap.put("statusmsg", "OffLine Upload API service failed.");
	   				return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
		        }
		        
			}catch(Exception e) {
 	         	System.out.println("## Error While calling..: "+e);
 	         	 statusMap.put("status", "ERROR");
				 statusMap.put("statusmsg", "E01 : "+e.getMessage());
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);              
    	    }
 			
		 	
	}

	@PostMapping("/api/v1/offLineUploadLpsService/getLpsData")
    public ResponseEntity<?> offLineLpsUploadData(
    		@RequestParam("appReleaseId") String appReleaseId,
			@RequestParam("appServiceKey") String appServiceKey, 
			@RequestParam("appUserName") String appUserName,
			@RequestParam("appUserValue") String appUserValue,
			@RequestParam("userimei") String userimei,
			@RequestParam("officeId") String officeId,
			@RequestParam("bookId") String bookId,
			@RequestParam("group") String group,
			@RequestParam("accountNumber") String accountNumber)
	{
		 
		String responseData="";
		Map<String, String> statusMap = new HashMap<String, String>();
		BufferedReader reader = null;
		String apikay = apiKeyProperties.getApiKey();
		
		String releaseId = apiKeyProperties.getReleaseId();
		/* Check apiKey */	
		if(appServiceKey == null || "".equals(appServiceKey.trim()) || appServiceKey.trim().length()<20)
		{
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
	
		if(releaseId == null || "".equals(releaseId.trim()) || releaseId.trim().length()<2)
		{
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER05: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		
		if(appUserName == null || "".equals(appUserName.trim()) || appUserName.trim().length()<2)
		{
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER03: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		
		appServiceKey = appServiceKey.replace("%24","$");
		appServiceKey = appServiceKey.replace("%40","@");
	
		if(!apikay.equals(appServiceKey))
		{
			System.out.println("#### KEY MISMATCHED");
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER04: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		
		/* Check App Version */
		if(!releaseId.equals(appReleaseId))
		{
			System.out.println("#### APP VERSION MISMATCHED");
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "Please update app");
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
		
 		try {	
				URL url= null;
		    	System.out.println("# Calling offLine Upload API Service.");
		    	url = new URL(apiKeyProperties.getBillingUrl()+"/OffLineMobileUpload/getWithLpsData.htm?officeId="+officeId+"&bookId="+bookId+"&grp="+group+"&accountNumber="+accountNumber);
		    	System.out.println("Url :"+url);
		    	HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		        connection.setRequestMethod("GET");
		        connection.setDoOutput(true);
				           
		        int responseCode = connection.getResponseCode();
		        System.out.println("Response Code : "+responseCode);
		        
		        if (responseCode == HttpURLConnection.HTTP_OK) 
		        {
		        	StringBuilder sb = new StringBuilder();
		        	System.out.println("GET NOT WORKED");
   	               	reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
   	              
	   	               while((responseData = reader.readLine()) != null) 
	   	               { 
	   	                   sb.append(responseData + "\n");     
	   	               }
	   	               responseData = sb.toString();
	   	               System.out.println("#### Response : "+responseData);	  
	   	            
	   	               if(responseData!=null && responseData.length() < 4) {
		   	            	statusMap.put("status", "FAILED");
		   	            	statusMap.put("statusmsg", "Upload data not available for give input data.");
		   	            	return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
	   	               }else {
		   	            	return new ResponseEntity<>(responseData, HttpStatus.OK);
	   	               }
		   	            /*
		   	            // Encoding string  
		   	            Base64.Encoder encoder = Base64.getEncoder();     
		   	            String str = encoder.encodeToString(responseData.getBytes());  
		   	            System.out.println("Encoded string: "+str);  
	   	            
	   	          
		   	            // Decoding string  
			   	         Base64.Decoder decoder = Base64.getDecoder();
			   	         String dStr = new String(decoder.decode(str));  
			   	         System.out.println("Decoded string: "+dStr);  
			   	       */	
		        } else {
		            statusMap.put("status", "ERROR");
	   				statusMap.put("statusmsg", "OffLine Upload API service failed.");
	   				return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
		        }
		        
			}catch(Exception e) {
 	         	System.out.println("## Error While calling..: "+e);
 	         	 statusMap.put("status", "ERROR");
				 statusMap.put("statusmsg", "E01 : "+e.getMessage());
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);              
    	    }
 			
		 	
	}
	
	@PostMapping("/api/v1/offLineDownLoadProcess")
    public ResponseEntity<?> offLineDownLoadProcess(
    		@RequestParam("appReleaseId") String appReleaseId,
			@RequestParam("appServiceKey") String appServiceKey, 
			@RequestParam("appUserName") String appUserName,
			@RequestParam("appUserValue") String appUserValue,
			@RequestParam("userId") String userId,
			@RequestParam("officeCode") String officeCode,
			@RequestParam("bookNO") String bookNO,
			@RequestParam("group") String group,
			@RequestParam("officeId") String officeId,
			@RequestParam("meterReaderCode") String meterReaderCode,
			@RequestParam("latitude") String latitude,
			@RequestParam("longitude") String longitude,	
			@RequestParam("userimei") String iemi,
			@RequestBody  String downloadData)
	{
		String responseData="";
		Map<String, String> statusMap = new HashMap<String, String>();
		BufferedReader reader = null;
		String apikay = apiKeyProperties.getApiKey();
		
		String releaseId = apiKeyProperties.getReleaseId();
		/* Check apiKey */		
		if(appServiceKey == null || "".equals(appServiceKey.trim()) || appServiceKey.trim().length()<20)
		{
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
	
		if(releaseId == null || "".equals(releaseId.trim()) || releaseId.trim().length()<2)
		{
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER05: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		
		if(appUserName == null || "".equals(appUserName.trim()) || appUserName.trim().length()<2)
		{
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER03: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		
		appServiceKey = appServiceKey.replace("%24","$");
		appServiceKey = appServiceKey.replace("%40","@");
	
		if(!apikay.equals(appServiceKey))
		{
			System.out.println("#### KEY MISMATCHED");
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER04: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		
		/* Check App Version */
		if(!releaseId.equals(appReleaseId))
		{
			System.out.println("#### APP VERSION MISMATCHED");
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "Please update app");
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
		
 		try {	
				URL url= null;
		    	System.out.println("# Calling OffLine DownLoad API service ");
		    	url = new URL(apiKeyProperties.getBillingUrl()+"/OffLineMobile/downLoadData.htm?officeCode="+officeCode+"&bookNo="+bookNO+"&grp="+group+"&officeId="+officeId+"&userId="+userId+"&meterReaderCode="+meterReaderCode+"&latitude="+latitude+"&longitude="+longitude+"&iemi="+iemi+"&releaseId="+releaseId+"&responseData="+downloadData);
		    	System.out.println("Url :"+url);
		    	HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		        connection.setRequestMethod("GET");
		        connection.setDoOutput(true);
				           
		        int responseCode = connection.getResponseCode();
		        System.out.println("Response Code : "+responseCode);
		        
		        if (responseCode == HttpURLConnection.HTTP_OK) 
		        {
		        	StringBuilder sb = new StringBuilder();
		        	System.out.println("GET NOT WORKED");
   	               	reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
   	              
	   	               while((responseData = reader.readLine()) != null) 
	   	               { 
	   	                   sb.append(responseData + "\n");     
	   	               }
	   	               responseData = sb.toString();
	   	               System.out.println("#### Response : "+responseData);	  
	   	            connection.disconnect();
	   	            if(responseData!=null && responseData.length() < 4) {
	   	            	statusMap.put("status", "FAILED");
	   	            	statusMap.put("statusmsg", "DownLoad process not completed for give data.");
	   	            	return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
   	               }else{
	   	            	statusMap.put("status", "SUCCESS");
	   	            	statusMap.put("statusmsg", responseData);
	   	            	return new ResponseEntity<>(statusMap, HttpStatus.OK);
   	               }
		        	
		        } else {
		            statusMap.put("status", "ERROR");
	   				statusMap.put("statusmsg", "OffLine DownLoad API service failed.");
	   				return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
		        }
		        
			}catch(Exception e) {
 	         	System.out.println("## Error While calling..: "+e);
 	         	 statusMap.put("status", "ERROR");
				 statusMap.put("statusmsg", "E01 : "+e.getMessage());
				 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);              
    	    }
	}
}
