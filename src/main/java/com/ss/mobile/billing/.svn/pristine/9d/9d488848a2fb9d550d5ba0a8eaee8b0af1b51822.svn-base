package com.ss.mobile.billing.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.DivisionOffice;
import com.ss.mobile.billing.model.SubDivisionOffice;
import com.ss.mobile.billing.repository.DivisionOfficeRepository;
import com.ss.mobile.billing.repository.NativeQueryRepository;
import com.ss.mobile.billing.repository.SubDivisionOfficeRepository;
import com.ss.mobile.billing.resources.DashboardDefaults;
import com.ss.mobile.billing.service.ConnectionDB;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashBoardController {

	private DashboardDefaults dashboardDefaults;

	@Autowired
	private ConnectionDB connectionDB;

 	@Autowired
	private DivisionOfficeRepository divisionOfficeRepository;

 	@Autowired
	private SubDivisionOfficeRepository subDivisionOfficeRepository;
	
	@GetMapping("/billCount/dayWise")
	public ResponseEntity<?> getDaywiseBillCount(@RequestParam String office) {
		
		dashboardDefaults = new DashboardDefaults();
		Map<String, String> statusMap = new HashMap<String, String>();
		statusMap.put("billBasis", "");
		statusMap.put("billCount", "");
		
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		String officeIds="";
		
		Connection connectionPMBDB = connectionDB.getConnectionPMBDB();

		officeIds = DashboardDefaults.getOffices(office, connectionPMBDB);
			
		try {

			String query = " select bill_basis, count(0) as CNT"
					+ " from ONL_OFL_BILL_DETAILS_T"
					+ " where to_char(blissue_dt,'DD-MM-YYYY') =to_char(sysdate,'DD-MM-YYYY')"
					+ " and record_status = 1"
					+ " and office_id in("+officeIds+")"
					+ " group by bill_basis";

			System.out.println(" Billing Billed count query : " + query);
			pstmt = connectionPMBDB.prepareStatement(query);
			rset = pstmt.executeQuery();
			System.out.println("Data Fetch successfully");
//			List<Object> dataList = new ArrayList<Object>();
//			Map<String, String> tempMap = new HashMap<String, String>();
			Map<String, String> dayDetailsMap = dashboardDefaults.getDayWiseCountMap();
			
			if (rset != null) {
				
				while (rset.next()) {
					// tempMap.put(rset.getString("bill_basis"),rset.getString("CNT"));
					dayDetailsMap.put("" + rset.getString("bill_basis"), "" + rset.getString("CNT"));
					// dataList.add(dayDetailsMap);
				}
				System.out.println(dayDetailsMap);
				
				// connectionDB.close();
//				System.out.println("Connection1 Closed successfully");
				// return new ResponseEntity<>(tempMap,HttpStatus.OK);

			}
			connectionDB.close();
			System.out.println("Connection1 Closed successfully");

			return new ResponseEntity<>(dayDetailsMap, HttpStatus.OK);

		} catch (Exception ex) {
			connectionDB.close();
			ex.printStackTrace();
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Dashboard Details");
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
	}

	@GetMapping("/billCount/monthWise")
	public ResponseEntity<?> getMonthwiseBillCount(@RequestParam String monthYear,@RequestParam String office) {

		dashboardDefaults = new DashboardDefaults();
		Map<String, String> statusMap = new HashMap<String, String>();
		statusMap.put("billBasis", "");
		statusMap.put("billCount", "");

		
//		List<Object> dayDetailsList = null;
		PreparedStatement pstmt1 = null;
		ResultSet rset1 = null;
		String officeIds="";

		Connection connectionPMBDB = connectionDB.getConnectionPMBDB();

		officeIds = DashboardDefaults.getOffices(office, connectionPMBDB);
		
		try {

			String query = " select bill_basis, count(0) as CNT"
					+ " from ONL_OFL_BILL_DETAILS_T"
					+ " where to_char(blissue_dt,'MM-YYYY') ='"+monthYear+"'"
					+ " and record_status = 1"
					+ " and office_id in("+officeIds+")"
					+ " group by bill_basis";

			System.out.println(" Billing Billed count query : " + query);
			pstmt1 = connectionPMBDB.prepareStatement(query);
			rset1 = pstmt1.executeQuery();
			System.out.println("Data Fetch successfully");
//			List<Object> dataList = new ArrayList<Object>();
//			Map<String, String> tempMap = new HashMap<String, String>();
			Map<String, String> dayDetailsMap = dashboardDefaults.getMonthWiseCountMap();
			if (rset1 != null) {
				while (rset1.next()) {

					// tempMap.put(rset.getString("bill_basis"),rset.getString("CNT"));
					dayDetailsMap.put("" + rset1.getString("bill_basis"), "" + rset1.getString("CNT"));
					// dataList.add(dayDetailsMap);
				}
				System.out.println(dayDetailsMap);

				// return new ResponseEntity<>(tempMap,HttpStatus.OK);

			}
			connectionDB.close();
			System.out.println("Connection1 Closed successfully");

			return new ResponseEntity<>(dayDetailsMap, HttpStatus.OK);

		} catch (Exception ex) {
			ex.printStackTrace();
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Dashboard Details");

//			dayDetailsList = null;

			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
	}	
	@GetMapping("/officeDetails/divisonData")
	public ResponseEntity<?> getDaywiseOfficeBillCount()
	{ 
 		Map<String, String> statusMap = new HashMap<String, String>();
	 	
		List<DivisionOffice> divisionOfficeList = null;
		
		try{
			divisionOfficeList = divisionOfficeRepository.findAll();
			  if(divisionOfficeList != null && !divisionOfficeList.isEmpty())
			 {
					return new ResponseEntity<>(divisionOfficeList, HttpStatus.OK);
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
		
	@GetMapping("/officeDetails/subDivisonData")
	public ResponseEntity<?> getSubdivisionByDivisionId(@RequestParam("divisionId") String divisionId) {
		
		Map<String, String> statusMap = new HashMap<String, String>();

		List<SubDivisionOffice> subDivisionOfficeList = null;
		
		try {
			subDivisionOfficeList = subDivisionOfficeRepository.findDataByDivisionId(divisionId);
			if (subDivisionOfficeList != null && !subDivisionOfficeList.isEmpty()) {
				return new ResponseEntity<>(subDivisionOfficeList, HttpStatus.OK);
			} else {
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: Sub-Division Data Not Available By Selected Division");

				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
		}
		catch(Exception e) {
			System.out.println("## Error : "+e);
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Subdivision Details");		 
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
	}
}
