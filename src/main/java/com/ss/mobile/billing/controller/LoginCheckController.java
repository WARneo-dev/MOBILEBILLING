package com.ss.mobile.billing.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ss.mobile.billing.model.EmployeeLoginDetailsModal; 


 
@RestController
@RequestMapping("/api/v1/LoginProcess")
public class LoginCheckController {
 
	 
	@GetMapping("/login")
    public ResponseEntity<?> getLoginDetails( 
			@RequestParam("appUserName") String appUserName,
			@RequestParam("appUserValue") String appUserValue,
    		@RequestParam("userimei") String userimei)
	{
		String responseData="";
		Map<String, String> statusMap = new HashMap<String, String>();
	 	
		if(userimei == null || appUserName == null || appUserValue == null) 
		{
			statusMap.put("STATUS", "ERROR");
			statusMap.put("STATUSMSG", "Invalid Data");			
		}
 		
 		
		BufferedReader reader = null;
		EmployeeLoginDetailsModal employeeLoginDetailsModal = null;
		employeeLoginDetailsModal = new EmployeeLoginDetailsModal();
			try {	
				URL url= null;
		    	System.out.println("# Calling Login Details Service ");
		    	url = new URL("http://10.1.2.83:8080/metering/MobApplogin.htm?username="+appUserName+"&userpassword="+appUserValue+"&userimei="+userimei);
//		    	url = new URL("http://10.1.8.30:8080/metering/MobApplogin.htm?username="+appUserName+"&userpassword="+appUserValue+"&userimei="+userimei);
		    	HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		        connection.setRequestMethod("GET");
		        connection.setDoOutput(true);
				           
		        int responseCode = connection.getResponseCode();
		        
		        if (responseCode == HttpURLConnection.HTTP_OK) 
		        {
		        	StringBuilder sb = new StringBuilder();
   	               	reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
   	              
	   	               while((responseData = reader.readLine()) != null) 
	   	               { 
	   	                   sb.append(responseData + "\n");     
	   	               }
	   	               responseData = sb.toString();
	   	               
	   	            ObjectMapper objectMapper = new ObjectMapper();
	   	            objectMapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
	   	            objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
	   	            employeeLoginDetailsModal  = objectMapper.readValue(responseData, EmployeeLoginDetailsModal.class);
	   	            
	   	            if(employeeLoginDetailsModal!=null && employeeLoginDetailsModal.getEmpUserId()!=null)
	   	            {
	   	            	employeeLoginDetailsModal.setStatus("success");
	   	            	employeeLoginDetailsModal.setStatusmsg("success");
	   	            	 	return new ResponseEntity<>(employeeLoginDetailsModal,HttpStatus.OK);
	   	            }
	   	            else 
	   	            {
	   	            	statusMap.put("status", "ERROR");
		   				statusMap.put("statusmsg", "Invalid Login Details...");
		   				return new ResponseEntity<>(statusMap,HttpStatus.OK);
	   	            }
		         }
		        else 
		        {
		            statusMap.put("status", "ERROR");
	   				statusMap.put("statusmsg", "Login Details service failed.");
	   				return new ResponseEntity<>(statusMap,HttpStatus.OK);
		        }
		        
			}
			catch(Exception e) {
 	         	System.out.println("## Error While calling Login Details Services."+e);
 	         	 statusMap.put("status", "ERROR");
				 statusMap.put("statusmsg", "E01 : "+e.getMessage());
				 return new ResponseEntity<>(statusMap,HttpStatus.OK);              
    	    }
	}	
}
