package com.ss.mobile.billing.controller;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.compress.utils.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.ss.mobile.billing.model.DmsUploadModel;
import com.ss.mobile.billing.service.DmsUploadService;

import net.iharder.Base64;

@RestController
@RequestMapping("/api/v1/meterdata")
public class FileUploadServiceController {
	
	@Autowired
	private DmsUploadService dmsUploadService;
	
	@GetMapping("/api/v1/meterData/meterImages")
	public  String getMeterImage(
			@RequestParam(value="name", required=true) String name,
		  	@RequestParam(value="extension", required=true) String extension
			)
	       {
		Map<String, String> statusMap = new HashMap<String, String>();
		String base64DataString;
		try
		{
			name = name+"."+extension; 
  			/*FTP DATA*/
		 	InputStream is=null;
		   	String server = "10.1.2.44";
			 String username = "root";
			 String password = "upcl123";
			 String directory = "/opt/ftp/MeterImages";
		     Session session=null;
			 JSch jsch = new JSch();
		   	session=jsch.getSession(username, server, 22);
		   	session.setConfig("StrictHostKeyChecking", "no");
		   	session.setPassword(password);
		   	session.connect();
			Channel channel=session.openChannel("sftp");
			channel.connect();
//			System.out.println("# Channel Connected.....");
			ChannelSftp sftpChannel = (ChannelSftp) channel;
			sftpChannel.cd("..");
			sftpChannel.cd(directory);
			
//			System.out.println("# Going To Copy File to FTP.....");
				  	try{
				  		is = sftpChannel.get(name);
				  	}
				  	catch(Exception e){
				  		 statusMap.put("status", "ERROR");
						 statusMap.put("statusMessage", "ERROR AT REPOSITORY : "+e.getMessage());
						 return "ERROR WHILE GETTING IMAGE::::  "+e.getMessage() ;
				   	}
				  	if(is == null)
				  	{
				  		statusMap.put("status", "ERROR");
						statusMap.put("statusMessage","REQUESTED IMAGE NOT AVAILABLE");
						  		
				  	}
				  //	ByteArrayOutputStream buffer = new ByteArrayOutputStream();
				  	byte[] bytes = IOUtils.toByteArray(is);
				  	 
				  	byte[] encodeBase64 = Base64.encodeBytesToBytes(bytes);
				  	base64DataString = new String(encodeBase64 , "UTF-8");
//				  	System.out.println("# Read FIle from FTP.....");
				  	statusMap.put("imgString",base64DataString);
				  	
				  	sftpChannel.exit();
				
			/*END FTP*/
			
		}catch(Exception e){
			System.out.println("# ERROR AT DOWNLOAD IMG :: "+e);
			statusMap.put("status","ERROR");
			statusMap.put("statusMessage","ERROR WHILE GETTING IMAGE : "+e.getMessage());
			 return "ERROR WHILE GETTING IMAGE::: ";
	
		}
		return base64DataString;		
		
	}
	
   @PostMapping("/LTUploadMeterImageFile_Old")
   public ResponseEntity<?> bgUpload(@RequestParam("file") MultipartFile file, @RequestParam("accno") String accno)
   {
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
   
   @PostMapping("/LTUploadMeterImageFile")
	public ResponseEntity<?> uploadFileinDMS(
			@RequestParam("accno") String referenceNumber,
			@RequestParam("file") MultipartFile file) {

		Map<String, String> responseData = new HashMap<String, String>();
		String downloadUrl;

		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		
		String month = String.format("%02d", cal.get(Calendar.MONTH) + 1);
		String inputFile =month +"_"+cal.get(Calendar.YEAR);

		String module = "MeterImage";

		try {
			if((file==null || file.isEmpty())) {
				throw new Exception("File should not be empty");
			}else if(referenceNumber==null || referenceNumber.isBlank()) {
				throw new Exception("referenceNumber should not be empty");
			}

			String path = dmsUploadService.createFolder(module);
			
			DmsUploadModel dmsUpload = dmsUploadService.uploadDocumnet(module,path,file,null,null,referenceNumber+"@"+inputFile);
			
			downloadUrl = ServletUriComponentsBuilder.fromCurrentContextPath()
					.path("/api/v1/attachment/download/")
					.path(dmsUpload.getReferenceNumber())
					.toUriString();
			
			responseData.put("status", "success");
			responseData.put("downloadUrl", downloadUrl);
			responseData.put("statusmsg", "document upload successfully");
			
			return new ResponseEntity<>(responseData,HttpStatus.OK);

		} catch (Exception e) {
			responseData.put("status", "ERROR");
			responseData.put("downloadUrl", "");
			responseData.put("statusmsg",e.getMessage());
			return new ResponseEntity<>(responseData, HttpStatus.OK);
		}
	}
		 	    
}
