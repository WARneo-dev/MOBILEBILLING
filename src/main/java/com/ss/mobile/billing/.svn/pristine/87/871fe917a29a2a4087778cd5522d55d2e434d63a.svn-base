package com.ss.mobile.billing.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.DesignationModel;
import com.ss.mobile.billing.model.ScreenAccessModal;
import com.ss.mobile.billing.repository.DesignationRepository;
import com.ss.mobile.billing.repository.NativeQueryRepository;
import com.ss.mobile.billing.repository.ScreenAccessRepository;

@RestController
@RequestMapping("api/v1/ScreenAccessFlag")
public class ScreenAccessController {

 	
 	@Autowired
	private ScreenAccessRepository screenAccessRepository;
	
 	@Autowired
 	private DesignationRepository designationRepository;
 	
 	@Autowired
 	private NativeQueryRepository nativeQueryRepository;
 	
 	@GetMapping
 	public ResponseEntity<?> getScreenAccessByDesigId(@RequestParam ("desigId") String desigId)
	{ 
	 	Map<String, String> statusMap = new HashMap<String, String>();
	 	
		List<ScreenAccessModal> ScreenAccessList = null;
		try {
			ScreenAccessList = screenAccessRepository.findDataByDesigId(desigId);
			if (ScreenAccessList != null && !ScreenAccessList.isEmpty()) {
				return new ResponseEntity<>(ScreenAccessList, HttpStatus.OK);
			} else {
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: Screen Access Data Not Available By Selected Desig Id");
				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
		} catch (Exception e) {
			System.out.println("## Error : " + e);
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Access Details");
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		
	}

	@PostMapping("/getDesignationData")
	public ResponseEntity<?> getScreenAccessData(){
		Map<String, String> statusMap = new HashMap<String, String>();
	 	List<DesignationModel> designationList=null;
	 	//String query=" select ID,SHORT_NAME from designation_master where RECORD_STATUS=1  " ;
		try {
			designationList = designationRepository.getDesignationData();

			if (designationList != null && !designationList.isEmpty()) {
				return new ResponseEntity<>(designationList, HttpStatus.OK);
			} else {
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: Screen Access Data Not Available By Selected Desig Id");

				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}

		} catch (Exception ex) {
			System.out.println("## Error : " + ex);
			ex.printStackTrace();
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Access Details");
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
	}
 	
	@PostMapping("/getScreenAccessData")
 	public ResponseEntity<?> getScreenAccessData(@RequestParam ("desigId") String desigId)
	{ 
	 	Map<String, String> statusMap = new HashMap<String, String>();
	 	List<Map> ScreenAccessList = new ArrayList<Map>();
	 	Map<String,String> ScreenAccessMap = new HashMap<String, String>();
		try{
			String query="select  A.DESIG_ID,B.SHORT_NAME,A.DASHBORD_FLAG,A.REPORT_FLAG,"
					+ " A.REGISTRATION_FLAG,A.ROUTECREATION_FLAG,A.MAP_FLAG,A.ID,A.CREATE_DATE,A.CREATED_BY from "
					+ " MOBILEBILLING_SCREEN_ACCESS A, DESIGNATION_MASTER B"
					+ " where"
					+ " A.DESIG_ID=B.ID";
					if(desigId!=null && !desigId.equals("ALL") )
					{
						query += " and A.DESIG_ID='"+desigId+"'";
					}
					List<Object> dataList;
					dataList = nativeQueryRepository.getDataByNativeQuery(query);
			  if(dataList != null && !dataList.isEmpty())
			 {
				  for(int i=0;i<dataList.size();i++ ) {
					  ScreenAccessMap= new HashMap<String, String>();
					  Object obj[]=(Object[])dataList.get(i);
					  ScreenAccessMap.put("desigId", obj[0]!=null?obj[0].toString():"");
					  ScreenAccessMap.put("shortName", obj[1]!=null?obj[1].toString():"");
					  ScreenAccessMap.put("dashbordFlag", obj[2]!=null?obj[2].toString():"");
					  ScreenAccessMap.put("reportFlag", obj[3]!=null?obj[3].toString():"");
					  ScreenAccessMap.put("registrationFlag", obj[4]!=null?obj[4].toString():"");
					  ScreenAccessMap.put("routecreationFlag", obj[5]!=null?obj[5].toString():"");
					  ScreenAccessMap.put("mapFlag", obj[6]!=null?obj[6].toString():"");
					  ScreenAccessMap.put("id", obj[7]!=null?obj[7].toString():"");
					  //ScreenAccessMap.put("createDate", obj[8]!=null?obj[8].toString():"");
					  ScreenAccessMap.put("createdBy", obj[9]!=null?obj[9].toString():"");
					  
					  
					  ScreenAccessList.add(ScreenAccessMap);
				  }
			 	return new ResponseEntity<>(ScreenAccessList, HttpStatus.OK);
			 }
			 else {
					statusMap.put("status", "ERROR");
					statusMap.put("statusMessage", "ER01: Screen Access Data Not Available By Selected Desig Id");
				
				 return new ResponseEntity<>(statusMap, HttpStatus.OK);
			 }
		}
		catch(Exception e) {
			System.out.println("## Error : "+e);
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Access Details");		 
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		
	}
		    
	@PostMapping("/insertAccessScrnData")
	public ResponseEntity<?> saveRoleAccessData(@RequestBody  ScreenAccessModal screenAccessModal )
	{ 
		System.out.println("# Data  String :: "+screenAccessModal.toString());
 		
		Map<String, String> statusMap = new HashMap<String, String>();
	 	try{
	 		
	 		List<Object> scnAccessList = null;
	 		Long tableID=0L;
	 		scnAccessList = screenAccessRepository.getTableID();
			 if(scnAccessList != null && !scnAccessList.isEmpty())
				{
					String tableID1 = "";
					tableID1 = scnAccessList.get(0).toString();
					System.out.println(" table is is a " + tableID1);
					tableID = Long.parseLong(tableID1);
					tableID += 1;
				}

				ScreenAccessModal screenAccessModal1 = new ScreenAccessModal();
//	 				  long most64SigBits = uuidMostLeastBitsService.get64MostSignificantBitsForVersion1();
//					  long least64SigBits = uuidMostLeastBitsService.get64LeastSignificantBitsForVersion1();
//					  UUID uuid =  new UUID(most64SigBits, least64SigBits);
				screenAccessModal1.setId(tableID);
				screenAccessModal1.setDesigId(screenAccessModal.getDesigId());
				screenAccessModal1.setDashbordFlag(screenAccessModal.getDashbordFlag());
				screenAccessModal1.setMapFlag(screenAccessModal.getMapFlag());
				screenAccessModal1.setReportFlag(screenAccessModal.getReportFlag());
				screenAccessModal1.setRegistrationFlag(screenAccessModal.getRegistrationFlag());
				screenAccessModal1.setRoutecreationFlag(screenAccessModal.getRoutecreationFlag());
				screenAccessModal1.setRecordStatus(1);
				screenAccessModal1.setCreatedBy("101");
				screenAccessModal1.setCreateDate(LocalDateTime.now());
				System.out.println("## Local Date Time : " + LocalDateTime.now());
				System.out.println("## Going To Save Route..:: " + screenAccessModal1.toString());
				screenAccessRepository.save(screenAccessModal1);

				statusMap.put("status", "SUCCESS");
				statusMap.put("statusMessage", " Data Save Successfully ");
				return new ResponseEntity<>(statusMap, HttpStatus.OK);

			} catch (Exception e) {
				e.printStackTrace();
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: Error while saving data : " + e.getMessage());
				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}

	}
    
	@PostMapping("/updateRoleAccessData")
    public ResponseEntity<?> updateRoleAccessData(@RequestBody  ScreenAccessModal screenAccessModal )
	 { 
		Map<String, String> statusMap = new HashMap<String, String>();
		try {
			LocalDateTime createDate = null;
			Optional<ScreenAccessModal> scnAccessList = null;
			scnAccessList = screenAccessRepository.findById(screenAccessModal.getId());
			if (scnAccessList != null && !scnAccessList.isEmpty()) {
				createDate = scnAccessList.get().getCreateDate();
			}
			screenAccessModal.setCreateDate(createDate);
			screenAccessModal.setUpdateDate(LocalDateTime.now());
			screenAccessModal.setUpdatedBy("101");
			screenAccessModal.setRecordStatus(1);
			screenAccessRepository.save(screenAccessModal);

			statusMap.put("status", "SUCCESS");
			statusMap.put("statusMessage", " Data Save Successfully ");
			return new ResponseEntity<>(statusMap, HttpStatus.OK);

		} catch (Exception e) {
			e.printStackTrace();
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while saving data : " + e.getMessage());
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		
	}	
}
