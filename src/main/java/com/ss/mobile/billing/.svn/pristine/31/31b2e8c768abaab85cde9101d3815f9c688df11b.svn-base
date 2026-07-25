package com.ss.mobile.billing.excel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.resources.DashboardDefaults;
import com.ss.mobile.billing.service.ConnectionDB;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/excelReport")
public class ExcelReportController {
	
	@Autowired
	private ConnectionDB connectionDB;
	
	
//	@GetMapping("/api/meterReader/month/ReaderWiseBillCnt")
//	public void getMeterReaderWiseMonthWiseData(
//			@RequestParam ("divisionId") String divisionId,
//			@RequestParam ("subDivisionId") String subDivisionId,
//			@RequestParam ("billBasis") String billBasis,			
//			HttpServletResponse response) throws IOException{
//		
//		String headings[] = {"DIVISION","SUB DIVISION", "METER READER", "MOBILE NUMBER","BILL BASIS", "BILLED SCS"};
//		 response.setContentType("application/octet-stream"); 
//		 Calendar calendar = Calendar.getInstance();
//		 String month = ""+(calendar.get(Calendar.MONTH)+1);
//	     String year =  ""+calendar.get(Calendar.YEAR);
//	     
//	     if(month.length()<2)
//	     {
//	    	 month = "0"+month;
//	     }
//	     
//	        String headerKey = "Content-Disposition";
//	        String headerValue = "attachment; filename=ReaderPerformance_" + month+""+year + ".xlsx";
//	        response.setHeader(headerKey, headerValue);
//	        if(divisionId == null || divisionId.trim().length()==0)
//	        {
//	        	divisionId = "ALL";
//	        }
//	        if(subDivisionId == null || subDivisionId.trim().length()==0)
//	        {
//	        	subDivisionId = "ALL";
//	        }
//	      
//	        
//	        List<Object> listData = null;
//	        List<Object> rdfListData = null;
//	        
//	        if(billBasis.equals("IDFRDF"))
//	        {
//	        	billBasis = "IDF";
//	        	 try{
//	  	    	   rdfListData = meterReaderReportsRepository.getReaderWiseMonthWiseBillCount(divisionId,subDivisionId, "RDF");
//	  	       }
//	  	        catch(Exception e) {
//	  	        	System.out.println("## Exception At Reader wise Month Wise Report :: "+e);
//	  	        	rdfListData = null;
//	  	        }
//	        }
//	        
//	        
//	       try{
//	    	   listData = meterReaderReportsRepository.getReaderWiseMonthWiseBillCount(divisionId,subDivisionId, billBasis);
//	    	   if(rdfListData != null && !rdfListData .isEmpty())
//	    	   {
//	    		   if(listData != null && !listData.isEmpty())
//	    		   {
//	    			   listData.add(rdfListData); 
//	    		   }
//	    		   else {
//	    			   listData = rdfListData;
//	    		   }
//	    		   
//	    	   }
//	       }
//	        catch(Exception e) {
//	        	System.out.println("## Exception At Reader wise Month Wise Report :: "+e);
//	        	listData = null;
//	        } 
//	        ExcelExporter excelExporter = new ExcelExporter(listData, headings, "Reader Perfoemance Report" );
//	        excelExporter.exportExcelFile(response);  
//	}

	@GetMapping("/month/ReaderWiseBillCnt")
	public  ResponseEntity<?> getMeterReaderWiseMonthWiseData(
			@RequestParam ("divisionId") String divisionId,
			@RequestParam ("subDivisionId") String subDivisionId,
			@RequestParam ("billBasis") String billBasis,			
			HttpServletResponse response) throws Exception{
		
		String headings[] = {"DIVISION","SUB DIVISION", "METER READER", "BILL MODE","BILL BASIS", "BILLED SCS"};
		
		PreparedStatement pstmt = null;
		 ResultSet rset=null;
//		 response.setContentType("application/octet-stream"); 
		 Calendar calendar = Calendar.getInstance();
		 String month = ""+(calendar.get(Calendar.MONTH)+1);
	     String year =  ""+calendar.get(Calendar.YEAR);
	     
	     if(month.length()<2)
	     {
	    	 month = "0"+month;
	     }
	     
	     String query="select "
					+ " (select name from office_master where id in (select parentoffice_id from office_master where id=bd.office_id)) division,"
					+ " (select name from office_master where id=bd.office_id) subdivision,"
					+ " bd.METER_READER_ID,"
					+ " bd.BILL_MOD"
					+ " ,bd.BILL_BASIS,count(bd.ID) billed_scno"
					+ " from ONL_OFL_BILL_DETAILS_T bd"
					+ " where BILLMONTH="+month+" and BILLYEAR="+year
					+ " and bd.RECORD_STATUS=1";
	     			if(subDivisionId!=null && subDivisionId.length()>0 ) 
	     			{
	     				query += " and BD.office_id= '100-"+subDivisionId+"' ";
	     			}
	     			else if(divisionId!=null && divisionId.length()>0 ) 
	     			{
		     			query +=" and BD.office_id in (select ID from OFFICE_MASTER where parentoffice_id= '100-"+divisionId+"') ";
		     		}
	     			query +=" group by office_id,METER_READER_ID,BILL_BASIS,BILL_MOD";
	     			
	     
//	        String headerKey = "Content-Disposition";
//	        String headerValue = "attachment; filename=ReaderPerformance_" + month+""+year + ".xlsx";
//	        response.setHeader(headerKey, headerValue);
	      
	     			Map<String, String> statusMap = new HashMap<String, String>();
	     			System.out.println(" Query :"+query);
	    			pstmt=connectionDB.getConnectionPMBDB().prepareStatement(query);
	    	 		rset= pstmt.executeQuery();
	    	 		Map<String, String> tempMap = null;
	    	 	   List<Map<String, String>> dataList= new ArrayList<Map<String, String>>();
	    			
	    		 
	    		 if(rset != null) {

	     				while(rset.next())
	     				{
	     					tempMap = new TreeMap<String, String>();
	    						tempMap.put("DIVISION",rset.getString("division"));
	    						tempMap.put("SUB DIVISION",rset.getString("subdivision"));
	    						tempMap.put("METER READER",rset.getString("METER_READER_ID"));
	    						tempMap.put("BILL MODE",rset.getString("BILL_MOD"));
	    						tempMap.put("BILL BASIS",rset.getString("BILL_BASIS"));
	    						tempMap.put("BILLED SCS",rset.getString("billed_scno"));
	    				
	    						
	     						dataList.add(tempMap);
	     				}
	     				connectionDB.close();
	     				System.out.println("Data Fetch successfully");

	    			}
	        
	       try{
	    	   ExcelReportExporter excelExporter = new ExcelReportExporter(dataList, headings,"");
				excelExporter.exportExcelFile(response);
				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
	        catch(Exception e) {
	        	System.out.println("## Exception At Reader wise Month Wise Report :: "+e);
	        	dataList = null;
	        }
		return null; 
	}
	
	@GetMapping("/getDivisionSubdivisionBillCountExcel")
	public ResponseEntity<?>  getDivisionSubdivisionBillCountExcel(
			@RequestParam String monthYear,
			@RequestParam String office,HttpServletResponse response) throws Exception
	{
		Map<String, String> statusMap = new HashMap<String, String>();
	     String query="";
	     PreparedStatement pstmt = null;
		 ResultSet rset=null;
		 
		 Connection connectionPMBDB = connectionDB.getConnectionPMBDB();
		 
		 String officeIds = DashboardDefaults.getOffices(office, connectionPMBDB);

		 
		String headings[] = {"DIVISION","SUB DIVISION", "TOTAL BILLED"};
		 //response.setContentType("application/octet-stream"); 
		 //Calendar calendar = Calendar.getInstance();
		 //String month = ""+(calendar.get(Calendar.MONTH)+1);
	     //String year =  ""+calendar.get(Calendar.YEAR);
		 String[] dt = monthYear.split("/");
		 if(dt[0].length()<2)
	     {
			 dt[0] = "0"+dt[0];
	     }
	        //String headerKey = "Content-Disposition";
	        //String headerValue = "attachment; filename=DivisionSubdivisionWiseBillCount_" + dt[0]+"_"+dt[1] + ".xlsx";
	        //response.setHeader(headerKey, headerValue);
	       
	        
		 query+=  " select A.office_id, "
			 		+ " (select name from office_master where id in (select parentoffice_id from office_master where id=A.office_id)) as Division, "
			 		+ " (select name from office_master where id =A.office_id) SUB_Division, "
			 		+ " count(A.id) as total_billed "
			 		+ " from ONL_OFL_BILL_DETAILS_T A "
			 		+ " where A.BILLMONTH="+dt[0]+" and A.billyear="+dt[1]+ " and office_id in(" + officeIds + ")"
			 		+ " group by A.office_id order by Division,SUB_Division";
			     
			        System.out.println(" Query :"+query);
					pstmt=connectionPMBDB.prepareStatement(query);
			 		rset= pstmt.executeQuery();
			 		Map<String, String> tempMap = null;
			 	   List<Map<String, String>> dataList= new ArrayList<Map<String, String>>();
					
				 
				 if(rset != null) {

		 				while(rset.next())
		 				{
		 					tempMap = new TreeMap<String, String>();
		 					
		 					
								tempMap.put("DIVISION",rset.getString("Division"));
								tempMap.put("SUB DIVISION",rset.getString("SUB_Division"));
								tempMap.put("TOTAL BILLED",rset.getString("total_billed"));
								
		 						dataList.add(tempMap);
		 				}
		 				connectionPMBDB.close();
		 				System.out.println("Data Fetch successfully");

					}
					try {
						ExcelReportExporter excelExporter = new ExcelReportExporter(dataList, headings,"");
							excelExporter.exportExcelFile(response);
							return new ResponseEntity<>(statusMap, HttpStatus.OK);
						}
						catch(Exception e) {
							dataList = null;
							e.printStackTrace();
							return new ResponseEntity<>(statusMap, HttpStatus.OK);
						}
		}
	
		@GetMapping("/getDivisionSubdivisionBillCountData")
		public ResponseEntity<?> getDivisionSubdivisionBillCountData(@RequestParam String monthYear,
				@RequestParam String office) throws Exception {

			Map<String, String> statusMap = new HashMap<String, String>();
			String query = "";
			PreparedStatement pstmt = null;
			ResultSet rset = null;

			Connection connectionPMBDB = connectionDB.getConnectionPMBDB();

			String officeIds = DashboardDefaults.getOffices(office, connectionPMBDB);

			String[] dt = monthYear.split("/");
			if (dt[0].length() < 2) {
				dt[0] = "0" + dt[0];
			}
			query += " select A.office_id, "
					+ " (select name from office_master where id in (select parentoffice_id from office_master where id=A.office_id)) as Division, "
					+ " (select name from office_master where id =A.office_id) SUB_Division, "
					+ " count(A.id) as total_billed " + " from ONL_OFL_BILL_DETAILS_T A " + " where A.BILLMONTH="
					+ dt[0] + " and A.billyear=" + dt[1] + " and office_id in(" + officeIds + ")"
					+ " group by A.office_id order by Division,SUB_Division";

			System.out.println(" Query :" + query);
			pstmt = connectionPMBDB.prepareStatement(query);
			rset = pstmt.executeQuery();
			Map<String, String> tempMap = null;
			List<Map<String, String>> dataList = new ArrayList<Map<String, String>>();

			try {
				if (rset != null) {
					while (rset.next()) {
						tempMap = new TreeMap<String, String>();

						tempMap.put("division", rset.getString("Division"));
						tempMap.put("subDivision", rset.getString("SUB_Division"));
						tempMap.put("totalBilled", rset.getString("total_billed"));

						dataList.add(tempMap);
					}
					return new ResponseEntity<>(dataList, HttpStatus.OK);
				}
				connectionPMBDB.close();
// 				System.out.println("Data Fetch successfully");
			} catch (Exception e) {
				System.out.println("## Error MB 101 : " + e);
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: Error while fetching Details : " + e.getMessage());
				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
}
