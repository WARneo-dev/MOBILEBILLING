package com.ss.mobile.billing.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.ss.mobile.billing.resources.APIKeyProperties;

import lombok.extern.slf4j.Slf4j;


@RestController
@Slf4j
@RequestMapping("/api/v1/consumerNetworkInfo")
public class CommonDetailsController {

	@Autowired
	private APIKeyProperties apiKeyProperties;
	
	@Autowired
	private RestTemplate restTemplate;
		
	
	@GetMapping("/consDetails")
	public ResponseEntity<?>  consDetails(@RequestParam String consumerNo){
		
		log.info("In Consumer Network Info ConsDetails service");
		
		Map<String,String> statusMap = new HashMap<>();
		
		try {
			
			log.info("# Calling consumer Network Details.");

			String url = apiKeyProperties.getCscUrl() + "/ConsAssetMapAPI.htm?consumerNo={consumerNo}";

			log.info("Url :" + url);

			ResponseEntity<String> response = restTemplate.getForEntity(url, String.class,consumerNo);
			log.info("Response code ######## " + response.getStatusCode());
			return response;
			
		} catch (Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusmsg", "Calling consumer Network Details.");
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
		
	}
	
	@GetMapping("/dataByConsFeederInfo")
	public ResponseEntity<?> getconsAccetMapping(@RequestParam("requestFlag") String requestFlag,
			@RequestParam(value = "projectAreaFlag", required = false) String projectAreaFlag,
			@RequestParam(value = "prTownId", required = false) String prTownId,
			@RequestParam(value = "divisionId", required = false) String divisionId,
			@RequestParam(value = "substationId", required = false) String substationId,
			@RequestParam(value = "feederId", required = false) String feederId,
			@RequestParam(value = "dtrId", required = false) String dtrId,
			@RequestParam(value = "officeId", required = false) String officeId,
			@RequestParam(value = "bookNumberId", required = false) String bookNumberId,
			@RequestParam(value = "networkSubTypeId", required = false) String networkSubTypeId,
			@RequestParam(value = "contractedLoad", required = false) String contractedLoad,
			@RequestParam(value = "enhancedNetwork", required = false) String enhancedNetwork,
			@RequestParam(value = "hvdsRequired", required = false) String hvdsRequired,
			@RequestParam(value = "poleNum", required = false) String poleNum,
			@RequestParam(value = "dtrCode", required = false) String dtrCode,
			@RequestParam(value = "scno", required = false) String scno,
			@RequestParam(value = "regId", required = false) String regId,
			@RequestParam(value = "typeCode", required = false) String typeCode) {

		Map<String,String> statusMap = new HashMap<>();

		try {
			StringBuilder requestInputParameters = new StringBuilder();
			
			if (requestFlag != null && requestFlag.length() > 5) {
				requestInputParameters.append("requestFlag=" + requestFlag);
			} else {
				statusMap.put("status", "ERROR");
				statusMap.put("statusmsg", "requestFlag parameter need to provide.");
				return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
			}
			requestInputParameters.append("&empDesigId=815");
			requestInputParameters.append("&empId=101");
			
			if (officeId != null && officeId.length() > 0) {
				requestInputParameters.append("&officeId=" + officeId);
			}
			if (projectAreaFlag != null && projectAreaFlag.length() > 0) {
				requestInputParameters.append("&projectAreaFlag=" + projectAreaFlag);
			}
			if (prTownId != null && prTownId.length() > 1) {
				requestInputParameters.append("&prTownId=" + prTownId);
			}
			if (divisionId != null && divisionId.length() > 5) {
				requestInputParameters.append("&divisionId=" + divisionId);
			}
			if (substationId != null && substationId.length() > 5) {
				requestInputParameters.append("&substationId=" + substationId);
			}
			if (feederId != null && feederId.length() > 5) {
				requestInputParameters.append("&feederId=" + feederId);
			}
			if (dtrId != null && dtrId.length() > 5) {
				requestInputParameters.append("&dtrId=" + dtrId);
			}
			if (bookNumberId != null && bookNumberId.length() > 0) {
				requestInputParameters.append("&bookNumberId=" + bookNumberId);
			}
			if (networkSubTypeId != null && networkSubTypeId.length() > 0) {
				requestInputParameters.append("&networkSubTypeId=" + networkSubTypeId);
			}
			if (contractedLoad != null && contractedLoad.length() > 0) {
				requestInputParameters.append("&contractedLoad=" + contractedLoad);
			}
			if (enhancedNetwork != null && enhancedNetwork.length() > 0) {
				requestInputParameters.append("&enhancedNetwork=" + enhancedNetwork);
			}
			if (hvdsRequired != null && hvdsRequired.length() > 0) {
				requestInputParameters.append("&hvdsRequired=" + hvdsRequired);
			}
			if (poleNum != null && poleNum.length() > 0) {
				requestInputParameters.append("&poleNum=" + poleNum);
			}
			if (dtrCode != null && dtrCode.length() > 0) {
				requestInputParameters.append("&dtrCode=" + dtrCode);
			}
			if (scno != null && scno.length() > 0) {
				requestInputParameters.append("&scno=" + scno);
			}
			if (regId != null && regId.length() > 0) {
				requestInputParameters.append("&regId=" + regId);
			}
			if (typeCode != null && typeCode.length() > 0) {
				requestInputParameters.append("&typeCode=" + typeCode);
			}
			
			String sendRequestInputParams= requestInputParameters.toString();
			
			log.info("# Calling NSC Common Details API Details");

			String url = apiKeyProperties.getNscUrl() + "/CommonDetailsAPI.htm?"+sendRequestInputParams;

			log.info("Url :" + url);

			ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
			log.info("Response code ######## " + response.getStatusCode());
			return response;

		} catch (Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusmsg", "Common Details service failed.");
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
		
	}
	
	@GetMapping("/updateConsDetails")
	public ResponseEntity<?>  updateConsDetails(
			@RequestParam String consumerNo,
			@RequestParam String substationId,
			@RequestParam String feederId,
			@RequestParam String dtrId,
			@RequestParam String poleId,
			@RequestParam String userId){
		
		log.info("In update consumer network Info service");
		
		Map<String,String> statusMap = new HashMap<>();

		
		try {
			
			log.info("# Calling update consumer network Info service.");

			String url = apiKeyProperties.getCscUrl() + "/updateConsAssetMapAPI.htm?consumerNo="+consumerNo+"&substationId="+substationId+"&feederId="+feederId+"&dtrId="+dtrId+"&poleId="+poleId+"&userId="+userId;

			log.info("Url :" + url);
			
			HttpEntity<String> request = new HttpEntity<String>("");

			ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
			log.info("Response code ######## " + response.getStatusCode());
			return response;
			
		} catch (Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusmsg", "Calling update consumer network Info service failed");
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
		
	}
	
	
}
