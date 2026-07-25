package com.ss.mobile.billing.controller;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.ss.mobile.billing.model.DmsUploadModel;
import com.ss.mobile.billing.service.DmsUploadService;


/**
 * <h1> Infinite Computer Solutions </h1>
 * @author Vivek S Rawat
 * @since April 26, 2023
 */

@RestController
@RequestMapping("/api/v1/attachment")
public class DmsUploadController {
	
	@Autowired
	private DmsUploadService dmsUploadService;
	
	@PostMapping("/upload")
	public ResponseEntity<?> uploadFile(
			@RequestParam("referenceNumber") String referenceNumber,
			@RequestParam("latitude") String latitude,
			@RequestParam("longitude") String longitude,
			@RequestParam("module") String module,
			@RequestParam("file") MultipartFile file) {

		Map<String, String> responseData = new HashMap<String, String>();
		String downloadUrl;

		try {
			if((file==null || file.isEmpty())) {
				throw new Exception("File should not be empty");
			}else if(referenceNumber==null || referenceNumber.isBlank()) {
				throw new Exception("referenceNumber should not be empty");
			}
			
			String path = dmsUploadService.createFolder(module);
			
			DmsUploadModel dmsUpload = dmsUploadService.uploadDocumnet(module,path,file,latitude,longitude,referenceNumber);
			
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
	
	@GetMapping("/download/{referenceNumber}")
	public ResponseEntity<?> downloadFile(@PathVariable String referenceNumber){
		
		Map<String, String> responseData = new HashMap<String, String>();
		DmsUploadModel dmsUpload = null;

		try {
			dmsUpload = dmsUploadService.downloadDocumnet(referenceNumber);
			return ResponseEntity.ok().contentType(MediaType.parseMediaType(dmsUpload.getFileType()))
					.header(HttpHeaders.CONTENT_DISPOSITION,
							"attachment; filename=\"" + dmsUpload.getFileName()
					+"\"").body((new ByteArrayResource(dmsUpload.getDocInByte())));
			
		} catch (Exception e) {
			responseData.put("status", "ERROR");
			responseData.put("statusmsg",e.getMessage());
		}
		return new ResponseEntity<>(responseData, HttpStatus.OK);

	}
}
