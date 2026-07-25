package com.ss.mobile.billing.controller;

import java.util.HashMap;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ss.mobile.billing.model.GstDetailsModel;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@RequiredArgsConstructor
@RestController
@RequestMapping("/apiSetu/v1")
@Slf4j
public class APISetuController {
	
	private final RestTemplate restTemplate;
	
	private final ObjectMapper objectMapper;
	
	@GetMapping("/taxPayerDetails/{gstno}")
	public ResponseEntity<?> getTaxPayerDetails(@PathVariable String gstno){
		
		log.info("In the mehtod for fetch the details of a tax payer using GST identiication number");
		
		HashMap<String,Object> statusMap = new HashMap<>();
		
		try {

	        String url = "https://apisetu.gov.in/gstn/v1/taxpayers/"+gstno;
	       
	        HttpHeaders headers = new HttpHeaders();
	        headers.add("X-APISETU-APIKEY", "FeiFXJBbqTbjSU98cAXl6SKELcXOVq8D");
	        headers.add("X-APISETU-CLIENTID", "org.upcl");
	        headers.add("accept", "application/json");
	        
	        GstDetailsModel gstDetailsModel= new GstDetailsModel();

	        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET,
					new HttpEntity<>(headers), String.class);
	        
	        gstDetailsModel = objectMapper.readValue(response.getBody(), GstDetailsModel.class);	        
	        
	        gstDetailsModel.setStatusInfo("Success");
	        gstDetailsModel.setStatusMsg("Success");
	        
	        String responseData = objectMapper.writeValueAsString(gstDetailsModel);
	        
	        return ResponseEntity.ok(responseData);
	        
		}catch (HttpClientErrorException.BadRequest e) {
		    log.info("Bad Request Response: " + e.getResponseBodyAsString());
		    statusMap.put("statusInfo", "Failed");
			statusMap.put("statusMsg", "GST identiication number is not vaild.");
		    
			return new ResponseEntity<>(statusMap,HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			e.printStackTrace();
			statusMap.put("statusInfo", "Failed");
			statusMap.put("statusMsg", "Publisher service returned an invalid response.");
			return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
		}
	}

}