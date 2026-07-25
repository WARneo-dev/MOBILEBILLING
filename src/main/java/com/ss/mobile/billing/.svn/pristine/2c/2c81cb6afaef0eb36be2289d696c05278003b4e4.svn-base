package com.ss.mobile.billing.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.ResponseData;
import com.ss.mobile.billing.model.VendorModel;
import com.ss.mobile.billing.repository.VendorRepository;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/vendor")
@Slf4j
public class VendorController {

	@Autowired
	VendorRepository vendorRepository;

	@GetMapping("/details")
	public ResponseEntity<?> getAllVendorsDetails() {

		log.info("================In the getAllVendorsDetails method===============");

		try {
			
			return ResponseEntity.ok(vendorRepository.findAll());
			
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.ok(new ResponseData("ERROR", e.getMessage()));
		}
	}

	@PostMapping("/details")
	public ResponseEntity<?> createVendorDetails(@RequestBody VendorModel vendorModel) {

		log.info("================In the createVendorDetails method===============");

		vendorModel.setCreateDate(LocalDateTime.now());
		vendorModel.setCheckCondition(vendorModel.getVendorName());

		try {

			VendorModel save = vendorRepository.save(vendorModel);
			return ResponseEntity.ok(save);

		} catch (DataIntegrityViolationException e) {
			return ResponseEntity.ok(new ResponseData("ERROR", "Data already exist for this Vendor"));
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.ok(new ResponseData("ERROR", e.getMessage()));
		}
	}

}
