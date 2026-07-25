package com.ss.mobile.billing.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.MeterReaderUser;
import com.ss.mobile.billing.model.Registration;
import com.ss.mobile.billing.model.Role;
import com.ss.mobile.billing.model.User;
import com.ss.mobile.billing.repository.RegistrationRepository;
import com.ss.mobile.billing.resources.GenerateEmployeeID;
import com.ss.mobile.billing.service.MeterReaderUserService;
import com.ss.mobile.billing.service.UUIDMostLeastBitsService;
import com.ss.mobile.billing.service.UserService;

@RestController
@RequestMapping("/api/v1/register")
public class RegistrationController {


	@Autowired
	private UserService userService;

	@Autowired
	private MeterReaderUserService meterReaderUserService;

	@Autowired
	private RegistrationRepository registrationRepository;

	GenerateEmployeeID generateEmployeeID;

	@Autowired
	private UUIDMostLeastBitsService uuidMostLeastBitsService;

	@PostMapping("/registration")
	public ResponseEntity<?> register(@RequestBody Registration registrationUser){
		Optional<User> existingUser = null;
		generateEmployeeID = new GenerateEmployeeID();
		MeterReaderUser meterReaderUser = null;
		
			try {
		        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

				LocalDate parse = LocalDate.parse(registrationUser.getDateOfBirth1(), formatter);
				registrationUser.setDateOfBirth(parse);

			} catch (Exception e1) {}
	
		try{
			existingUser = userService.findByUsername(registrationUser.getUsername());
		}
		catch(Exception e) {
			System.out.println("# Existing User Check Error : "+e);
			existingUser = null;
		}
		if(existingUser != null && existingUser.isPresent()){
			System.out.println("User Already Exists");
			return new ResponseEntity<>(HttpStatus.CONFLICT);
		}

		registrationUser.setEmail((registrationUser.getEmail() != null)?registrationUser.getEmail():"test@mail.com");
		if(registrationUser.getSource().equals("MRUIS"))
		{
			registrationUser.setRegistrationStatus(1);
//			registrationUser.setRoleid(5);
			String userCode = generateEmployeeID.getEmployeeId(registrationUser.getUsername()+registrationUser.getLastname()+registrationUser.getBankAccountNumber());
		  	
			  meterReaderUser = new MeterReaderUser();
			  meterReaderUser.setUsername(registrationUser.getUsername());	
			  meterReaderUser.setActiveStatus(1); 
			  meterReaderUser.setEmployeeId(registrationUser.getEmployeeCode());
			  meterReaderUser.setEmail((registrationUser.getEmail() != null)?registrationUser.getEmail():"test@mail.com");
			  meterReaderUser.setFullname(registrationUser.getFirstname()+" "+registrationUser.getLastname());
			  meterReaderUser.setUserCode(userCode);
			  meterReaderUser.setMobileNumber(registrationUser.getMobileNumber());
			  meterReaderUser.setPassword(registrationUser.getPassword());
			  meterReaderUser.setRole(Role.ROLE_MR);
			  meterReaderUser.setRoleid(5);
			  meterReaderUser.setRowStatus(1);
			  meterReaderUser.setImeiNumber(registrationUser.getImeiNumber());
			  
			  long most64SigBits = uuidMostLeastBitsService.get64MostSignificantBitsForVersion1();
			  long least64SigBits = uuidMostLeastBitsService.get64LeastSignificantBitsForVersion1();
			  UUID uuid =  new UUID(most64SigBits, least64SigBits);
			 
			  meterReaderUser.setUserid(Long.valueOf(uuid.timestamp()));
		}
		else {
			registrationUser.setRegistrationStatus(0);
		}
	
		System.out.println("# Register User : "+registrationUser.toString());
		//return new ResponseEntity<>(registrationRepository.save(registration), HttpStatus.CREATED);

	//	Registration registration = null;
		try{
			 long most64SigBits = uuidMostLeastBitsService.get64MostSignificantBitsForVersion1();
			  long least64SigBits = uuidMostLeastBitsService.get64LeastSignificantBitsForVersion1();
			  UUID uuid =  new UUID(most64SigBits, least64SigBits);
			registrationUser.setRegistrationid(uuid.timestamp());
			registrationUser.setRowStatus(1);
			registrationUser.setInsertDate(LocalDateTime.now());
			registrationUser = registrationRepository.save(registrationUser);
			System.out.println("## REG Saved :: "+registrationUser.toString());
		}
		catch(Exception e) {
			Map<String, String> statusMap = new HashMap<String, String>();
			statusMap.put("status","FAILED");
			statusMap.put("statusmsg", e.getMessage());
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
		
		if (registrationUser != null && meterReaderUser != null) {
			System.out.println("GOING TOSAVE USER......");
			meterReaderUser.setRegistrationid(registrationUser.getRegistrationid());
			meterReaderUser.setFlag("Y");
			meterReaderUser.setLoginTime("00:00");
			meterReaderUser.setLogoutTime("23:59");
			meterReaderUser.setAccessto("BT");
			meterReaderUser.setUploadFlag("Y");
			meterReaderUser.setMaxBilledUnit("3000.00");
			meterReaderUser.setExportBillData("N");
			return new ResponseEntity<>(meterReaderUserService.saveUser(meterReaderUser), HttpStatus.CREATED);
		}
	
		Map<String, String> statusMap = new HashMap<String, String>();
		statusMap.put("status","FAILED");
		statusMap.put("statusmsg", "Reg: Something Went Wrong. Please contact Adminstrator");
		return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
	
	}
	 
/*	@PostMapping("/api/v1/employee/changeEmployeParameter")
	public ResponseEntity<?> employeeForgotPassword(@RequestParam ("username") String username,
			@RequestParam ("employeeId") String employeeId,
			@RequestParam ("ChangeValue") String ChangeValue,
			@RequestParam ("userimei") String userimei )
	{
	 
		System.out.println("## Forgot Password...:"+username+","+employeeId+","+ChangeValue+","+userimei);
	
		Map<String, String> statusMap = new HashMap<String, String>();
		
		if(username == null || username.trim().length()<=3)
		 {
			 statusMap.put("STATUS", "ERROR");
			 statusMap.put("STATUSMSG", "UserName Not Valid");
			 
		 }
		 else if(employeeId== null || employeeId.trim().length()<=5)
		 {
			 statusMap.put("STATUS", "ERROR");
			 statusMap.put("STATUSMSG", "Employee is Not Valid");
			 
		 }
		 else if(ChangeValue == null || ChangeValue.trim().length()<8 || ChangeValue.trim().length()>12) {
			 statusMap.put("STATUS", "ERROR");
			 statusMap.put("STATUSMSG", "Password is Not Valid");
	 	 }
	
		 else if(userimei== null || userimei.trim().length()<8) {
			 statusMap.put("STATUS", "ERROR");
			 statusMap.put("STATUSMSG", "Request is Not Valid");
	 	 }
	
		 else  {
	         List<User> userData = null;
	         try{
	        	 userData = userService.getDataByUsernameAndEmployeeId(username, employeeId);
	        	 if(userData == null || userData.isEmpty() ||  userData.size()<=0 ||userData.size()>1 )
	        	 {
	        		 statusMap.put("STATUS", "ERROR");
					 statusMap.put("STATUSMSG", "User Data Not Found");
	        	 }
	        	 else 
	        	 {
	        		 User tempUser = userData.get(0);
	        		 tempUser.setPassword(ChangeValue);
	        		 User saveUser = null;
	        		 try{
	        			 saveUser = userService.saveUser(tempUser);
	        			 statusMap.put("STATUS", "SUCCESS");
						 statusMap.put("STATUSMSG", "Password Changed Successfully.");
							return new ResponseEntity<>(statusMap, HttpStatus.OK);
	        		 }
	        		 catch(Exception e) {
	    	        	 System.out.println("## Error at Password Change : 102 ("+username+") : "+e.getMessage());
	        			 statusMap.put("STATUS", "ERROR");
						 statusMap.put("STATUSMSG", "Coud not Change Password. Please try after sometime or Contact Application team.");
							return new ResponseEntity<>(statusMap, HttpStatus.OK);
	        		 }
	        		 
	        	 }
	         }
	         catch(Exception e) {
	        	 System.out.println("## Error at Password Change : 101 ("+username+") : "+e.getMessage());
	        	 statusMap.put("STATUS", "ERROR");
				 statusMap.put("STATUSMSG", "Error While fetching User Data");
					return new ResponseEntity<>(statusMap, HttpStatus.OK);
	         }
 	 	 }
	
		return new ResponseEntity<>(statusMap, HttpStatus.OK);
	}*/

}
