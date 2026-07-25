package com.ss.mobile.billing.resources;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PANCardValidation {

	 	
	public static boolean isValidPanCardNo(String panCardNo)
	    {
	 
	        // Regex to check valid PAN Card number.
	        String regex = "[A-Z]{5}[0-9]{4}[A-Z]{1}";
	 
	        // Compile the ReGex
	        Pattern p = Pattern.compile(regex);
	        
	        // If the PAN Card number
	        // is empty return false
	        if (panCardNo == null) {
	            return false;
	        }
	 
	        // Pattern class contains matcher() method
	        // to find matching between given
	        // PAN Card number using regular expression.
	        Matcher m = p.matcher(panCardNo);
	 
	        // Return if the PAN Card number
	        // matched the ReGex
	        return m.matches();
	    }
}
