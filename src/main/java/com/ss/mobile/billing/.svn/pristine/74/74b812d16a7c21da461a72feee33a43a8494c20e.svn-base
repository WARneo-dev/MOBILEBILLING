package com.ss.mobile.billing.controller;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;

@CrossOrigin(origins = "*")
@RestController
public class MeterImageDisplayServiceController {

   @GetMapping("/api/v1/meterdata/LTUploadMeterImageFile")
    @CrossOrigin(origins = "*") 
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
		 	    
}
