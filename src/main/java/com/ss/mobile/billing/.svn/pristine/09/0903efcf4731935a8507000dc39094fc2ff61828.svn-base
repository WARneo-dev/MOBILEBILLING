package com.ss.mobile.billing.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.ss.mobile.billing.resources.APIKeyProperties;

import lombok.extern.slf4j.Slf4j;

/**
 * @author Vivek S Rawat
 * This rest controller related getting Online Offline Bill Details.
 * @since on April-2022.
 */

@RestController
@RequestMapping("/api/v1/OnlineOfflineBillDetails")
@Slf4j
public class OnlineOfflineBillDetails {
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private APIKeyProperties apiKeyProperties;
	
	@GetMapping("/count")
	public ResponseEntity<?> getOnlineOfflineBillCount(
			@RequestParam("mtrReaderId") String mtrReaderId,
			@RequestParam("countType") String countType) {
		
		Map<String,String> statusMap = new HashMap<>();

		try {
			
			log.info("##### Calling Get Online Offline Bill Details service");

			String url = apiKeyProperties.getBillingUrl() + "/OnlineOfflineBillDetails.htm?mtrReaderId="+mtrReaderId+"&countType="+countType;

			log.info("Url :" + url);

			ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
			log.info("Response code ######## " + response.getStatusCode());
			return response;

		} catch (Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusmsg", "Get Online Offline Bill Details service failed.");
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}

	}
}
