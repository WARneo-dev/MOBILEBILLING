package com.ss.mobile.billing.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.BookGroupDataModel;
import com.ss.mobile.billing.model.MeterReaderRouteModel;
import com.ss.mobile.billing.repository.BookGroupRepository;
import com.ss.mobile.billing.repository.MeterReaderRouteRepository;
import com.ss.mobile.billing.service.UUIDMostLeastBitsService;

@RestController
public class MeterReaderRouteController {
	

 	@Autowired
	private MeterReaderRouteRepository meterReaderRouteRepository;
 	
 	@Autowired
 	private BookGroupRepository bookGroupRepository;

	@Autowired
	private UUIDMostLeastBitsService uuidMostLeastBitsService;

	@PostMapping("/api/v1/meterReader/routeData/create")
	public ResponseEntity<?> saveMeterReaderRoute(@RequestBody MeterReaderRouteModel meterReaderRouteFromRequest) {
		
		System.out.println("# Request Route String :: " + meterReaderRouteFromRequest.toString());
		
		Map<String, String> statusMap = new HashMap<String, String>();

		List<BookGroupDataModel> bookGroupDataList = new ArrayList<>();
		
		try {
			
			if (!meterReaderRouteFromRequest.getSubDivisionId().startsWith("100-")) {
				meterReaderRouteFromRequest.setSubDivisionId("100-" + meterReaderRouteFromRequest.getSubDivisionId());
			}
			
			List<MeterReaderRouteModel> findByuserDetailsId = meterReaderRouteRepository
					.findByuserDetailsId(meterReaderRouteFromRequest.getUserDetailsId());
			
			if(findByuserDetailsId!=null && !findByuserDetailsId.isEmpty()) {
				
				for (MeterReaderRouteModel meterReaderRouteModel : findByuserDetailsId) {
					
					if( meterReaderRouteFromRequest.getSubDivisionId().equals(meterReaderRouteModel.getSubDivisionId())) {
						
						statusMap.put("status", "ERROR");
						statusMap.put("statusMessage", "Route Already present for this Meter Reader");
						return new ResponseEntity<>(statusMap, HttpStatus.OK);
					}
					
				}
				
			}
			
			if(meterReaderRouteFromRequest.getBookIds()!=null) {
				
				/*
				 * bookGroupDataList = bookGroupRepository
				 * .findDataBySubdivisionId(meterReaderRouteFromRequest.getSubDivisionId());
				 */
				
				String[] bookIds = meterReaderRouteFromRequest.getBookIds();
				
				for (String bookId : bookIds) {
					
					 BookGroupDataModel bookGroupDataModel = bookGroupRepository.findById(Long.parseLong(bookId)).orElse(new BookGroupDataModel());
					 bookGroupDataList.add(bookGroupDataModel);
				}

				if (bookGroupDataList != null && !bookGroupDataList.isEmpty()) {
					
					for (BookGroupDataModel bookGroupDataModel : bookGroupDataList) {
						try {
							Thread.sleep(1);
						} catch (Exception e) {

						}

						MeterReaderRouteModel meterReaderRouteModel = new MeterReaderRouteModel();

						long most64SigBits = uuidMostLeastBitsService.get64MostSignificantBitsForVersion1();
						long least64SigBits = uuidMostLeastBitsService.get64LeastSignificantBitsForVersion1();
						UUID uuid = new UUID(most64SigBits, least64SigBits);
						meterReaderRouteModel.setId(Long.valueOf(uuid.timestamp()));
						meterReaderRouteModel.setDivisionId(meterReaderRouteFromRequest.getDivisionId());
						meterReaderRouteModel.setSubDivisionId(meterReaderRouteFromRequest.getSubDivisionId());
						meterReaderRouteModel.setUserDetailsId(meterReaderRouteFromRequest.getUserDetailsId());
						meterReaderRouteModel.setOfficeId(meterReaderRouteFromRequest.getSubDivisionId());
						meterReaderRouteModel.setBookId(bookGroupDataModel.getBookId());
						meterReaderRouteModel.setBillGroup(bookGroupDataModel.getGroupNumber());
						meterReaderRouteModel.setBookNo(bookGroupDataModel.getBookCode());
						meterReaderRouteModel.setInsertDate(LocalDateTime.now());
						System.out.println("## Local Date Time : " + LocalDateTime.now());
						System.out.println("## Going To Save Route..:: " + meterReaderRouteModel.toString());
						meterReaderRouteRepository.save(meterReaderRouteModel);
					}
					
					statusMap.put("status", "SUCCESS");
					statusMap.put("statusMessage", "Route Created for the Meter Reader");
					return new ResponseEntity<>(statusMap, HttpStatus.OK);
					
				} else {
					statusMap.put("status", "ERROR");
					statusMap.put("statusMessage", "ER01: Book and Group Details Not Found");
					return new ResponseEntity<>(statusMap, HttpStatus.OK);
				}
				
			}else {
				
				MeterReaderRouteModel meterReaderRouteModel = new MeterReaderRouteModel();

				long most64SigBits = uuidMostLeastBitsService.get64MostSignificantBitsForVersion1();
				long least64SigBits = uuidMostLeastBitsService.get64LeastSignificantBitsForVersion1();
				UUID uuid = new UUID(most64SigBits, least64SigBits);
				meterReaderRouteModel.setId(Long.valueOf(uuid.timestamp()));
				meterReaderRouteModel.setDivisionId(meterReaderRouteFromRequest.getDivisionId());
				meterReaderRouteModel.setSubDivisionId(meterReaderRouteFromRequest.getSubDivisionId());
				meterReaderRouteModel.setUserDetailsId(meterReaderRouteFromRequest.getUserDetailsId());
				meterReaderRouteModel.setOfficeId(meterReaderRouteFromRequest.getSubDivisionId());
				meterReaderRouteModel.setBookId(null);
				meterReaderRouteModel.setBillGroup(null);
				meterReaderRouteModel.setRowStatus(1);
				meterReaderRouteModel.setInsertDate(LocalDateTime.now());
				System.out.println("## Local Date Time : " + LocalDateTime.now());
				System.out.println("## Going To Save Route..:: " + meterReaderRouteModel.toString());
				meterReaderRouteRepository.save(meterReaderRouteModel);
				
				statusMap.put("status", "SUCCESS");
				statusMap.put("statusMessage", "Route Created for the Meter Reader");
				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
			
		} catch (Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while creating meter reader route : " + e.getMessage());
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		
	}
	
	@PostMapping("/api/v1/meterReader/routeData/checkReader")
	public ResponseEntity<?> checkMeterReaderRoute(@RequestParam("userid") Long userid,
			@RequestParam("officeId") String officeId)
	{ 
		List<MeterReaderRouteModel> meterReaderRouteList = null;
		Map<String, String> statusMap = new HashMap<String, String>(); 
		try{
			meterReaderRouteList = meterReaderRouteRepository.getDataByReaderRouteOfiiceId(userid, officeId);
	 	}
		catch(Exception e) {
			meterReaderRouteList = null;
	 		statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "E06 : Error while fetching Route for you.Please check with helpdesk team");
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
	
	 	if(meterReaderRouteList == null || meterReaderRouteList.isEmpty())
		{
	 		statusMap.put("status", "FAILED");
			statusMap.put("statusmsg", "E07 : Route Not found for the given account number. Please check with helpdesk team.");
			return new ResponseEntity<>(statusMap, HttpStatus.EXPECTATION_FAILED);
		}
	 	statusMap.put("status", "SUCCESS");
	 	return new ResponseEntity<>(statusMap, HttpStatus.OK);
	}
	
	
			    
}
