package com.ss.mobile.billing.resources;

import java.util.HashMap;
import java.util.Map;

import com.ss.mobile.billing.model.MeterReaderMeterReading;
import com.ss.mobile.billing.model.MeterReading;

 
public class ValidateMeterData {
	public static boolean validateLocation(double latitude, double longitude) 
	{
		boolean flg = true;
	   if(latitude >= -90.0 && latitude <= 90.0 && longitude>=-180.0 && longitude <= 180.0)
	   {
		   flg = true;
	   }
	   else
	   {
		   flg = false;
	   }
	   
	   return flg;
	}
	
	public static Map<String, String> validateReadingData(MeterReading meterReading) {

		String message = null;
		
		Map<String, String> messageMap = new HashMap<String, String>();
		
		
		if(meterReading == null) {
			message = MessageDetails.OBJECT_NOT_NULL;
	  	}
		/*else if(meterReading.getImieNumber() == null || meterReading.getImieNumber().trim().length()<10 )
		{
			message = MessageDetails.UN_AUTHORIZED;
	 	}
	  
		if(meterReading.getImieNumber().trim().length()>10)
		{
			BigDecimal bd = new BigDecimal(meterReading.getImieNumber().trim());
			if (!isValidIMEI(bd.longValue())) {
				message = MessageDetails.UN_AUTHORIZED;
	 		}
		}
	
	 if(meterReading.getEmployeeId() == null || meterReading.getEmployeeId().trim().length()<5)
		{
			message = MessageDetails.UN_AUTHORIZED;
		}*/
	 else if(meterReading.getAccountNumber() == null || meterReading.getAccountNumber().trim().length()<10) {
			message =  MessageDetails.INVALID_ACCOUNT_NUMBER;
			
		}
		
		/*else if(meterReading.getCurrentCmd() == null || meterReading.getCurrentCmd()<=0) {
			message = MessageDetails.MD_NOT_NULL;
		}*/
		else if(meterReading.getFinalKvahReading() == null && meterReading.getFinalKwhReading() == null )
		{
			message = MessageDetails.READING_NOT_NULL;
		}
		
		else if(meterReading.getFinalKvahReading()<=0 || meterReading.getFinalKwhReading()<0)
		{
			message = MessageDetails.READING_NOT_NULL;
		}
		else if(meterReading.getMeterStatus() == null || meterReading.getMeterStatus().trim().equals("") )
		{
			message = MessageDetails.WRONG_METER_STATUS;
		} 
		
		if(message == null) {
			messageMap.put("statusCode", "SUCCESS");
 		}
		else {
 				messageMap.put("statusCode", "ERROR");
 				messageMap.put("status", message);
 		}
		return messageMap;
	}

	public static boolean isValidIMEI(long num){
		boolean flg =false;
		String s = Long.toString(num); 
        int len = s.length(); 
  
        if (len != 15) 
            return false; 
  
        int sum = 0; 
        for (int i = len; i >= 1; i--) 
        { 
            int d = (int)(num % 10); 
  
            // Doubling every alternate digit 
            if (i % 2 == 0) 
                d = 2 * d; 
  
            // Finding sum of the digits 
            sum += sumDigits(d); 
            num = num / 10; 
        } 
  
        return (sum % 10 == 0);
		 
	}
	 static int sumDigits(int n) 
	    { 
	        int a = 0; 
	        while (n > 0) 
	        { 
	            a = a + n % 10; 
	            n = n / 10; 
	        } 
	        return a; 
	    } 
	 
	 /* Data validation for Meter Reader Data */
	 
	 public static Map<String, String> validateReadingData(MeterReaderMeterReading meterReading, String Source) {

			String message = null;
			
			Map<String, String> messageMap = new HashMap<String, String>();
			
			
			if(meterReading == null) {
				message = MessageDetails.OBJECT_NOT_NULL;
		  	}
			/*else if(meterReading.getImieNumber() == null || meterReading.getImieNumber().trim().length()<10 )
			{
				message = MessageDetails.UN_AUTHORIZED;
		 	}
		  
			if(meterReading.getImieNumber().trim().length()>10)
			{
				BigDecimal bd = new BigDecimal(meterReading.getImieNumber().trim());
				if (!isValidIMEI(bd.longValue())) {
					message = MessageDetails.UN_AUTHORIZED;
		 		}
			}
		
		 if(meterReading.getEmployeeId() == null || meterReading.getEmployeeId().trim().length()<5)
			{
				message = MessageDetails.UN_AUTHORIZED;
			}*/
		 else if(meterReading.getAccountNumber() == null || meterReading.getAccountNumber().trim().length()<10) {
				message =  MessageDetails.INVALID_ACCOUNT_NUMBER;
				
			}
			
			/*else if(meterReading.getCurrentCmd() == null || meterReading.getCurrentCmd()<=0) {
				message = MessageDetails.MD_NOT_NULL;
			}*/
			else if(meterReading.getFinalKvahReading() == null && meterReading.getFinalKwhReading() == null )
			{
				message = MessageDetails.READING_NOT_NULL;
			}
			
			else if(meterReading.getFinalKvahReading()<=0 || meterReading.getFinalKwhReading()<0)
			{
				message = MessageDetails.READING_NOT_NULL;
			}
			else if(meterReading.getMeterStatus() == null || meterReading.getMeterStatus().trim().equals("") )
			{
				message = MessageDetails.WRONG_METER_STATUS;
			} 
			
			if(message == null) {
				messageMap.put("statusCode", "SUCCESS");
	 		}
			else {
	 				messageMap.put("statusCode", "ERROR");
	 				messageMap.put("status", message);
	 		}
			return messageMap;
		}
	 /* End */
	 
	 
 /* Data validation for Solar Meter Reader Data */
	 
	 public static Map<String, String> validateSolarReadingData(MeterReaderMeterReading meterReading, String Source) {

			String message = null;
			
			Map<String, String> messageMap = new HashMap<String, String>();
			
			
			if(meterReading == null) {
				message = MessageDetails.OBJECT_NOT_NULL;
		  	}
			/*else if(meterReading.getImieNumber() == null || meterReading.getImieNumber().trim().length()<10 )
			{
				message = MessageDetails.UN_AUTHORIZED;
		 	}
		  
			if(meterReading.getImieNumber().trim().length()>10)
			{
				BigDecimal bd = new BigDecimal(meterReading.getImieNumber().trim());
				if (!isValidIMEI(bd.longValue())) {
					message = MessageDetails.UN_AUTHORIZED;
		 		}
			}
		
		 if(meterReading.getEmployeeId() == null || meterReading.getEmployeeId().trim().length()<5)
			{
				message = MessageDetails.UN_AUTHORIZED;
			}*/
		 else if(meterReading.getAccountNumber() == null || meterReading.getAccountNumber().trim().length()<10) {
				message =  MessageDetails.INVALID_ACCOUNT_NUMBER;
				
			}
			
		 	if(message == null) {
				messageMap.put("statusCode", "SUCCESS");
	 		}
			else {
	 				messageMap.put("statusCode", "ERROR");
	 				messageMap.put("status", message);
	 		}
			return messageMap;
		}
	 /* End */
}
