package com.ss.mobile.billing.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
/*import org.json.JSONArray;
import org.json.JSONObject;
import org.json.parser.JSONParser;
*/
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.resources.APIKeyProperties;

@CrossOrigin(origins = "*")
@RestController
public class MobileOffLineUploadprocessController {
	
	 
	@Autowired
	private APIKeyProperties apiKeyProperties;
	
		
	@CrossOrigin(origins = "*")
	@PostMapping("/api/v1/MobileBilling/OffLineUploadService/getData")
    public ResponseEntity<?> offLineUploadData(
    		@RequestParam("appReleaseId") String appReleaseId,
			@RequestParam("appServiceKey") String appServiceKey, 
			@RequestParam("appUserName") String appUserName,
			@RequestParam("appUserValue") String appUserValue,
			@RequestParam("userimei") String userimei,
			@RequestParam("officeId") String officeId,
			@RequestParam("bookNo") String bookNo,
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
		    	System.out.println("# Calling mobile billing offLine Upload API Service.");
		    	url = new URL(apiKeyProperties.getBillingUrl()+"/mobileBilling/upLoadData.htm?officeId="+officeId+"&bookNo="+bookNo+"&grp="+group+"&accountNumber="+accountNumber);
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
		   	      
		        } else {
		            statusMap.put("status", "ERROR");
	   				statusMap.put("statusmsg", "OffLine mobile billing Upload API service failed.");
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
