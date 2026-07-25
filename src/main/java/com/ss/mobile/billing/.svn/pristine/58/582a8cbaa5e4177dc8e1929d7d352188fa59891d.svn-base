package com.ss.mobile.billing.controller;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.ss.mobile.billing.model.MeterReaderUser;
import com.ss.mobile.billing.repository.MeterReaderUserRepository;
import com.ss.mobile.billing.resources.APIKeyProperties;

@CrossOrigin(origins = "*")
@RestController
public class MeterReaderFileUploadServiceController {


	@Autowired
	private APIKeyProperties apiKeyProperties;

	@Autowired
	private MeterReaderUserRepository meterReaderUserRepository;
	
	
   @PostMapping("/api/v1/meterReader/LTUploadMeterImageFile")
    @CrossOrigin(origins = "*") 
   public ResponseEntity<?> bgUpload(@RequestParam("file") MultipartFile file, 
		   @RequestParam("accno") String accno,
			@RequestParam("appReleaseId") String appReleaseId,
			@RequestParam("appServiceKey") String appServiceKey, 
			@RequestParam("appUserName") String appUserName,
			@RequestParam("meterReaderCode") String meterReaderCode,
			HttpServletRequest request
		   )
   {
	   
		Map<String, String> statusMap = new HashMap<String, String>();
		
		
		/* Validation  */
        String apikay = apiKeyProperties.getApiKey();
 		String releaseId = apiKeyProperties.getReleaseId();
		List<MeterReaderUser> meterReaderUserList =  null;
		MeterReaderUser meterReaderUser;
		
		if(appUserName == null || "".equals(appUserName.trim()) || appUserName.trim().length()<2)
		{
			Map<String, String> map = getRequestHeadersInMap(request);
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER03: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		if(meterReaderCode == null || "".equals(meterReaderCode.trim()) || meterReaderCode.trim().length()<5)
		{
			Map<String, String> map = getRequestHeadersInMap(request);
			statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "ER02: Please avoid anauthorized access");
			return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		}
		else {
			String userCode = meterReaderCode;
			try{
					meterReaderUserList = meterReaderUserRepository.getDataByUsernameAndUserCode(appUserName, userCode);
					meterReaderUser =meterReaderUserList.get(0);
			    }
				catch(Exception e){
					System.out.println("ERROR While Fetching Meter Reader Details AT READER CODE : "+meterReaderCode+" ## Error Is :  "+e);
		 			meterReaderUser = null;
		 			statusMap.put("status", "FAILED");
					statusMap.put("statusmsg", "Error While Fetching Meter Reader User Details");
			     	return new ResponseEntity<>(statusMap, HttpStatus.OK);
			
				}
		    if(meterReaderUser == null || meterReaderUser.getActiveStatus()==null || meterReaderUser.getActiveStatus() != 1 )
		    {
		    	Map<String, String> map = getRequestHeadersInMap(request);
				statusMap.put("status", "FAILED");
				statusMap.put("statusmsg", "ER06: Please avoid anauthorized access");
				
		    	return new ResponseEntity<>(statusMap, HttpStatus.UNAUTHORIZED);
		    }
	}
		/* Validation */
	   System.out.println("In FTP Service.......");
	   Map<String, String> messageMap = new HashMap<String, String>();
    	/* FTP */
   	InputStream is=null;
   //	InputStream	bais = null;
   	String inputFile=null;
   	 String server = "10.1.2.44";
		 String username = "root";
		 String password = "upcl123";
		 String directory = "/opt/ftp/MeterImages";
		 Calendar cal = Calendar.getInstance();
		 cal.setTime(new Date());
		 String month = ""+(cal.get(Calendar.MONTH)+1);
		 if(month.length()<2)
		 {
			 month = "0"+month;
		 }
		try { 
			    inputFile = file.getOriginalFilename();
			    inputFile = accno+"_"+month+cal.get(Calendar.YEAR)+".PNG";
			    byte[] byt =  file.getBytes();
			 	is= new ByteArrayInputStream(byt);
			 	// bais = new ByteArrayInputStream(byt);
	    	System.out.println("@ Creating session for FTP");
   	Session session=null;
   	JSch jsch = new JSch();
   	session=jsch.getSession(username, server, 22);
   	session.setConfig("StrictHostKeyChecking", "no");
   	session.setPassword(password);
   	session.connect();
	  
   	Channel channel=session.openChannel("sftp");
   	channel.connect();
	   System.out.println("# Channel Connected.....");
   	ChannelSftp sftpChannel = (ChannelSftp) channel;
   	sftpChannel.cd("..");
	  	sftpChannel.cd(directory);
	  	 System.out.println("# Going To Copy File to FTP.....");
	  	sftpChannel.put(is, directory+"/"+inputFile);
	  	System.out.println("# Copied FIle to FTP.....");
	  	messageMap.put("STATUS","SUCCESS");
	  	messageMap.put("MESSAGE","File Uploaded");
	  	
	  	sftpChannel.exit();
	  	session.disconnect();	  	
		}
		catch(Exception e) {
			
			messageMap.put("STATUS","Error");
		  	messageMap.put("MESSAGE",e.getMessage());
		  	
			System.out.println("# FTP Exception : "+e);
		}
   	/* End FTP*/
    	System.out.println("# Going to Save..."); 
   	return new ResponseEntity<>(messageMap, HttpStatus.OK);
   	//return null;
   } 

   /* Get Client IP Details */
   private Map<String, String> getRequestHeadersInMap(HttpServletRequest request) {

       Map<String, String> result = new HashMap<>();

       Enumeration headerNames = request.getHeaderNames();
       while (headerNames.hasMoreElements()) {
           String key = (String) headerNames.nextElement();
           String value = request.getHeader(key);
           result.put(key, value);
       }
       System.out.println("Meter Reader Request IP Details :: "+result);	
       return result;
   }
   /* End */
	 	    
}
