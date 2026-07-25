package com.ss.mobile.billing.service;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class TDSImagesToDMSServerServiceImpl implements TDSImagesToDMSServerService {

	@Autowired
	private DmsUploadService dmsUploadService;
	
	
	public String saveImageListToDMS(List<Map<String, Object>>  queryForList,int month,int year) throws Exception {
		
		ChannelSftp sftpChannel = getChannelSftp(year,month);
		
		for (Map<String, Object> map : queryForList) {
			
			InputStream is = sftpChannel.get(map.get("IMAGE_PATH").toString());


			if (is != null) {
				try {
					saveToDMS(is, map.get("ACCOUNT_NO").toString(), month, year, map.get("IMAGE_PATH").toString());

				}catch(Exception e) {}
			}

		}
		sftpChannel.exit();
		
		return null;
	}
	
	public ChannelSftp getChannelSftp(int year, int month) throws Exception {
		
		ChannelSftp sftpChannel = null;
		
		try {

			String stringMonth = getFormatedMonth(month);

			/* FTP DATA */
			String server = "10.1.3.51";
			String username = "vivekr";
			String password = "vR@upcL#123";
			String directory = "/TDS-METER-IMAGES/" + year + "/" + stringMonth + " " + year;
			JSch jsch = new JSch();
			Session session = jsch.getSession(username, server, 22);
			session.setConfig("StrictHostKeyChecking", "no");
			session.setConfig("PreferredAuthentications", "publickey,keyboard-interactive,password");
			session.setPassword(password);
			session.connect();
			ChannelSftp channel = (ChannelSftp) session.openChannel("sftp");
			channel.connect();
//			System.out.println("# Channel Connected.....");
			sftpChannel = (ChannelSftp) channel;
			sftpChannel.cd("..");
			sftpChannel.cd(directory);

			/* END FTP */
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return sftpChannel;
		
		}

	private String saveToDMS(InputStream file, String accountNumber, int month, int year, String docName)
			throws Exception {

		String formatedMonth = String.format("%02d", month);
		String inputFile = formatedMonth + "_" + year;

		String module = "TDSDocumnet";

		String path = dmsUploadService.createFolder(module);

		dmsUploadService.uploadDocumnet(module, path, file, accountNumber + "@" + inputFile, docName);

		return "uploaded";
	}

	private String getFormatedMonth(int month) {

		String monthString = "";
		// Switch statement
		switch (month) {
		// case statements within the switch block
		case 1:
			monthString = "January";
			break;
		case 2:
			monthString = "February";
			break;
		case 3:
			monthString = "March";
			break;
		case 4:
			monthString = "April";
			break;
		case 5:
			monthString = "May";
			break;
		case 6:
			monthString = "June";
			break;
		case 7:
			monthString = "July";
			break;
		case 8:
			monthString = "August";
			break;
		case 9:
			monthString = "September";
			break;
		case 10:
			monthString = "October";
			break;
		case 11:
			monthString = "November";
			break;
		case 12:
			monthString = "December";
			break;
		default:
			log.warn("Invalid Month!");
		}
		return monthString;
	}

}
