package com.ss.mobile.billing.resources;

import org.springframework.beans.factory.annotation.Value;

public class GeneralKeys {
	@Value("${API_KEY}")
	public static String APP_KEY ;
 
	public static Integer CONSUMER_ACCOUNT_NUMBER_MIN_LENGTH = 10;
	public static Integer CONSUMER_ACCOUNT_NUMBER_MAX_LENGTH = 13;	
	
    public static String METER_READER_ROLE_ID = "5";
    

}
