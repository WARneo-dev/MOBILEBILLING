package com.ss.mobile.billing.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.repository.NativeQueryRepository;
import com.ss.mobile.billing.repository.OfficeRepository;
import com.ss.mobile.billing.service.OfficeDataService;

@RestController
@RequestMapping("/api/v1/officeData")
public class OfficeDataController {

	@Autowired
	OfficeRepository officeRepository;
	
	@Autowired
	OfficeDataService officeDataService;
	 
	@Autowired
	NativeQueryRepository nativeQueryRepository;
	 
	
	@GetMapping("/getZone")
	public ResponseEntity<?> getZoneData(
			@RequestParam(value="officeId",required=false) String officeId) {
		Map<String, String> statusMap = new HashMap<String, String>();
		List<Object> zoneDetailsList = null;
		List<Map> zoneOfcDetailsList = new ArrayList<Map>();
		
		try {
			zoneDetailsList = officeRepository.getZone();
			 Map<String, String> zoneMap;
			if (zoneDetailsList != null && !zoneDetailsList.isEmpty()) {
				for (int i = 0; i < zoneDetailsList.size(); i++) {
					
					Object[] obj = (Object[]) zoneDetailsList.get(i);
					//zoneMap.put("" + obj[0], "" + obj[1]);
					zoneMap = new HashMap<String, String>();
					zoneMap.put("zoneId",  obj[0].toString());
					zoneMap.put("zoneName",  obj[2].toString());
					zoneOfcDetailsList.add(zoneMap);
				}

				return new ResponseEntity<>(zoneOfcDetailsList, HttpStatus.OK);
			} else {
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: No  Details available to display");

				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
			
		} catch (Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Details");

			zoneOfcDetailsList = null;
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}

	}

	@GetMapping("/getCircle")
	public ResponseEntity<?> getcircleData(
			@RequestParam("zoneId") String zoneId
			) {
		Map<String, String> statusMap = new HashMap<String, String>();
		List<Object> zoneDetailsList = null;
		List<Map> zoneOfcDetailsList = new ArrayList<Map>();
		try {
			zoneDetailsList = officeRepository.getCircle(zoneId);
			 Map<String, String> zoneMap ;
			if (zoneDetailsList != null && !zoneDetailsList.isEmpty()) {
				for (int i = 0; i < zoneDetailsList.size(); i++) {
					zoneMap = new HashMap<String, String>();
					Object[] obj = (Object[]) zoneDetailsList.get(i);
					//zoneMap.put("" + obj[0], "" + obj[1]);
					zoneMap.put("circleId",  obj[0].toString());
					zoneMap.put("circleName",  obj[2].toString());
					zoneOfcDetailsList.add(zoneMap);
				}

				return new ResponseEntity<>(zoneOfcDetailsList, HttpStatus.OK);
			} else {
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: No  Details available to display");

				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
			
		} catch (Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Details");

			zoneOfcDetailsList = null;
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}

	}
	

	@GetMapping("/getDivision")
	public ResponseEntity<?> getDivisionData(
			@RequestParam("circleId") String circleId
			) {
		Map<String, String> statusMap = new HashMap<String, String>();
		List<Object> zoneDetailsList = null;
		List<Map> zoneOfcDetailsList = new ArrayList<Map>();
		try {
			zoneDetailsList = officeRepository.getDivision(circleId);
			 Map<String, String> zoneMap ;
			if (zoneDetailsList != null && !zoneDetailsList.isEmpty()) {
				for (int i = 0; i < zoneDetailsList.size(); i++) {
					zoneMap = new HashMap<String, String>();
					Object[] obj = (Object[]) zoneDetailsList.get(i);
					//zoneMap.put("" + obj[0], "" + obj[1]);
					zoneMap.put("divisionId",  obj[0].toString());
					zoneMap.put("divisionName",  obj[2].toString());
					zoneOfcDetailsList.add(zoneMap);
				}

				return new ResponseEntity<>(zoneOfcDetailsList, HttpStatus.OK);
			} else {
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: No  Details available to display");

				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
			
		} catch (Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Details");

			zoneOfcDetailsList = null;
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}

	}

	
	@GetMapping("/getSubDivision")
	public ResponseEntity<?> getSubDivisionData(
			@RequestParam("divisionId") String divisionId
			) {
		Map<String, String> statusMap = new HashMap<String, String>();
		List<Object> zoneDetailsList = null;
		List<Map> zoneOfcDetailsList = new ArrayList<Map>();
		try {
			zoneDetailsList = officeRepository.getSubDiv(divisionId);
			 Map<String, String> zoneMap ;
			if (zoneDetailsList != null && !zoneDetailsList.isEmpty()) {
				for (int i = 0; i < zoneDetailsList.size(); i++) {
					Object[] obj = (Object[]) zoneDetailsList.get(i);
					zoneMap = new HashMap<String, String>();
					//zoneMap.put("" + obj[0], "" + obj[1]);
					zoneMap.put("subDivisionId",  obj[0].toString());
					zoneMap.put("subDivisionName",  obj[2].toString());
					zoneOfcDetailsList.add(zoneMap);
				}

				return new ResponseEntity<>(zoneOfcDetailsList, HttpStatus.OK);
			} else {
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: No  Details available to display");

				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
			
		} catch (Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Details");

			zoneOfcDetailsList = null;
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}

	}
	
	@GetMapping("/getOfficeData")
	public ResponseEntity<?> getOfficeData(
			@RequestParam("officeId") String officeId) {
		Map<String, String> statusMap = new HashMap<String, String>();
		List<Object> zoneDetailsList = null;
		List<Map> zoneOfcDetailsList = new ArrayList<Map>();
		
		try {
					String query=" SELECT     "
					+ " (SELECT ID FROM OFFICE_MASTER where OFFICETYPE_ID = '100-400' AND RECORD_STATUS=1 START WITH ID = O.ID CONNECT BY PRIOR PARENTOFFICE_ID = ID) AS ZONE_ID,    "
					+ " (SELECT NAME FROM OFFICE_MASTER where OFFICETYPE_ID = '100-400' AND RECORD_STATUS=1 START WITH ID = O.ID CONNECT BY PRIOR PARENTOFFICE_ID = ID) AS ZONE,    "
					+ " (SELECT ID FROM OFFICE_MASTER where OFFICETYPE_ID = '100-401' AND RECORD_STATUS=1 START WITH ID = O.ID CONNECT BY PRIOR PARENTOFFICE_ID = ID) AS CIRCLE_ID,    "
					+ " (SELECT NAME FROM OFFICE_MASTER where OFFICETYPE_ID = '100-401' AND RECORD_STATUS=1 START WITH ID = O.ID CONNECT BY PRIOR PARENTOFFICE_ID = ID) AS CIRCLE,    "
					+ " (SELECT ID FROM OFFICE_MASTER WHERE OFFICETYPE_ID = '100-402' AND RECORD_STATUS=1 START WITH ID = O.ID CONNECT BY PRIOR PARENTOFFICE_ID = ID) AS DIVISION_ID,    "
					+ " (SELECT NAME FROM OFFICE_MASTER WHERE OFFICETYPE_ID = '100-402' AND RECORD_STATUS=1 START WITH ID = O.ID CONNECT BY PRIOR PARENTOFFICE_ID = ID) AS DIVISION,    "
					+ " O.ID AS SUB_DIV_ID,    "
					+ " O.NAME AS SUB_DIV_NAME    "
					+ " FROM OFFICE_MASTER O    "
					+ " WHERE ID = :officeId    "
					+ " AND RECORD_STATUS = 1 " ;

			zoneDetailsList = officeRepository.getOffice(officeId);
			 Map<String, String> officeMap;
			if (zoneDetailsList != null && !zoneDetailsList.isEmpty()) {
				for (int i = 0; i < zoneDetailsList.size(); i++) {
					
					Object[] obj = (Object[]) zoneDetailsList.get(i);
					//zoneMap.put("" + obj[0], "" + obj[1]);
					officeMap = new HashMap<String, String>();
					officeMap.put("zoneId",  obj[0].toString());
					officeMap.put("zoneName",  obj[1].toString());
					officeMap.put("circleId",  obj[2].toString());
					officeMap.put("circleName",  obj[3].toString());
					officeMap.put("divisionId",  obj[4].toString());
					officeMap.put("divisionName",  obj[5].toString());
					officeMap.put("subDivisionId",  obj[6].toString());
					officeMap.put("subDivisionName",  obj[7].toString());
					
					zoneOfcDetailsList.add(officeMap);
				}

				return new ResponseEntity<>(zoneOfcDetailsList, HttpStatus.OK);
			} else {
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: No  Details available to display");

				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
			
		} catch (Exception e) {
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Details");

			zoneOfcDetailsList = null;
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}

	}
	
	@PostMapping("/getOfficeDataByDesig")
	public ResponseEntity<?> getOfficeDataByDesig(
			@RequestParam("desigId") String desigId,
			@RequestParam("officeId") String officeId
			) {
		Map<String, String> statusMap = new HashMap<String, String>();
		List<Map> zoneOfcDetailsList = new ArrayList<Map>();
		String query ="";
		try {
			 
			   if(desigId!=null && desigId.length()>0 && desigId.equals("852") ) {
				 //  zoneDetailsList= officeDataService.getTillCircleData(officeId);
				   	officeDataService.getTillCircleData(officeId);
				    query = officeDataService.getTillCircleData(officeId);
			   }
			   if(desigId!=null && desigId.length()>0 && desigId.equals("850") ) {
				   query= officeDataService.getTillDivisionData(officeId);
			   }
			   if(desigId!=null && desigId.length()>0 && desigId.equals("847") ) {
				   query= officeDataService.getTillSubDivData(officeId);
			   }
			   if(desigId!=null && desigId.length()>0 && (desigId.equals("846")||desigId.equals("814")) ) {
				   query= officeDataService.getSubDivDataOnJe(officeId);
			   }
			
			   List<Object> dataList = null;
			   try{
					dataList = nativeQueryRepository.getDataByNativeQuery(query);
					
				}
				catch(Exception e) {
					dataList = null;
					e.printStackTrace();
				}
		    Map<String, String> officeMap;
		    
		   if (dataList != null && !dataList.isEmpty()) {
			   if(desigId!=null && desigId.length()>0 && desigId.equals("852") ) {
				   for (int i = 0; i < dataList.size(); i++) {
						
						Object[] obj = (Object[]) dataList.get(i);
						officeMap = new HashMap<String, String>();
						officeMap.put("zoneId",  obj[0]!=null?obj[0].toString(): "");
						officeMap.put("zoneName",  obj[1]!=null?obj[1].toString():"");
						officeMap.put("circleId",  obj[2]!=null?obj[2].toString():"");
						officeMap.put("circleName",  obj[3]!=null?obj[3].toString():"");
						officeMap.put("divisionId",  "");
						officeMap.put("divisionName",  "");
						officeMap.put("subDivisionId",  "");
						officeMap.put("subDivisionName",  "");
						
						zoneOfcDetailsList.add(officeMap);
					}
			    	
			    }else 
			    if(desigId!=null && desigId.length()>0 && desigId.equals("850") ) {
			    	for (int i = 0; i < dataList.size(); i++) {
						
						Object[] obj = (Object[]) dataList.get(i);
						officeMap = new HashMap<String, String>();
						officeMap.put("zoneId",  obj[0]!=null?obj[0].toString(): "");
						officeMap.put("zoneName",  obj[1]!=null?obj[1].toString():"");
						officeMap.put("circleId",  obj[2]!=null?obj[2].toString():"");
						officeMap.put("circleName",  obj[3]!=null?obj[3].toString():"");
						officeMap.put("divisionId",  obj[4]!=null?obj[4].toString():"");
						officeMap.put("divisionName",  obj[5]!=null?obj[5].toString():"");
						officeMap.put("subDivisionId",  "");
						officeMap.put("subDivisionName",  "");
						
						zoneOfcDetailsList.add(officeMap);
					}
			    }else 
			    if(desigId!=null && desigId.length()>0 && desigId.equals("847") ) {
			    	for (int i = 0; i < dataList.size(); i++) {
						
						Object[] obj = (Object[]) dataList.get(i);
						officeMap = new HashMap<String, String>();
						officeMap.put("zoneId",  obj[0]!=null?obj[0].toString(): "");
						officeMap.put("zoneName",  obj[1]!=null?obj[1].toString():"");
						officeMap.put("circleId",  obj[2]!=null?obj[2].toString():"");
						officeMap.put("circleName",  obj[3]!=null?obj[3].toString():"");
						officeMap.put("divisionId",  obj[4]!=null?obj[4].toString():"");
						officeMap.put("divisionName",  obj[5]!=null?obj[5].toString():"");
						officeMap.put("subDivisionId",  obj[6]!=null?obj[6].toString():"");
						officeMap.put("subDivisionName",  obj[7]!=null?obj[7].toString():"");
						
						zoneOfcDetailsList.add(officeMap);
					}
			    }else 
			    if(desigId!=null && desigId.length()>0 && (desigId.equals("847")|| desigId.equals("846") ||desigId.equals("814") )) {
			    	for (int i = 0; i < dataList.size(); i++) {
						
						Object[] obj = (Object[]) dataList.get(i);
						officeMap = new HashMap<String, String>();
						officeMap.put("zoneId",  obj[0]!=null?obj[0].toString(): "");
						officeMap.put("zoneName",  obj[1]!=null?obj[1].toString():"");
						officeMap.put("circleId",  obj[2]!=null?obj[2].toString():"");
						officeMap.put("circleName",  obj[3]!=null?obj[3].toString():"");
						officeMap.put("divisionId",  obj[4]!=null?obj[4].toString():"");
						officeMap.put("divisionName",  obj[5]!=null?obj[5].toString():"");
						officeMap.put("subDivisionId",  obj[6]!=null?obj[6].toString():"");
						officeMap.put("subDivisionName",  obj[7]!=null?obj[7].toString():"");
						zoneOfcDetailsList.add(officeMap);
					}
			    }
			   return new ResponseEntity<>(zoneOfcDetailsList, HttpStatus.OK);
			} else {
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: No  Details available to display");

				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Details");

			zoneOfcDetailsList = null;
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		
	}
	
}
