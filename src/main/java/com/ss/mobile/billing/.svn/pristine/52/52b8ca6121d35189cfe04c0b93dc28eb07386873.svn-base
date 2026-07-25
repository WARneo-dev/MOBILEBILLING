package com.ss.mobile.billing.resources;

import java.io.UnsupportedEncodingException;
import java.util.UUID;

public class GenerateEmployeeID {
// 4BF885E7A615
// 9957E75060A6
	
	public GenerateEmployeeID(){
		String name = "Satyanarayana.N"+"21072020";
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
			id = id+sourceString;
			
			bytes = id.getBytes("UTF-8");
			uuid = UUID.nameUUIDFromBytes(bytes);
			 
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return uuid.toString().replace("_", "").substring(uuid.toString().length()-12).toUpperCase();
		
	}
/*	public static void main(String[] args) {
		// TODO Auto-generated method stub

		new GenerateEmployeeID();
	}*/

}
// ce565897-7a64-31ab-af2d-38c917da4c15
// 3126633d-2b63-3524-b4c3-c7240cfc434d