package com.ss.mobile.billing.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.ss.mobile.billing.model.Registration;
import com.ss.mobile.billing.model.User;
import com.ss.mobile.billing.repository.BillDetailsDataRepository;
import com.ss.mobile.billing.resources.APIKeyProperties;
import com.ss.mobile.billing.service.RegistrationService;
import com.ss.mobile.billing.service.UserService;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class CommonController {
	
 	@Autowired
	private BillDetailsDataRepository billDetailsDataRepository;
 	
	@Autowired
	private UserService userService;
	
	@Autowired
	private RegistrationService registrationService;
	
	@Autowired
	private APIKeyProperties apiKeyProperties;
	
	@Autowired
	private RestTemplate restTemplate;
	
	@GetMapping("/api/v1/getLatestTheeMonthsFromBillDetails")
 	public ResponseEntity<?> getLatestTheeMonthsFromBillDetails(@RequestParam("userId") long userId)
 	{
 		String month = ""+LocalDate.now().getMonthValue();
 		String year = ""+LocalDate.now().getYear();
 		if(Integer.parseInt(month)<10)
 		{
 			month = "0"+month;
 		}
 		String dt = year+month;
 		List<Object> billMonthsList = billDetailsDataRepository.getLastThreeBillMonthsOfMobileBilling(dt);
 		Map<String, List> map = new HashMap<String,List>();
 		map.put("yearmonth", billMonthsList);
 		return new ResponseEntity<>(map, HttpStatus.OK);
 	}
 	
	@GetMapping("/api/v1/billBasis/readerAndMonthYear")
	public ResponseEntity<?> getBillBasisByReaderAndMonthYear(
			@RequestParam("monthYear") String monthYear,
			@RequestParam("userId") long userId)
	{
		Map<String, Object> statusMap = new HashMap<String, Object>();
		List<Object> listData = null;
		
		try 
		{
			listData = billDetailsDataRepository.getBillBasisByReaderAndMonthYear(monthYear, userId);
			Map<Object, Object> testMap;
			List<Object> mapDataList =  new ArrayList<>();
			for(int i =0; i<listData.size();i++)
			{
				Object object[] = (Object[]) listData.get(i);
				testMap = new HashMap<Object, Object>();
				testMap.put("billBasis", object[0].toString());
				testMap.put("serviceCount", object[1].toString());
	 			mapDataList.add(testMap);
	 		}
			return new ResponseEntity<>(mapDataList, HttpStatus.OK);
		}
		catch(Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Details : "+e.getMessage());
	 		return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}	 
	}
	
	@PostMapping("/api/v1/employee/changeEmployeParameter")
	public ResponseEntity<?> employeeForgotPassword(
			@RequestBody Map<String,String> userChangeData){	

		String username = userChangeData.get("username");
		String userCode = userChangeData.get("employeeId");
		String ChangeValue = userChangeData.get("ChangeValue");
		String userimei = "TestIMEI";
		
		System.out.println("## Forgot Password...:" + username + "," + userCode + "," + ChangeValue + "," + userimei);

		Map<String, String> statusMap = new HashMap<String, String>();

		if (username == null || username.trim().length() <= 3) {
			statusMap.put("STATUS", "ERROR");
			statusMap.put("STATUSMSG", "UserName Not Valid");

		} else if (userCode == null || userCode.trim().length() <= 5) {
			statusMap.put("STATUS", "ERROR");
			statusMap.put("STATUSMSG", "Employee is Not Valid");

		} else if (ChangeValue == null || ChangeValue.trim().length() < 8 || ChangeValue.trim().length() > 12) {
			statusMap.put("STATUS", "ERROR");
			statusMap.put("STATUSMSG", "Password is Not Valid");
		}

		else if (userimei == null || userimei.trim().length() < 8) {
			statusMap.put("STATUS", "ERROR");
			statusMap.put("STATUSMSG", "Request is Not Valid");
		}
		
		//Start Additional validation added by Vivek Singh Rawat
		
		else if (!ChangeValue.matches(".*[a-zA-Z]+.*")) {
			statusMap.put("STATUS", "ERROR");
			statusMap.put("STATUSMSG", "Password must have at least 1 letter");
		}

		else if (!ChangeValue.matches(".*[!@#$%^&*()_+=\\[\\]{}|\\\\:;\"'<>,.?/]+.*")) {
			statusMap.put("STATUS", "ERROR");
			statusMap.put("STATUSMSG", "Password must have one special character");
		}

		else if (!ChangeValue.matches(".*\\d+.*")) {
			statusMap.put("STATUS", "ERROR");
			statusMap.put("STATUSMSG", "Password must have at least 1 digit");
		}

		//End Additional validation added by Vivek Singh Rawat

		else {
			List<User> userData = null;
			try {
				userData = userService.getDataByUsernameAndUserCode(username, userCode);
				if (userData == null || userData.isEmpty() || userData.size() <= 0 || userData.size() > 1) {
					statusMap.put("STATUS", "ERROR");
					statusMap.put("STATUSMSG", "User Data Not Found");
				} else {
					User tempUser = userData.get(0);
					tempUser.setPassword(ChangeValue);

					try {
						userService.saveUser(tempUser);
						statusMap.put("STATUS", "SUCCESS");
						statusMap.put("STATUSMSG", "Password Changed Successfully.");
						return new ResponseEntity<>(statusMap, HttpStatus.OK);
					} catch (Exception e) {
						System.out.println("## Error at Password Change : 102 (" + username + ") : " + e.getMessage());
						statusMap.put("STATUS", "ERROR");
						statusMap.put("STATUSMSG",
								"Coud not Change Password. Please try after sometime or Contact Application team.");
						return new ResponseEntity<>(statusMap, HttpStatus.OK);
					}

				}
			} catch (Exception e) {
				System.out.println("## Error at Password Change : 101 (" + username + ") : " + e.getMessage());
				statusMap.put("STATUS", "ERROR");
				statusMap.put("STATUSMSG", "Error While fetching User Data");
				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
		}

		return new ResponseEntity<>(statusMap, HttpStatus.OK);
	}

	@PostMapping("/api/v1/meterreader/totaldata")
	public ResponseEntity<?> getMeterReaderData() {
		List<Registration> meterReaderData = registrationService.findAllReaders();
		return new ResponseEntity<>(meterReaderData, HttpStatus.OK);
	}

	@GetMapping("/api/v1/pendingUnbilledList")
	public ResponseEntity<?> getPendingUnbilledList(@RequestParam("officeId") String officeId,
			@RequestParam(value = "bookNo",required = false) String bookNo) {

		Map<String, String> statusMap = new HashMap<>();
        if(bookNo==null || bookNo.trim().isEmpty()) {
        	bookNo = " ";
        }

		try {

			log.info("##### Calling Get Pending Unbilled list service");

			String url = apiKeyProperties.getBillingUrl()+"/PendingUnbilledList.htm?officeId="+officeId+"&bookNo="+bookNo;
			
			log.info("Url :" + url);

			ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
			log.info("Response code ######## " + response.getStatusCode());
			return response;

		} catch (Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusmsg", "Get Pending Unbilled list service failed.");
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}

	}

}
