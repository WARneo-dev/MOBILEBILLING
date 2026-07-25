package com.ss.mobile.billing.controller;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ss.mobile.billing.service.AESEncryptorService;
import com.ss.mobile.billing.service.GenerateQRCodeService;


/**
 * <h1> Infinite Computer Solutions </h1>
 * @author Vivek S Rawat
 * @since July 19, 2023
 */

@RestController
@RequestMapping("/api/v1/QRCode")
public class QRCodeGeneratorController {
	
	@Autowired
	private GenerateQRCodeService qrCodeService;
	
	@Autowired
	private AESEncryptorService aesEncryptorService;
	
	@Autowired
	private ObjectMapper objectMapper;
	
	@PostMapping(value = "/generate", produces = MediaType.IMAGE_PNG_VALUE)
	public ResponseEntity<?> generateCode(
			@RequestBody HashMap<String, Object> requestBody){
		
		try {
			
			String jsonData = objectMapper.writeValueAsString(requestBody);
			String encrypt = aesEncryptorService.encrypt(jsonData);
			
			qrCodeService.setValue(encrypt);
			byte[] generateCode = qrCodeService.generateQRCode();

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.IMAGE_PNG);
	        headers.setContentLength(generateCode.length);

	        return new ResponseEntity<>(generateCode, headers, HttpStatus.OK);
			
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);
		}
		
	}

}

