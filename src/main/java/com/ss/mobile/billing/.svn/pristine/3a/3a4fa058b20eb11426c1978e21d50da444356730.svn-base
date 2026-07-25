package com.ss.mobile.billing.resources;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.UnsupportedEncodingException;
import java.util.UUID;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class UserDataFormation {
    DataOutputStream dos = null;
	BufferedReader br = null;
	String[] heads = {"account_number",	"fullname",	"username",	"password",	"mobile_number"};
	String name = "Satyanarayana.N"+"21072020";
	int reg_id = 15;
	String csv_heads = "account_number"+","+"fullname"+","+"username"+","+"password"+","+"mobile_number"+","+"user_code"+","+"employee_id"+","+"role"+","+"roleid"+","+"login_status"+","+"active_status"+","+"registrationid";
	public UserDataFormation(){
		
		  System.out.println(csv_heads);
					
		try {
			  dos = new DataOutputStream(new FileOutputStream("D:\\employee_csv.csv"));
			  dos.writeBytes(csv_heads);
			   br = new BufferedReader(new FileReader("d:\\employee_data.txt"));
			   String line = br.readLine();
			 
			   while(line != null)
			   {
				   String[] columns = line.split("#");
				   String account_number = columns[0];
				   String fullname = columns[1];
				   String username = columns[2];
				   String password = columns[3];
				   String mobile_number = columns[4];
				  // String user_code = columns[3];
				   String user_code = getEmployeeId(password);
				  // String employee_id = columns[3];
				   String employee_id = password;
				   String role = "ROLE_UPCL";
				   String roleid = "3";
				   String login_status="1";
				   String active_status="1";
				   String inserted_by = "101";
				   String registrationid = ""+ (reg_id++);
				   String row_status="1";
				   
				   
				   /* Password Encryption */
				   BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
				   password = passwordEncoder.encode(password);
				   
				   /* Employee COde generation */
				   byte[] bytes;
					UUID uuid = null;
					String id = null;
					try {
						bytes = user_code.getBytes("UTF-8");
						uuid = UUID.nameUUIDFromBytes(bytes);
						 id = uuid.toString();
						id = id.replace("-", "");
						  
					} catch (UnsupportedEncodingException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					String employee_code =  id.toString().replace("_", "").substring(id.toString().length()-12).toUpperCase();
				   /*End Employee Code Generation*/
				   
				 //  System.out.println(password+"..........."+employee_code);
				
					String record = account_number+","+fullname+","+ username +","+   password+","+ mobile_number+","+  user_code+","+  employee_id+","+ role +","+roleid+","+  login_status+","+  active_status+","+ registrationid+","+
							  row_status;
				  //System.out.println(record);
				  dos.writeBytes("\n"+record);
				   line = br.readLine();
				   
			   }
			   
			   try {
				   dos.close();
				   br.close();
			   }
			   catch(Exception e) {
				   
			   }
			   System.out.println("Completed......");
		}
		catch(Exception e) {
			System.out.println("Error 101 :: "+e);
		}
	}
	
	/* Start Generate Employee Code */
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
	/* End Employee Code */
	public static void main(String args[])
	{
		new UserDataFormation();
	}
	
}
