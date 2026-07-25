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
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.SubdivisionWiseReaderWiseBilledCount;
import com.ss.mobile.billing.repository.DashBoardReportsRepository;
import com.ss.mobile.billing.resources.APIKeyProperties; 

@CrossOrigin(origins = "*")
@RestController
public class DashBoardReportsController {

  	@Autowired
	private APIKeyProperties apiKeyProperties;
	
  	@Autowired
  	private DashBoardReportsRepository dashBoardReportsRepository;
  	
	@PostMapping("/api/v1/dashboard/reports/subdivisionWiseReaderWiseBilledCount")
	public ResponseEntity<?> getDaywiseBillCount()
	{ 
	 	Map<String, String> statusMap = new HashMap<String, String>();
	 	
		List<Object> dataList = null;
		try{
			 dataList = dashBoardReportsRepository.getSubdivisionWiseReaderWiseBilledCount();
 			 List<SubdivisionWiseReaderWiseBilledCount> subdivisionWiseReaderWiseBilledCountList = new ArrayList<SubdivisionWiseReaderWiseBilledCount>();
			 if(dataList != null && !dataList.isEmpty())
			 {
				 for(int i=0;i<dataList.size();i++)
				 {
					 Object[] objectRow = (Object[]) dataList.get(i);
				   SubdivisionWiseReaderWiseBilledCount subdivisionWiseReaderWiseBilledCount = new SubdivisionWiseReaderWiseBilledCount();
				   subdivisionWiseReaderWiseBilledCount.setDivName(objectRow[0].toString());
				   subdivisionWiseReaderWiseBilledCount.setSubdivName(objectRow[1].toString());
				   subdivisionWiseReaderWiseBilledCount.setReaderCount(objectRow[2].toString());
				   subdivisionWiseReaderWiseBilledCount.setBilledScsCount(objectRow[3].toString());
				   subdivisionWiseReaderWiseBilledCount.setTodayBilled(objectRow[4].toString());
				   subdivisionWiseReaderWiseBilledCount.setTotalScs(objectRow[5].toString());
				   
				   subdivisionWiseReaderWiseBilledCountList.add(subdivisionWiseReaderWiseBilledCount);
				 }
 				 return new ResponseEntity<>(subdivisionWiseReaderWiseBilledCountList, HttpStatus.OK);
			 }
			 else {
					statusMap.put("status", "ERROR");
					statusMap.put("statusMessage", "ER01: No Daywise Details available to display in Dashboard");
				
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
