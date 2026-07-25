package com.ss.mobile.billing.resources;

import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

public class GeneratePRNO {
// 4BF885E7A615
// 9957E75060A6
	
	public GeneratePRNO(){
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		String name = "$@#$&ABCDRFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789*"+cal.getTimeInMillis();
		String id = getEmployeeId(name);
		System.out.println(id);
		
		
	}
	public String getEmployeeId(String sourceString) {
 		byte[] bytes;
		UUID uuid = null;
		try {
			bytes = sourceString.getBytes("UTF-8");
			uuid = UUID.nameUUIDFromBytes(bytes);
			String id = uuid.toString();
			id = id.replace("-", "");
			/*id = id+sourceString;
			
			bytes = id.getBytes("UTF-8");
			uuid = UUID.nameUUIDFromBytes(bytes);
			 */
			
			
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("## TEST STR :: "+uuid.toString());
		return uuid.toString().replace("-", "").substring(uuid.toString().length()-23).toUpperCase();
		
	}
/* 	public static void main(String[] args) {
		// TODO Auto-generated method stub

		new GeneratePRNO();
	} */

}
 