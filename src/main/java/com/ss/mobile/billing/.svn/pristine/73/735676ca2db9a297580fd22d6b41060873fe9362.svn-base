package com.ss.mobile.billing.resources;

import java.util.HashMap;
import java.util.Map;

public class MessageDetails {

	public static String UN_AUTHORIZED = "UnAuthorized to access this service.";
	public static String DATA_NOT_FOUND = "DATA NOT FOUND WITH GIVEN CRITERIA";
	public static String USER_NOT_FOUND = "USER DETAILS NOT FOUND";
	public static String UNAUTHORISED_USER = "Incorrect Username/Password";
	public static String READING_EXISTS = "Reading Data Already Exists for this Month for the given Account Number";
	
	public static String OBJECT_NOT_NULL = "DATA COULD NOT BE NULL";
	public static String INVALID_ACCOUNT_NUMBER = "Given Account Number Not Valid";
	
	/* Meter Exceptions */
	public static String MD_NOT_NULL = "MD Value Should not be Zero/left blank";
	public static String READING_NOT_NULL = "Reading Shouldn't be null";
	public static String READING_NEGATIVE = "Reading Shouldn't be negative";
	public static String WRONG_METER_STATUS = "Data Not Valid (M01)";
	
	
	/* End Meter Exceptions */
	public Map<String, String> getMessage(String code, String message)
	{
		Map<String, String> messageMap = new HashMap<String, String>();
		
		if(code != null && message !=null && !code.trim().equals("") && !message.trim().equals(""))
		{
		  messageMap.put(code, message);
		}
		return messageMap;
	}
	
}
