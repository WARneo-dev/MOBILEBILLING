package com.ss.mobile.billing.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.BillingAgency;
import com.ss.mobile.billing.model.VendorModel;
import com.ss.mobile.billing.repository.BillingAgencyRepository;
import com.ss.mobile.billing.repository.VendorRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/billingAgency")
public class BillingAgencyController {
 
 	@Autowired
	private VendorRepository vendorRepository;

	@PostMapping("/all")
	public ResponseEntity<?> getDaywiseBillCount()
	{ 
 		Map<String, String> statusMap = new HashMap<String, String>();
	 	
		List<VendorModel> vendorModelList = new ArrayList<>();
		
		try{
			vendorModelList = vendorRepository.findAll();
			
			  if(vendorModelList != null && !vendorModelList.isEmpty())
			 {
					return new ResponseEntity<>(vendorModelList, HttpStatus.OK);
			 }
			 else {
					statusMap.put("status", "ERROR");
					statusMap.put("statusMessage", "ER01: Division wise Details Not Found");
					return new ResponseEntity<>(statusMap, HttpStatus.OK);
			 }
		}
		catch(Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Dashboard Details");
	 		return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		
	}
		
  
	    
}
