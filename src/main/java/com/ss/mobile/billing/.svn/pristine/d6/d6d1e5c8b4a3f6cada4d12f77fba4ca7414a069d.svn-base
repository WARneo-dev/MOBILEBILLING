package com.ss.mobile.billing.controller;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.excel.ExcelExporter;
import com.ss.mobile.billing.model.BillDetailsResponse;
import com.ss.mobile.billing.repository.BillDetailsDataRepository;
import com.ss.mobile.billing.service.ConnectionDB;

@RestController
@RequestMapping("/api/v1/billReports")
public class BillingReportsController {
	
	@Autowired
	private ConnectionDB connectionDB;
 
 	@Autowired
	private BillDetailsDataRepository billDetailsDataRepository;
 	
	@GetMapping("/readerWise/billDetails")
	public ResponseEntity<?> getDaywiseBillCount(@RequestParam("monthYear") String monthYear,
			@RequestParam("userId") String userId,
			@RequestParam("billBasis") String billBasis,
			@RequestParam("accountNumber") String accountNumber
			)
	{ 
 		Map<String, String> statusMap = new HashMap<String, String>();
	 	
		List<BillDetailsResponse> billDetailsList = null;
		try{
			if(accountNumber != null && accountNumber.trim().length()>9)
			{
				monthYear = "ALL";
				userId = "";
				billBasis = "ALL";
			}
			else {
				accountNumber = "ALL";
			}
			billDetailsList = billDetailsDataRepository.getReaderWiseBillDetailsList(monthYear, userId, billBasis, accountNumber);
			  if(billDetailsList != null && !billDetailsList.isEmpty())
			 {
				return new ResponseEntity<>(billDetailsList, HttpStatus.OK);
			 }
			 else {
					statusMap.put("status", "ERROR");
					statusMap.put("statusMessage", "ER01: Required Details Not Found");
					return new ResponseEntity<>(statusMap, HttpStatus.OK);
			 }
		}
		catch(Exception e) {
			System.out.println("## Error MB 101 : "+e);
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Details : "+e.getMessage());
	 		return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		
	}
	
	@GetMapping("/ReaderWiseBillCount")
	public void getMeterReaderWiseMonthWiseData(
			@RequestParam("MonthYear") String monthYear,
			HttpServletResponse response) throws IOException{
		
		String headings[] = {"DIVISION","SUB_DIVISION","USERNAME","FULLNAME", "MOBILE_NUMBER", "TOTAL_Bill_count"};
		 response.setContentType("application/octet-stream"); 
		 /*Calendar calendar = Calendar.getInstance();
		 String month = ""+(calendar.get(Calendar.MONTH)+1);
	     String year =  ""+calendar.get(Calendar.YEAR);
	     
	     if(month.length()<2)
	     {
	    	 month = "0"+month;
	     }*/
	     String[] dt = monthYear.split("/");
		 if(dt[0].length()<2)
	     {
			 dt[0] = "0"+dt[0];
	     }
	     
	        String headerKey = "Content-Disposition";
	        String headerValue = "attachment; filename=ReaderWiseBillCount_" + dt[0]+""+dt[1] + ".xlsx";
	        response.setHeader(headerKey, headerValue);
	        /*if(divisionId == null || divisionId.trim().length()==0)
	        {
	        	divisionId = "ALL";
	        }
	        if(subDivisionId == null || subDivisionId.trim().length()==0)
	        {
	        	subDivisionId = "ALL";
	        }*/
	      
	        
	        List<Object> listData = null;
	        List<Object> rdfListData = null;
	        
	        //if(billBasis.equals("IDFRDF"))
	        //{
	        	//billBasis = "IDF";
	        	 try{
	  	    	   //rdfListData = billDetailsDataRepository.getReaderWiseMonthWiseBillCount(divisionId,subDivisionId,meterReaderId, "RDF",dt[0], dt[1]);
	  	    	 listData = billDetailsDataRepository.getReaderWiseMonthWiseBillCount(dt[0], dt[1]);

	        	 }
	  	        catch(Exception e) {
	  	        	System.out.println("## Exception At Reader wise Month Wise Report :: "+e);
	  	        	rdfListData = null;
	  	        }
	        //}
	        
	        
	       /*try{
	    	   String[] dt = monthYear.split("/");
	    	   listData = billDetailsDataRepository.getReaderWiseMonthWiseBillCount(divisionId,subDivisionId,meterReaderId, billBasis,dt[0], dt[1]);
	    	   if(rdfListData != null && !rdfListData .isEmpty())
	    	   {
	    		   if(listData != null && !listData.isEmpty())
	    		   {
	    			   listData.add(rdfListData); 
	    		   }
	    		   else {
	    			   listData = rdfListData;
	    		   }
	    		   
	    	   }
	       }
	        catch(Exception e) {
	        	System.out.println("## Exception At Reader wise Month Wise Report :: "+e);
	        	listData = null;
	        }*/ 
	        ExcelExporter excelExporter = new ExcelExporter(listData, headings, "Reader Perfoemance Report" );
	        excelExporter.exportExcelFile(response);  
	}

	@GetMapping("/ReaderWiseBillCount1")
	public ResponseEntity<?> getMeterReaderWiseMonthWiseData1(
			@RequestParam("MonthYear") String monthYear,
			HttpServletResponse response) throws IOException{
		
		Map<String, String> statusMap = new HashMap<String, String>();
		 String[] dt = monthYear.split("/");
		 if(dt[0].length()<2)
	     {
			 dt[0] = "0"+dt[0];
	     }
		 
		 List<Object> billCount = null; 
		 JSONObject jsonObjLinkData = null;
	     List<JSONObject>   finalDataObj = new ArrayList<JSONObject>();
		 try
		 {
			 //String[] dt = billmonthYear.split("/");
			 try 
			 {
				 billCount = billDetailsDataRepository.getReaderWiseMonthWiseBillCount(dt[0], dt[1]);
			 }
			 catch(Exception e) {
	  	        	System.out.println("## Exception At Reader wise Month Wise Report :: "+e);
	  	        	billCount = null;
	  	        }
			 
	         if(billCount!=null && !billCount.isEmpty()) 
	         {
	        	 jsonObjLinkData= new JSONObject();
	        	 for(int i=0;i<billCount.size();i++) 
	        	 {
	   			  	JSONObject data1= new JSONObject();
	   			  	Object obj[] = (Object[]) billCount.get(i);
	   			  	data1.put("DIVISION",obj[0]!=null?obj[0]:"" );
	   			  	data1.put("Sub_division",obj[1]!=null?obj[1]:"" );
	   			  	data1.put("USERNAME",obj[2]!=null?obj[2]:"" );
	   			  	data1.put("FULLNAME",obj[3]!=null?obj[3]:"" );
	   			  	data1.put("MOBILE_NUMBER",obj[4]!=null?obj[4]:"" );
	   			  	data1.put("TOTAL_Bill_count",obj[5]!=null?obj[5]:"" );
	   			  	finalDataObj.add(i, data1);
	   			 }
	        	 return new ResponseEntity<>(finalDataObj.toString(), HttpStatus.OK);
	         }
	         else
	         {
	        	 	statusMap.put("status", "ERROR");
					statusMap.put("statusMessage", "ER01: Required Details Not Found");
					return new ResponseEntity<>(statusMap, HttpStatus.OK);
	         }
		 }
		 catch(Exception e) 
	     {
			 System.out.println("## Error MB 101 : "+e);
			 statusMap.put("status", "ERROR");
			 statusMap.put("statusMessage", "ER01: Error while fetching Details : "+e.getMessage());
			 return new ResponseEntity<>(statusMap, HttpStatus.OK);
		 } 
	}

	@GetMapping("/billMonths/readerWise1")
	public ResponseEntity<?> getBillMonths()
	{
		
	 	Map<String, String> statusMap = new HashMap<String, String>();
	 	List<Object> dataList = null;
		PreparedStatement pstmt = null;
		ResultSet rset = null;
		try {

			String query = " SELECT DISTINCT BILLMONTH,BILLYEAR,LPAD(BILLMONTH,2,0) || '/'|| BILLYEAR AS MONTH_YEAR "
					+ "FROM ONL_OFL_BILL_DETAILS_T "
					+ "ORDER BY 2 DESC,1 DESC ";
			
			System.out.println(" BILLING BILLED COUNT QUERY : " + query);
			pstmt = connectionDB.getConnectionPMBDB().prepareStatement(query);
			rset = pstmt.executeQuery();
			System.out.println("Data Fetch successfully");
		   dataList=	new ArrayList<Object>();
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
