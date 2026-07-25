package com.ss.mobile.billing.controller;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.service.ConnectionDB;

@CrossOrigin(origins = "*")
@RestController
public class MapLocationController {

	@Autowired
	private ConnectionDB connectionDB;

	    
//	    @GetMapping("/api/v1/meterReader/billLocation")
//	 	public ResponseEntity<?> getLocationDataByMeterReader(@RequestParam ("userId") Long userId,@RequestParam("billDate") String billDate)
//		{ 
//		 	Map<String, String> statusMap = new HashMap<String, String>();
//		 	
//			List<BillDetailsResponse> billDetails = null;
//		 	 System.out.println("## LOCATION BY USER :: "+userId+" ## BLDATE :: "+billDate);
//			
//			try{
//				billDetails = meterReaderMeterReadingRepository.getLocationDetailsByMeterReader(userId, billDate) ;
//				 if(billDetails != null && !billDetails.isEmpty())
//				 {
//				 	return new ResponseEntity<>(billDetails, HttpStatus.OK);
//				 }
//				 else {
//						statusMap.put("status", "ERROR");
//						statusMap.put("statusMessage", "ER01: Reader Data Not Available");
//		 			 return new ResponseEntity<>(statusMap, HttpStatus.OK);
//				 }
//			}
//			catch(Exception e) {
//				System.out.println("## Error : "+e);
//				statusMap.put("status", "ERROR");
//				statusMap.put("statusMessage", "ER01: Error while fetching Subdivision Details");		 
//				return new ResponseEntity<>(statusMap, HttpStatus.OK);
//			}
//			
//		}
	    @GetMapping("/api/v1/meterReader/billLocation")
	 	public ResponseEntity<?> getLocationDataByMeterReader(
	 			@RequestParam ("meterReaderId") String meterReaderId,
	 			@RequestParam("billDate") String billDate,
	 			@RequestParam("dateType") String dateType
	 			) throws Exception
		{
			Map<String, String> statusMap = new HashMap<String, String>();
		     String query="";
		     PreparedStatement pstmt = null;
			 ResultSet rset=null;
			 String[] dt=null;
			 
			 if(dateType.equals("M"))
			 {
				dt = billDate.split("/");
				 if(dt[0].length()<2)
			     {
					 dt[0] = "0"+dt[0];
			     }
			 }
		     
		      query+=   " select  rownum as SNo,A.ACCOUNT_NO,B.NAME AS CONSUMER_NAME,A.BILL_BASIS, A.BILL_MOD, "
		      		+ " A.BLISSUE_DT,A.LONGITUDE,A.LATITUDE "
		      		+ "from ONL_OFL_BILL_DETAILS_T A, CONSUMER_MASTER B        "
		      		+ " where A.METER_READER_ID='"+meterReaderId+"' "
		      		+ " AND A.CONS_NUMBER=B.ID  ";
		      		query += " and A.LONGITUDE<>0 and A.LATITUDE<>0 ";		// for excluding the records with lat, long 0
//				      if(billDate != null && !"".equals(billDate))
//				 		{
//				 			query += " and to_char(BLISSUE_DT,'DD-MM-YYYY')= '"+billDate+"'";
//				 		}
		      		 if(dateType.equals("D"))
				 		{
				 			query += " and to_char(BLISSUE_DT,'DD-MM-YYYY')= '"+billDate+"'";
				 		}
		      		 else
		      		 {
		      			query +=" and month(BLISSUE_DT)="+dt[0]+" and year(BLISSUE_DT)="+dt[1];
		      		 }
				      query += " order by A.BLISSUE_DT ";
		        System.out.println(" Query :"+query);
				pstmt=connectionDB.getConnectionPMBDB().prepareStatement(query);
		 		rset= pstmt.executeQuery();
		 		Map<String, String> tempMap = null;
		 	   List<Map<String, String>> dataList= new ArrayList<Map<String, String>>();
		 	  
				try { 
				if(rset != null) {

	 				while(rset.next())
	 				{
	 					tempMap = new TreeMap<String, String>();
	 					
	 						//tempMap.put("SNo",rset.getString("SNo"));
	 						tempMap.put("accountNumber",rset.getString("ACCOUNT_NO"));
	 						tempMap.put("consumerName",rset.getString("CONSUMER_NAME"));
	 						tempMap.put("billBasis",rset.getString("BILL_BASIS"));
	 						tempMap.put("billMode",rset.getString("BILL_MOD"));
	 						tempMap.put("blIssueDate",rset.getString("blissue_dt"));
	 						tempMap.put("latitude",rset.getString("LATITUDE"));
	 						tempMap.put("longitude",rset.getString("LONGITUDE"));
	 						
	 						dataList.add(tempMap);
	 				}
	 				
	 				return new ResponseEntity<>(dataList, HttpStatus.OK);
				}
				connectionDB.close();
					System.out.println("Connection Closed");
				}
				catch(Exception e) 
			     {
					 System.out.println("## Error MB 101 : "+e);
					 statusMap.put("status", "ERROR");
					 statusMap.put("statusMessage", "ER01: Error while fetching Details : "+e.getMessage());
					 return new ResponseEntity<>(statusMap, HttpStatus.OK);
				 } 
				return new ResponseEntity<>(statusMap, HttpStatus.OK);
		
		}
	    
	    @GetMapping("/api/v1/meterReader/lastLocation")
	 	public ResponseEntity<?> getLastLocationDataOfMeterReader(@RequestParam ("meterReaderId") String meterReaderId) throws Exception
		{
			Map<String, String> statusMap = new HashMap<String, String>();
		     String query="";
		     PreparedStatement pstmt = null;
			 ResultSet rset=null;
		     
		      query+= " select LONGITUDE,LATITUDE,METER_READER_ID,CREATE_DATE,BILL_MOD from ONL_OFL_BILL_DETAILS_T "
		      		+ " where RECORD_STATUS=1 and trunc(CREATE_DATE)=trunc(sysdate) "
		      		+ " and METER_READER_ID='"+meterReaderId+"' "
		      		+ " order by create_date desc fetch first row only ";
		     
		        System.out.println(" Query :"+query);
				pstmt=connectionDB.getConnectionPMBDB().prepareStatement(query);
		 		rset= pstmt.executeQuery();
		 		Map<String, String> tempMap = null;
		 	   List<Map<String, String>> dataList= new ArrayList<Map<String, String>>();
		 	  
				try { 
				if(rset != null) {

	 				while(rset.next())
	 				{
	 					tempMap = new TreeMap<String, String>();
	 					
	 						tempMap.put("latitude",rset.getString("LATITUDE"));
	 						tempMap.put("longitude",rset.getString("LONGITUDE"));
	 						tempMap.put("meterReaderId",rset.getString("METER_READER_ID"));
	 						tempMap.put("createDate",rset.getString("CREATE_DATE"));
	 						tempMap.put("billMode",rset.getString("BILL_MOD"));	 						
	 						
	 						dataList.add(tempMap);
	 				}
	 				
	 				return new ResponseEntity<>(dataList, HttpStatus.OK);
				}
					connectionDB.close();
					System.out.println("Connection Closed");
				}
				catch(Exception e) 
			     {
					 System.out.println("## Error MB 101 : "+e);
					 statusMap.put("status", "ERROR");
					 statusMap.put("statusMessage", "ER01: Error while fetching Details : "+e.getMessage());
					 return new ResponseEntity<>(statusMap, HttpStatus.OK);
				 } 
				return new ResponseEntity<>(statusMap, HttpStatus.OK);
		
		}
	    
		@GetMapping("/api/v1/meterReader/map/billMonths")
		public ResponseEntity<?> getBillMonthYear()
		{
		 	Map<String, String> statusMap = new HashMap<String, String>();
		 	List<Object> dataList = null;
			PreparedStatement pstmt = null;
			ResultSet rset = null;
			try {

				String query = " select distinct month(CREATE_DATE),year(CREATE_DATE) , lpad(month(CREATE_DATE),2,0) || '/' || year(CREATE_DATE) as month_year "
						+ " from ONL_OFL_BILL_DETAILS_T "
						+ " order  by 2 desc,1 desc "
						+ " fetch first 2 rows only ";
				
				System.out.println(" Map Month Year Query : " + query);
				pstmt = connectionDB.getConnectionPMBDB().prepareStatement(query);
				rset = pstmt.executeQuery();
				System.out.println("Data Fetch successfully");
			   dataList=new ArrayList<Object>();
				if(rset != null)
	   			{
	   				while(rset.next())
	   				{
	   					Map<String, String> tempMap = new HashMap<String, String>();
	   					tempMap.put("billMonthYear",rset.getString("month_Year"));
	   					dataList.add(tempMap);
	   				}
	   				System.out.println(dataList);
	   				//connectionDB.close();
	   				System.out.println("Connection1 Closed successfully");
	   				//return new  ResponseEntity<>(tempMap,HttpStatus.OK);
	   			
	   			}
		   		return new  ResponseEntity<>(dataList,HttpStatus.OK);
			} catch (Exception ex) {
				ex.printStackTrace();
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: Error while fetching MonthYear Details");

				dataList = null;
				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
		
		}
}
