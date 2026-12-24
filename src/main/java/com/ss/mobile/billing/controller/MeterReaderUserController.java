package com.ss.mobile.billing.controller;
 
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.Principal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ss.mobile.billing.model.MeterReaderUser;
import com.ss.mobile.billing.model.MeterReaderUserData;
import com.ss.mobile.billing.model.SubDivisionOffice;
import com.ss.mobile.billing.model.UsersList;
import com.ss.mobile.billing.repository.MeterReaderUserRepository;
import com.ss.mobile.billing.repository.SubDivisionOfficeRepository;
import com.ss.mobile.billing.resources.APIKeyProperties;
import com.ss.mobile.billing.security.JwtService;
import com.ss.mobile.billing.service.ConnectionDB;
import com.ss.mobile.billing.service.MeterReaderUserService;

import lombok.extern.slf4j.Slf4j;
 
@RestController
@RequestMapping("/api/v1/meterReader")
@Slf4j
public class MeterReaderUserController {

	@Autowired
	private MeterReaderUserService meterReaderUserService;

	@Autowired
	private MeterReaderUserRepository meterReaderUserRepository;

	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	@Autowired
	private APIKeyProperties apiKeyProperties;

	@Autowired
	private SubDivisionOfficeRepository subDivisionOfficeRepository;

	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private ConnectionDB connectionDB;
	
	@Autowired
	private ObjectMapper objectMapper;
    
	@Value("${login.maxAttempts}")
  	private int maxAttempts;
	
	@Value("${login.lockoutTimeInMin}")
    private int lockoutTime;
    
    
    @PostMapping("/loginRequestSatyaTest")
    public ResponseEntity<?> login(@RequestParam("username") String username, @RequestParam("uservalue") char[] uservalue,
    		@RequestParam("userimei") String userimei,
    		@RequestParam("releaseId") String releaseId,
    		HttpServletRequest request
    		){
    //	Map<String, String> map = getRequestHeadersInMap(request);
      	String key = apiKeyProperties.getApiKey();
      	
    	
    	System.out.println("Reader Login.........."+key+" ## PWD : "+uservalue);
     	System.out.println("## Name : "+username);
    	 if (username == null || uservalue == null || userimei == null || releaseId == null || username.trim().length()<=0 || uservalue.length<=0 || userimei.trim().length()<=0 || releaseId.trim().length()<=0 )
         {
             //Here is will be logout redirection also so consider it as OK. httpStatus -> No error.
            Map<String,String> statusMap = new HashMap<String, String>();
            statusMap.put("status", "ERROR");
            statusMap.put("statusmsg", "Required Parameters Not Submitted");
            
    		 return new ResponseEntity<>(statusMap,HttpStatus.OK);
         }
    	 if(!releaseId.equals(apiKeyProperties.getReleaseId()))
    	 {
    		 Map<String,String> statusMap = new HashMap<String, String>();
    		 statusMap.put("status", "ERROR");
             statusMap.put("statusmsg", "APP VERSION NOT MATCHED");
    		 return new ResponseEntity<>(statusMap,HttpStatus.OK);
    	 }
    	 MeterReaderUser user = meterReaderUserService.getDataByUsername(username.trim());
    
      	 if(user == null ||  user.getEmployeeId() == null)
    	 {
    		 Map<String,String> statusMap = new HashMap<String, String>();
    		 statusMap.put("status", "ERROR");
             statusMap.put("statusmsg", "Incorrect Username/Password");
    		 return new ResponseEntity<>(statusMap,HttpStatus.OK);
    	 }

      	 if(bCryptPasswordEncoder.matches(String.valueOf(uservalue), user.getPassword()))
    	{
    		 MeterReaderUserData userDetails = new MeterReaderUserData();
    		 userDetails.setUsername(user.getUsername());
    		 userDetails.setName(user.getFullname());
    	 	 userDetails.setKeyValue(apiKeyProperties.getApiKey());
    	     userDetails.setUserCode(user.getUserCode());    	     
    	     userDetails.setRoleid(""+user.getRoleid());
    	     userDetails.setReleaseId(apiKeyProperties.getReleaseId());
    	     userDetails.setSTATUS("SUCCESS");
    	     userDetails.setSTATUSMSG("SUCCESS");
    	     String commonMessageInBillPrint = apiKeyProperties.getCommonMessageInBillPrint();
    	     userDetails.setCommonMessageInBillPrint(commonMessageInBillPrint);
    	     System.out.println("# NAME : "+user.getFullname());
    	 	 
    	 	 
    		 System.out.println("# Details : "+userDetails.toString());
    		return new ResponseEntity<>(userDetails,HttpStatus.OK);
    	}
    	else {
    		System.out.println("Password Not Matched");
    		 Map<String,String> statusMap = new HashMap<String, String>();
    		 statusMap.put("status", "ERROR");
             statusMap.put("statusmsg", "ER: Incorrect Username/Password");
    		return new ResponseEntity<>(statusMap,HttpStatus.OK);
    	}
     }

    @PostMapping("/loginRequest")
    public ResponseEntity<?> testLogin(HttpServletRequest request,
    		@RequestBody Map<String,String> userReqData) throws Exception{
    	
    	String username = userReqData.get("username");
		char[] uservalue = userReqData.get("uservalue")!=null ? userReqData.get("uservalue").toCharArray() : null;
		String userimei = userReqData.get("userimei");
		String releaseId = userReqData.get("releaseId");
    	
    	
    //	Map<String, String> map = getRequestHeadersInMap(request);
		var statusMap = new HashMap<String, String>();
		
      	String key = apiKeyProperties.getApiKey();
      	String jwt = null;
      	int attempts = 0;
    	
    	System.out.println("Reader Login.........."+key+" ## PWD : "+uservalue);
     	System.out.println("## Name : "+username);
    	 if (username == null || uservalue == null || userimei == null || releaseId == null || username.trim().length()<=0 || uservalue.length<=0 || userimei.trim().length()<=0 || releaseId.trim().length()<=0 )
         {
             //Here is will be logout redirection also so consider it as OK. httpStatus -> No error.
            statusMap.put("status", "ERROR");
            statusMap.put("statusmsg", "Required Parameters Not Submitted");
            
    		 return new ResponseEntity<>(statusMap,HttpStatus.OK);
         }
			if (!releaseId.equals(apiKeyProperties.getReleaseId())) {
				statusMap.put("status", "ERROR");
				statusMap.put("statusmsg", "APP VERSION NOT MATCHED");
				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}

			String userAccountLocked = "Your account has been locked due to too many failed login attempts. Please try again in 1 minutes.";
			String  InvalidSmg = "Invalid Password. You are left with #Count# login attempt(s).";
			MeterReaderUser user = meterReaderUserService.getDataByUsername(username.trim());

			if (user == null || user.getEmployeeId() == null) {
				statusMap.put("status", "ERROR");
				statusMap.put("statusmsg", "Incorrect Username/Password");
				return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
			}
			
			if(!(userimei.equalsIgnoreCase(user.getImeiNumber()) || "N".equalsIgnoreCase(user.getFlag()))) {
				statusMap.put("status", "ERROR");
				statusMap.put("statusmsg", "DEVICE ID NOT MATCHED");
				return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
			}
			
			// Get the current time
	        LocalTime currentTime = LocalTime.now();
	        
	        int[] loginLogoutTime = getLoginLogoutTime(user.getLoginTime(),user.getLogoutTime());
	        
	        // Check if the current time is within the allowed login time range
	        if (currentTime.isBefore(LocalTime.of(loginLogoutTime[0], loginLogoutTime[1])) || currentTime.isAfter(LocalTime.of(loginLogoutTime[2], loginLogoutTime[3]))
	        		&& "Y".equalsIgnoreCase(user.getFlag()) ) {
	        	
	            statusMap.put("status", "ERROR");
				statusMap.put("statusmsg", "Login is only allowed between "+user.getLoginTime()+" and "+user.getLogoutTime()+".");
				return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
	        }

			
			var session = request.getServletContext();
			var count = (Integer) session.getAttribute(user.getUserid()+"loginAttempts");
			
			if(isAccountLock(request,user.getUserid())){
				statusMap.put("status", "ERROR");
				statusMap.put("statusmsg", userAccountLocked);
				return new ResponseEntity<>(statusMap, HttpStatus.LOCKED);
			}

			if (bCryptPasswordEncoder.matches(String.valueOf(uservalue), user.getPassword())) {
				
				if(count==null || count!=0) {
					session.setAttribute(user.getUserid()+"loginAttempts", 0);
				}
				
				try {
					jwt = jwtService.generateToken(user.getUsername());
					user.setToken(jwt);
				}catch(Exception e) {
					System.out.print("Error while Generating JWT token for user");
					e.printStackTrace();
				}
				
				meterReaderUserRepository.save(user);				

                MeterReaderUserData userDetails = new MeterReaderUserData();
				// userDetails.setUsername(user.getUsername());
				userDetails.setName(user.getFullname());
                userDetails.setMobileNumber(user.getMobileNumber());
				userDetails.setKeyValue(apiKeyProperties.getApiKey());
				userDetails.setUserCode(user.getUserCode());
				userDetails.setRoleid("" + user.getRoleid());
				userDetails.setReleaseId(apiKeyProperties.getReleaseId());
				userDetails.setLoginTime(user.getLoginTime());
				userDetails.setLogoutTime(user.getLogoutTime());
				userDetails.setAccessto(user.getAccessto());
				userDetails.setExportBillData(user.getExportBillData());
				userDetails.setDViolenceMsg(user.getDViolenceMsg());
				userDetails.setReleaseId(apiKeyProperties.getReleaseId());
				userDetails.setSTATUS("SUCCESS");
				userDetails.setSTATUSMSG("SUCCESS");
				String commonMessageInBillPrint = apiKeyProperties.getCommonMessageInBillPrint();
				userDetails.setCommonMessageInBillPrint(commonMessageInBillPrint);
				System.out.println("# NAME : " + user.getFullname());

                List<SubDivisionOffice> subDivisionOfficeTempList = subDivisionOfficeRepository.findSubdivisionsByReader(user.getUserid());

                List<Object> subDivisionOfficeList = new ArrayList<Object>();

                subDivisionOfficeTempList.forEach(subDivisionOffice -> {
                    Map<String, String> subdivisionMapTemp = new HashMap<>();
                    subdivisionMapTemp.put("subdivisionId", "" + subDivisionOffice.getId());
                    subdivisionMapTemp.put("subdivName", subDivisionOffice.getSubdivName());
                    subDivisionOfficeList.add(subdivisionMapTemp);
                });

				var map = new HashMap<String, Object>();
				map.put("userDetails", userDetails);
				map.put("subdivisions", subDivisionOfficeList);
				System.out.println("# Details : " + userDetails.toString());
				
				map.put("token", jwt);
				map.put("uploadFlag", user.getUploadFlag());
				map.put("maxBilledUnit", user.getMaxBilledUnit());
				map.put("billBasisValidation", user.getBillBasisValidation());
				return new ResponseEntity<>(map, HttpStatus.OK);

			} else {
				System.out.println("Password Not Matched");

				if (count != null) {
					attempts = count;
				}
				attempts++;
				System.out.println(user.getUserid() + "loginAttempts == " + attempts);
				session.setAttribute(user.getUserid() + "loginAttempts", attempts);

				if (attempts >= maxAttempts) {
					session.setAttribute(user.getUserid()+"loginAttempts", 0);
					session.setAttribute(user.getUserid() + "lockoutTime",System.currentTimeMillis() + (lockoutTime * 60000));
					
					statusMap.put("status", "ERROR");
					statusMap.put("statusmsg", userAccountLocked);
					return new ResponseEntity<>(statusMap, HttpStatus.LOCKED);
				} else {
					int remainingCount =  maxAttempts- attempts;
					statusMap.put("status", "ERROR");
					statusMap.put("statusmsg", InvalidSmg.replace("#Count#", String.valueOf(remainingCount)));
					return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
				}
			}
		}

    @PostMapping("/logout")
    public ResponseEntity<?> logout(Principal principal,HttpServletRequest request,	HttpServletResponse response)
    {
    	

    	/*Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    	if (auth != null){
    	new SecurityContextLogoutHandler().logout(request, response, auth);
    	}
    	return "redirect:/login";
    	*/
    	
    	System.out.println("## LOGOUT SERVICE......");
   
    	principal = null;
    	
    	Cookie[] cookies = request.getCookies();
    	try {
    	HttpSession session = request.getSession(false);
	    	if (request.isRequestedSessionIdValid() && session != null) 
	    	{
	    		session.invalidate();
	    	  }
    	}
    	catch(Exception e) {
    		System.out.println("## Session Error: "+e);
    	}
		
		System.out.println("## COOKIES : "+cookies);
		if(cookies != null)
		{
			for (Cookie cookie : cookies) 
			{
				cookie.setMaxAge(0);
				cookie.setValue(null);
				cookie.setPath("/");
				response.addCookie(cookie);
			}
		}
		
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    	if (auth != null)
    	{
    	  new SecurityContextLogoutHandler().logout(request, response, auth);
    	}
    //	return "redirect:/login";
    	
		return new ResponseEntity<>(HttpStatus.OK);
		
    }
    
    public String getConsumerData() {
		String responseData = "";
		BufferedReader reader = null;

    try
    {
    	System.out.println("# Calling Consumer Details");
    	URL url = new URL("https://www.upcl.org/wss/consumerinfo.htm?accNo=40116874972&userkey=UPCL_RK_$13605&userID=4007");
    
        String readLine = null;
        HttpURLConnection conection = (HttpURLConnection) url.openConnection();
        conection.setRequestMethod("GET");
        conection.setDoOutput(true);
		           
        int responseCode = conection.getResponseCode();
        
        System.out.println("Response Code : "+responseCode);
       
        if (responseCode == HttpURLConnection.HTTP_OK) 
        {
        	 Map<String,String> dataToSend = new HashMap<String,String>();
   	        // String encodedStr = getEncodedData(dataToSend);
   	     
        	/*   OutputStreamWriter writer = new OutputStreamWriter(conection.getOutputStream());
     	      writer.write(encodedStr);
     	      writer.flush();
     	    */  
        	   StringBuilder sb = new StringBuilder();
               reader = new BufferedReader(new InputStreamReader(conection.getInputStream()));
              
               while((responseData = reader.readLine()) != null) 
               { 
                   sb.append(responseData + "\n");     
               }
               responseData = sb.toString();
               System.out.println("#### Response : "+responseData);

        } else {
            System.out.println("GET NOT WORKED");
        }
    }
    
    catch(Exception e) {
         	System.out.println("## Error While calling..: "+e);
    }
    
    return responseData;
  }
    
    @PostMapping("/activeList")
 	public ResponseEntity<?> getActiveMeterReadersData(@RequestParam ("agencyId") String agencyId,@RequestParam ("officeId") String officeId)
	{ 
	 	Map<String, String> statusMap = new HashMap<String, String>();
	 	
		List<MeterReaderUser> meterReaderUserList = null;
		try {
			meterReaderUserList = meterReaderUserRepository.getReaderDataByActiveStatus(agencyId,officeId);
			if (meterReaderUserList != null && !meterReaderUserList.isEmpty()) {

				String json = objectMapper.writeValueAsString(meterReaderUserList);
				
				return new ResponseEntity<>(json, HttpStatus.OK);
			} else {
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: Reader Data Not Available");

				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
		} catch (Exception e) {
			System.out.println("## Error : " + e);
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Subdivision Details");
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		
	}
    
    @GetMapping("/activeList/bySubDiv")
 	public ResponseEntity<?> getActiveMeterReadersDataBySubDivision(
 			@RequestParam ("subdivisionId") String subdivisionId
 			)
	{ 
	 	Map<String, String> statusMap = new HashMap<String, String>();
	 	List<Object> dataList = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		try {

			String query =   "select     "
					+ "   A.METER_READER_ID     "
					+ " from ONL_OFL_BILL_DETAILS_T A, Office_master B      "
					+ "where A.OFFICE_ID=B.ID     "
					+ "and B.ID='100-"+subdivisionId+"' group by  A.METER_READER_ID order by A.METER_READER_ID ";

			System.out.println(" Billing Billed count query : " + query);
			pstmt = connectionDB.getConnectionPMBDB().prepareStatement(query);
			rset = pstmt.executeQuery();
			System.out.println("Data Fetch successfully");
		   dataList=	new ArrayList<Object>();
			
			if(rset != null)
   			{
   				while(rset.next())
   				{
   					Map<String, String> tempMap = new HashMap<String, String>();
   					tempMap.put("meterReaderId",rset.getString("METER_READER_ID"));
   					dataList.add(tempMap);
   				}
   				System.out.println(dataList);
   				//connectionDB.close();
   				System.out.println("Connection1 Closed successfully");
   				//return new  ResponseEntity<>(tempMap,HttpStatus.OK);
   			
   			}
	   		return new  ResponseEntity<>(dataList,HttpStatus.OK);
		} catch (Exception ex) {
			ex.printStackTrace();
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Meter reader Details");

			dataList = null;
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}

	}
    
	@GetMapping("/billMonths/readerWise")
	public ResponseEntity<?> getBillMonthsByMeterReader(
			@RequestParam("meterReaderId") String meterReaderId
			)
	{
		 
	 	Map<String, String> statusMap = new HashMap<String, String>();
	 	List<Object> dataList = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		try {

			String query =   " select distinct billmonth,BILLYEAR,lpad(billmonth,2,0) || '/'|| BILLYEAR as month_Year         "
					+ "from ONL_OFL_BILL_DETAILS_T where METER_READER_ID='"+meterReaderId+"'        "
					+ "order by 2 desc,1 desc        "
					+ " ";
			System.out.println(" Billing Billed count query : " + query);
			pstmt = connectionDB.getConnectionPMBDB().prepareStatement(query);
			rset = pstmt.executeQuery();
			System.out.println("Data Fetch successfully");
		   dataList=	new ArrayList<Object>();
			if(rset != null)
   			{
   				while(rset.next())
   				{
   					Map<String, String> tempMap = new HashMap<String, String>();
   					tempMap.put("billMonthYear",rset.getString("month_Year"));
   					dataList.add(tempMap);
   				}
   				System.out.println(dataList);
   				//connectionDB.close();
   				System.out.println("Connection1 Closed successfully");
   				//return new  ResponseEntity<>(tempMap,HttpStatus.OK);
   			
   			}
	   		return new  ResponseEntity<>(dataList,HttpStatus.OK);
		} catch (Exception ex) {
			ex.printStackTrace();
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching MonthYear Details");

			dataList = null;
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
	}
    
	
	@GetMapping("/billBasis/readerWise")
	public ResponseEntity<?> getBillMonthsByMeterReader(
			@RequestParam("meterReaderId") String meterReaderId,
			@RequestParam("monthYear") String monthYear
			)
	{
		 
	 	Map<String, String> statusMap = new HashMap<String, String>();
	 	List<Object> dataList = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		String[] dt=monthYear.split("/");
		if(dt[0].length()<2) {
			dt[0]="0"+dt[0];
			
		}
		try {

			String query =  "select  distinct BILL_BASIS from ONL_OFL_BILL_DETAILS_T    "
					+ "where METER_READER_ID='"+meterReaderId+"'    "
					+ "and BILLMONTH="+dt[0]+" and BILLYEAR="+dt[1]+" ";
			System.out.println(" Billing Billed count query : " + query);
			pstmt = connectionDB.getConnectionPMBDB().prepareStatement(query);
			rset = pstmt.executeQuery();
			System.out.println("Data Fetch successfully");
		   dataList=	new ArrayList<Object>();
			if(rset != null)
   			{
   				while(rset.next())
   				{
   					Map<String, String> tempMap = new HashMap<String, String>();
   					tempMap.put("billBasis",rset.getString("BILL_BASIS"));
   					dataList.add(tempMap);
   				}
   				System.out.println(dataList);
   				//connectionDB.close();
   				System.out.println("Connection1 Closed successfully");
   				//return new  ResponseEntity<>(tempMap,HttpStatus.OK);
   			
   			}
	   		return new  ResponseEntity<>(dataList,HttpStatus.OK);
		} catch (Exception ex) {
			ex.printStackTrace();
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Meter reader Details");

			dataList = null;
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
	}


    /* To Update the Passwords getting List all the users list */
    
    @GetMapping("/activeAllList")
 	public ResponseEntity<?> getAllMeterReadersData(@RequestParam String divOfficeId,@RequestParam String desig){ 
    	
    	List<String> subdivisions = new ArrayList<>();
	 	Map<String, String> statusMap = new HashMap<String, String>();
	 	
		List<Object> meterReaderUserList = null;
		
		try{

			subdivisions = getsubDivOfficeIds(divOfficeId,desig);
			
			meterReaderUserList = meterReaderUserRepository.getAllActiveReadersData(subdivisions);
			
			if(meterReaderUserList != null && !meterReaderUserList.isEmpty())
			 {
				List<UsersList> usersList = new ArrayList<UsersList>();
				
				for(int i=0;i<meterReaderUserList.size();i++)
			    {
			    	UsersList tempUsersList = new UsersList();
			        Object[] dataObject = (Object[]) meterReaderUserList.get(i);
			        tempUsersList.setUserid(""+dataObject[0]);
			        tempUsersList.setUsername(""+dataObject[1]);
			        tempUsersList.setFullname(""+dataObject[2]);
			        tempUsersList.setMobileNumber(""+dataObject[3]);
			        tempUsersList.setRole(""+dataObject[4]);
			        tempUsersList.setConsiderFlag(""+dataObject[5]);
			        if(dataObject[6]!=null) {
			        	tempUsersList.setSubdivision(""+dataObject[6]);
			        }
			        else {
			        	tempUsersList.setSubdivision("-");	
			        }
			        tempUsersList.setBookCount(""+dataObject[7]);
			        tempUsersList.setUserCode(""+dataObject[8]);
			        tempUsersList.setImeiNumber(dataObject[9]!=null?dataObject[9].toString():"");
			        usersList.add(tempUsersList);
			     }
				  
				  return new ResponseEntity<>(usersList, HttpStatus.OK);
			 }
			 else {
					statusMap.put("status", "ERROR");
					statusMap.put("statusMessage", "ER01: Reader Data Not Available");
				
				 return new ResponseEntity<>(statusMap, HttpStatus.OK);
			 }
		}
		catch(Exception e) {
			System.out.println("## Error : "+e);
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Subdivision Details");		 
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		
	}
    
	@GetMapping("/userList/{offSet}/{pageSize}")
	public ResponseEntity<?> getAllMeterReadersList(@PathVariable int offSet, @PathVariable int pageSize,String divOfficeId) {

		log.info("Get All Meter Readers List");
		
		try {
			Page<MeterReaderUser> meterReaderUsers = meterReaderUserService.findMeterReadersWithPagination(offSet,pageSize,divOfficeId);

			if (!meterReaderUsers.isEmpty()) {
				return ResponseEntity.ok(meterReaderUsers);
			} else {
				return new ResponseEntity<>(meterReaderUsers, HttpStatus.NOT_FOUND);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);
		}
	}
	
	@GetMapping("/userList/{namePrefix}")
	public ResponseEntity<?> getAllMeterReadersList(@PathVariable String namePrefix) {

		log.info("Get All Meter Readers List with prefix");
		
		try {

			List<MeterReaderUser> meterReaderUsers = meterReaderUserService.findAllByUsernameStartingWith(namePrefix);

			if (!meterReaderUsers.isEmpty()) {
				return ResponseEntity.ok(meterReaderUsers);
			} else {
				return new ResponseEntity<>(meterReaderUsers, HttpStatus.NOT_FOUND);
			}

		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);
		}
	}
	
	@PostMapping("/userList")
	public ResponseEntity<?> saveMeterReadersConfigDetails(@RequestBody MeterReaderUser meterReaderUser) {

		log.info("save Meter Readers Configuration details");
		
		Map<String, String> statusMap = new HashMap<String, String>();
		
		try {
			MeterReaderUser meterReaderUserdetails = meterReaderUserRepository.getById(meterReaderUser.getUserid());
			meterReaderUserdetails.setLoginTime(meterReaderUser.getLoginTime());
			meterReaderUserdetails.setLogoutTime(meterReaderUser.getLogoutTime());
			meterReaderUserdetails.setAccessto(meterReaderUser.getAccessto());
			meterReaderUserdetails.setUploadFlag(meterReaderUser.getUploadFlag());
			meterReaderUserdetails.setMaxBilledUnit(meterReaderUser.getMaxBilledUnit());
			meterReaderUserdetails.setBillBasisValidation(meterReaderUser.getBillBasisValidation());
			
			meterReaderUserRepository.save(meterReaderUserdetails);
			statusMap.put("status", "SUCCESS");
			statusMap.put("statusMessage", "Configuration Details Updated Successfully");
			return new ResponseEntity<>(statusMap, HttpStatus.OK);

		} catch (Exception e) {
			e.printStackTrace();
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", e.getMessage());
			return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
		}
	}
    
	@PostMapping("/resetDetails")
	public ResponseEntity<?> resetPassword(
			@RequestParam("pwdkey") String password, @RequestParam("userid") Long userid,
			@RequestParam("username") String username, @RequestParam("userCode") String usercode,
			@RequestParam("mobileNumber") String mobileNumber,
			@RequestParam("mobileNumberUpdate") String mobileNumberUpdate,
			@RequestParam("imeiNumber") String imeiNumber,
			@RequestParam("bacupdateFlag") String bacupdateFlag) {

		Map<String, String> statusMap = new HashMap<String, String>();

		MeterReaderUser meterReaderUser = new MeterReaderUser();

		try {
			meterReaderUser = meterReaderUserRepository.findById(userid)
					.orElseThrow(() -> new Exception("User not found"));

			if (bacupdateFlag != null && bacupdateFlag.equals("pwd")) {

				if (meterReaderUser.getUsername().equals(username) && meterReaderUser.getUserCode().equals(usercode)) {

					meterReaderUser.setPassword(bCryptPasswordEncoder.encode(password));
					meterReaderUserRepository.save(meterReaderUser);
					statusMap.put("status", "SUCCESS");
					statusMap.put("statusMessage", "Password Changed Successfully");
					
				} else {
					statusMap.put("status", "ERROR");
					statusMap.put("statusMessage", "Details Mismatched");
					return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
				}

			} else if (bacupdateFlag != null && bacupdateFlag.equals("mob")) {

				meterReaderUser.setMobileNumber(mobileNumberUpdate);
				meterReaderUserRepository.save(meterReaderUser);
				statusMap.put("status", "SUCCESS");
				statusMap.put("statusMessage", "Mobile NO. Updated Successfully");

			} else if (bacupdateFlag != null && bacupdateFlag.equals("imei")) {
				
				if (meterReaderUser.getUsername().equals(username) && meterReaderUser.getUserCode().equals(usercode)) {

					meterReaderUser.setImeiNumber(imeiNumber);
					meterReaderUserRepository.save(meterReaderUser);
					statusMap.put("status", "SUCCESS");
					statusMap.put("statusMessage", "IMEI NO. Updated Successfully");
				}else {
					statusMap.put("status", "ERROR");
					statusMap.put("statusMessage", "Details Mismatched");
					return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
				}

			} else if (bacupdateFlag != null && bacupdateFlag.equals("all")) {

				if (meterReaderUser.getUsername().equals(username) && meterReaderUser.getUserCode().equals(usercode)) {

					meterReaderUser.setPassword(bCryptPasswordEncoder.encode(password));
					meterReaderUser.setMobileNumber(mobileNumberUpdate);
					meterReaderUser.setImeiNumber(imeiNumber);
					meterReaderUserRepository.save(meterReaderUser);
					statusMap.put("status", "SUCCESS");
					statusMap.put("statusMessage", "Details Updated Successfully");

				} else {
					statusMap.put("status", "ERROR");
					statusMap.put("statusMessage", "Details Mismatched");
					return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
				}
			}
			return new ResponseEntity<>(statusMap, HttpStatus.OK);

		} catch (Exception e) {
			e.printStackTrace();
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", e.getMessage());
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
	}
	
    @PostMapping("/disableDetails")
 	public ResponseEntity<?> disableUserData(
 			@RequestParam("userid") Long userid
 			)
	{ 
	 	Map<String, String> statusMap = new HashMap<String, String>();
	 	
	 	try{
	 		 if(userid != null)
			 {
			 Optional<MeterReaderUser> meterReaderUser = meterReaderUserRepository.findById(userid);
				 meterReaderUser.get().setActiveStatus(0);
				 meterReaderUserRepository.save(meterReaderUser.get());
				 statusMap.put("status", "SUCCESS");
				 statusMap.put("statusMessage", "User Disabled Successfully");
				 return  new ResponseEntity<>(statusMap, HttpStatus.OK);
			 }
			 else {
				 statusMap.put("status", "ERROR");
				 statusMap.put("statusMessage", "Details Mismatched");
				 return  new ResponseEntity<>(statusMap, HttpStatus.OK);
			 }
		  }
		catch(Exception e) {
			System.out.println("## Error : "+e);
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error In Request");		 
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		
	}
    
    @PostMapping("/enableDetails")
  	public ResponseEntity<?> enableUserData(
  			@RequestParam("userid") Long userid
  			)
 	 { 
 	 	Map<String, String> statusMap = new HashMap<String, String>();
 	 	
 	 	try{
 	 		 if(userid != null)
 			 {
 			 Optional<MeterReaderUser> meterReaderUser =  meterReaderUserRepository.findById(userid);
 				 meterReaderUser.get().setActiveStatus(1);
 				 meterReaderUserRepository.save(meterReaderUser.get());
 				 statusMap.put("status", "SUCCESS");
 				 statusMap.put("statusMessage", "User Enabled Successfully");
 				 return  new ResponseEntity<>(statusMap, HttpStatus.OK);
 			 }
 			 else {
 				 statusMap.put("status", "ERROR");
 				 statusMap.put("statusMessage", "Details Mismatched");
 				 return  new ResponseEntity<>(statusMap, HttpStatus.OK);
 			 }
 		  }
 		catch(Exception e) {
 			System.out.println("## Error : "+e);
 			statusMap.put("status", "ERROR");
 			statusMap.put("statusMessage", "ER01: Error In Request");		 
 			return new ResponseEntity<>(statusMap, HttpStatus.OK);
 		}
 		
 	}
    
    
	@PostMapping("/logoutRequest")
	public ResponseEntity<?> logoutReq(HttpServletRequest request) {
		
	 	var statusMap = new HashMap<String, String>();

		String token = null;
		String username = null;
		
		
		System.out.println("## LOGOUT SERVICE. .....");
		try {
			String authorizationHeader = request.getHeader("Authorization");
			
			if(authorizationHeader!=null && authorizationHeader.startsWith("Bearer ")) {
				token = authorizationHeader.substring(7);
				username = jwtService.getUsernameFromToken(token);
			}
	    	var user = meterReaderUserService.getDataByUsername(username.trim());
	    	user.setToken(null);
	    	meterReaderUserRepository.save(user);
	    	statusMap.put("status", "success");
			statusMap.put("statusMessage", "Logout successfully");
			 return  new ResponseEntity<>(statusMap, HttpStatus.OK);
		}catch(Exception e) {
			String json = "{\"status\": \"ERROR\", \"statusMsg\": Invalid Token or Token Expired \"}";
			return new ResponseEntity<>(json,HttpStatus.FORBIDDEN);
		}
	}
	
	public boolean isAccountLock(HttpServletRequest request,Long id) {
        var session = request.getServletContext();
        if (session != null) {
            var lockoutTime = (Long) session.getAttribute(id+"lockoutTime");
            if (lockoutTime != null && lockoutTime > System.currentTimeMillis()) {
                // Account is locked
                return true;
            }
        }
        return false;
    }
	
	@GetMapping("/refreshToken")
	public ResponseEntity<?> getFreshToken(HttpServletRequest request) {
		
	 	var statusMap = new HashMap<String, String>();

		String token = null;
		String userName = null;
		
		log.info("## REFRESH TOKEN SERVICE........");
		try {
			
			String authorizationHeader = request.getHeader("Authorization");

			if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
				
				token = authorizationHeader.substring(7);
				userName = jwtService.getUsernameFromToken(token);
				token = jwtService.generateToken(userName);
				MeterReaderUser user = meterReaderUserService.getDataByUsername(userName.trim());
				user.setToken(token);
				meterReaderUserRepository.save(user);
				statusMap.put("status", "success");
				statusMap.put("statusMessage", "Refresh token generate successfully");
				statusMap.put("token", token);
				return  new ResponseEntity<>(statusMap, HttpStatus.OK);
			}else {
				String json = "{\"status\": \"ERROR\", \"statusMsg\": Authorization token not present\"}";
				return new ResponseEntity<>(json,HttpStatus.FORBIDDEN);
			}
			 
		}catch(Exception e) {
			e.printStackTrace();
			String json = "{\"status\": \"ERROR\", \"statusMsg\": Error while Generating Refresh token for user \"}";
			return new ResponseEntity<>(json,HttpStatus.FORBIDDEN);
		}
	}
	
	private int[] getLoginLogoutTime(String loginTime, String logoutTime) {

		int[] loginLogoutTimeArr = { 0, 0, 0, 0 };

		try {

			String[] splitLoginTime = loginTime.split(":");
			String[] splitLogoutTime = logoutTime.split(":");

			loginLogoutTimeArr[0] = Integer.parseInt(splitLoginTime[0]);
			loginLogoutTimeArr[1] = Integer.parseInt(splitLoginTime[1]);
			loginLogoutTimeArr[2] = Integer.parseInt(splitLogoutTime[0]);
			loginLogoutTimeArr[3] = Integer.parseInt(splitLogoutTime[1]);

		} catch (Exception e) {}

		return loginLogoutTimeArr;
	}
	
	public List<String> getsubDivOfficeIds(String divOfficeId, String desig) {
		
		List<String> subdivisions  = new ArrayList<>();
		
		if("EE-DIST".equals(desig)) {
			
			divOfficeId = divOfficeId.replace("100-","");
			List<SubDivisionOffice> findDataByDivisionId = subDivisionOfficeRepository.findDataByDivisionId(divOfficeId);
			
			subdivisions = findDataByDivisionId.stream()
			.map(subDivisionOffice-> "100-"+subDivisionOffice.getId().toString())
			.collect(Collectors.toList());
			
		}else {
			subdivisions.add(divOfficeId);
		}
		
		return subdivisions;
	}
	
 }
