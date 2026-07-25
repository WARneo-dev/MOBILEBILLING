package com.ss.mobile.billing.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.ResponseData;
import com.ss.mobile.billing.model.RoleModel;
import com.ss.mobile.billing.repository.RoleRepository;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/role")
@Slf4j
public class RoleCreationController {
	
	@Autowired
	RoleRepository roleRepository;
	
	@GetMapping()
	public ResponseEntity<?> getAllRole(){
		
		try{
			return ResponseEntity.ok(roleRepository.findAll());
			
		}catch(Exception e) {
			return ResponseEntity.ok(new ResponseData("ERROR",e.getMessage()));

		}
	}
	
	@PostMapping()
	public ResponseEntity<?> createRole(@RequestBody RoleModel roleModel){
		
		log.info("In the create new Role Method");
		
		roleModel.setCreateDate(LocalDateTime.now());
		roleModel.setCheckCondition(roleModel.getRole());
		
		try {
			
			roleRepository.save(roleModel);
			return ResponseEntity.ok(new ResponseData("SUCCESS","new Role created successfully"));

		}catch(Exception e) {
			
			return ResponseEntity.ok(new ResponseData("ERROR",e.getMessage()));
		}
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteRole(@PathVariable Long id) {

		log.info("In the delete Role Method");

		try {
			
			RoleModel roleModel = roleRepository.findById(id).orElseThrow(() -> new Exception("Role not found"));
			roleModel.setRecordStatus(0);
			roleRepository.save(roleModel);

			return ResponseEntity.ok(new ResponseData("SUCCESS","Role deleted successfully"));

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.ok(new ResponseData("ERROR",e.getMessage()));
		}
	}

}
