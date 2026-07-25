package com.ss.mobile.billing.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.BookGroupDataModel;
import com.ss.mobile.billing.repository.BookGroupRepository;

@RestController
public class BookGroupDataController {

 	@Autowired
	private BookGroupRepository bookGroupRepository;
		
	@GetMapping("/api/v1/meterReader/bookgroupdata/subdiv")
	public ResponseEntity<?> getDaywiseBillCount(@RequestParam("subdivId") String subdivId,@RequestParam("billGrp") String billGrp)
	{ 
 		Map<String, String> statusMap = new HashMap<String, String>();
	 	
		List<BookGroupDataModel> bookGroupDataList = null;
		
		try{
			bookGroupDataList = bookGroupRepository.findDataBySubdivisionId(subdivId,billGrp);
			  if(bookGroupDataList != null && !bookGroupDataList.isEmpty())
			 {
					return new ResponseEntity<>(bookGroupDataList, HttpStatus.OK);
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
