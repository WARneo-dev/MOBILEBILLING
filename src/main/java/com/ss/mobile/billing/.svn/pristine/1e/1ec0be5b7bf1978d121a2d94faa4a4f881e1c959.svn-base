package com.ss.mobile.billing.reports;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.controller.FileUploadServiceController;
import com.ss.mobile.billing.excel.ExcelReportExporter;
import com.ss.mobile.billing.service.ConnectionDB;
import com.ss.mobile.billing.service.DmsUploadService;


@RestController
@RequestMapping("/api/v1/billingReport")
public class BillingReportController {
	
	@Autowired
	private ConnectionDB connectionDB;
	
	
	@GetMapping("/getBillingReportExcel")
	public ResponseEntity<?> getBillingReportExcel(
			 @RequestParam("monthYear") String monthYear,
		 	@RequestParam(value="zoneId",required=false) String zoneId,
		 	@RequestParam(value="circleId",required=false) String circleId,
		 	@RequestParam(value="divisionId",required=false) String divisionId,
		 	@RequestParam(value="subdivisionId",required=false) String subdivisionId,
			HttpServletResponse response) throws Exception{
		Map<String, String> statusMap = new HashMap<String, String>();
	     String query="";
	     PreparedStatement pstmt = null;
		 ResultSet rset=null;
		 
		 String[] headings = {
				 "DIVISION",
				 "SUB_DIVISION",
				 "SCNO",
				 "BILLING_STATUS",
				 "ACCOUNT_NO",
				 "BILL_BASIS",
				 "BILL_MONTH",
				 "BILL_YEAR",
				 "METER_READER_ID",
				 "BILL_MODE",
				 "IMEI",
				 "LONGITUDE",
				 "LATITUDE",
				 "BLISSUE_DATE",
				 "DOWNLOAD_DATE",
				 "MOB_VERSION_ID",
//				 "IMAGE_APPROVED",
//				 "IMAGE_REMARK",
//				 "IMAGE_APPROVED_By"
	        };
		   	
		 String[] dt = monthYear.split("/");
		 if(dt[0].length()<2)
	     {
			 dt[0] = "0"+dt[0];
	     }
	     query+=  " select  "
	     		+ " (select name from office_master where id in (select parentoffice_id from office_master where id=BD.office_id)) Division,"
	     		+ " (select name from office_master where id =BD.office_id) SUB_Division,cm.scno,cm.billing_status,cm.account_no,bd.bill_basis,bd.billmonth,bd.billyear,bd.meter_reader_id,"
	     		+ " bd.bill_mod,bd.longitude,bd.latitude,bd.iemi,bd.blissue_dt,bd.download_date,bd.mob_version_id,bd.IMAGE_APPROVED,bd.IMAGE_REMARKS,bd.IMAGE_APPROVED_BY"
	     		+ " from ONL_OFL_bill_details_t BD,consumer_master CM where "
	     		+ " BD.record_status=1 and cm.record_status=1 "
	     		+ " and BD.cons_number=cm.id ";
	     		if(subdivisionId!=null && subdivisionId.length()>0 ) {
	     			query += " and BD.office_id='"+subdivisionId+"' ";
	     		}
	     		else if(divisionId!=null && divisionId.length()>0 ) {
	     			query +=" and BD.office_id in (select ID from OFFICE_MASTER where parentoffice_id='"+divisionId+"') ";
	     		}
	     		else if(circleId!=null && circleId.length()>0 ) {
	     			query +=" and BD.office_id in (select ID from OFFICE_MASTER where parentoffice_id in (select ID from OFFICE_MASTER where parentoffice_id='"+circleId+"')) ";
	     		}
	     		else if(zoneId!=null && zoneId.length()>0 ) {
	     			query +=" and BD.office_id in (select ID from OFFICE_MASTER where parentoffice_id in (select ID from OFFICE_MASTER where parentoffice_id in (select ID from OFFICE_MASTER where parentoffice_id='"+zoneId+"'))) ";
	     		}
	     		query+= " and BD.billmonth="+dt[0]
	     		+ " and BD.billyear="+dt[1]
	     		+ " and bd.record_status=1  ";
	     
	        System.out.println(" Query :"+query);
			pstmt=connectionDB.getConnectionPMBDB().prepareStatement(query);
	 		rset= pstmt.executeQuery();
	 		Map<String, String> tempMap = null;
	 	   List<Map<String, String>> dataList= new ArrayList<Map<String, String>>();
			
		 
		 if(rset != null) {

 				while(rset.next())
 				{
 					tempMap = new TreeMap<String, String>();
 					
						tempMap.put("DIVISION",rset.getString("Division"));
						tempMap.put("SUB_DIVISION",rset.getString("SUB_Division"));
						tempMap.put("SCNO",rset.getString("scno"));
						tempMap.put("BILLING_STATUS",rset.getString("billing_status"));
						tempMap.put("ACCOUNT_NO",rset.getString("account_no"));
						tempMap.put("BILL_BASIS",rset.getString("bill_basis"));
						tempMap.put("BILL_MONTH",rset.getString("billmonth"));
						tempMap.put("BILL_YEAR",rset.getString("billyear"));
						tempMap.put("METER_READER_ID",rset.getString("meter_reader_id"));
						tempMap.put("BILL_MODE",rset.getString("bill_mod"));
						
						tempMap.put("IMEI",rset.getString("iemi"));
 						tempMap.put("LONGITUDE",rset.getString("longitude"));
 						tempMap.put("LATITUDE",rset.getString("latitude"));
 						
 						tempMap.put("BLISSUE_DATE",rset.getString("blissue_dt"));
 						tempMap.put("DOWNLOAD_DATE",rset.getString("download_date"));
 						tempMap.put("MOB_VERSION_ID",rset.getString("mob_version_id"));
 						
// 						tempMap.put("IMAGE_APPROVED",rset.getString("IMAGE_APPROVED"));
// 						tempMap.put("IMAGE_REMARK",rset.getString("IMAGE_REMARKS"));
// 						tempMap.put("IMAGE_APPROVED_By",rset.getString("IMAGE_APPROVED_BY"));
						
 						dataList.add(tempMap);
 				}
 				connectionDB.close();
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

	
	@GetMapping("/getBillingReportMonthYear")
	public ResponseEntity<?> getBillingReportMonthYear(HttpServletResponse response)throws Exception{
		Map<String, String> statusMap = new HashMap<String, String>();
   		statusMap.put("billMonthYear","");
   		PreparedStatement pstmt = null;
   		ResultSet rset=null;
   		String query="";
   		try {
   				query   = " select distinct billmonth ,billyear, (lpad(billmonth,2,0)|| '/'|| billyear) as MONTH_YEAR "
   						+ " from ONL_OFL_BILL_DETAILS_T order by 2 desc,1 desc ";
   			
   			System.out.println(" Month Year Details Query : "+query);
   			pstmt=connectionDB.getConnectionPMBDB().prepareStatement(query);
   			rset= pstmt.executeQuery();
   			System.out.println("Data Fetch successfully");
   			List<Object> dataList = new ArrayList<Object>();
   			if(rset != null)
   			{
   				while(rset.next())
   				{
   					Map<String, String> tempMap = new HashMap<String, String>();
   					   
   					tempMap.put("billMonthYear",rset.getString("MONTH_YEAR"));
   					dataList.add(tempMap);
   				}
   				System.out.println(dataList);
   				//connectionDB.close();
   				System.out.println("Connection1 Closed successfully");
   				return new  ResponseEntity<>(dataList,HttpStatus.OK);
   			
   			}
	   
   			return new  ResponseEntity<>(statusMap,HttpStatus.OK); 
   			
   		}
   		catch (SQLException e) {
   			e.printStackTrace();
   		}
   		return new  ResponseEntity<>(statusMap,HttpStatus.OK); 

	}
	
	
	
//	@SuppressWarnings("unused")
	@GetMapping("/getBillingReportData")
	public ResponseEntity<?> getBillingReportData(
		 	@RequestParam("monthYear") String monthYear,
		 	@RequestParam(value="zoneId",required=false) String zoneId,
		 	@RequestParam(value="circleId",required=false) String circleId,
		 	@RequestParam(value="divisionId",required=false) String divisionId,
		 	@RequestParam(value="subdivisionId",required=false) String subdivisionId,
		 	
		HttpServletResponse response) throws Exception{
		String officeId="";
		
		
		Map<String, String> statusMap = new HashMap<String, String>();
		// List<Object> dataList = null; 
	     String query="";
	     PreparedStatement pstmt = null;
		 ResultSet rset=null;
	     
		 String[] dt = monthYear.split("/");
		 if(dt[0].length()<2)
	     {
			 dt[0] = "0"+dt[0];
	     }
	     query+=  " select rownum as SNo,  (cm.account_no||'_'||(lpad(BD.billmonth,2,0))||bd.billyear) as image_name, "
	     		+ " (select name from office_master where id in (select parentoffice_id from office_master where id=BD.office_id)) Division,"
	     		+ " (select name from office_master where id =BD.office_id) SUB_Division,cm.scno,cm.billing_status,cm.account_no,bd.bill_basis,bd.billmonth,bd.billyear,bd.meter_reader_id,"
	     		+ " bd.bill_mod,bd.longitude,bd.latitude,bd.iemi,bd.blissue_dt,bd.download_date,bd.mob_version_id,bd.IMAGE_APPROVED,bd.IMAGE_REMARKS,bd.IMAGE_APPROVED_BY,bd.FLAG1"
	     		+ " from ONL_OFL_bill_details_t BD,consumer_master CM where "
	     		+ " BD.record_status=1 and cm.record_status=1 "
	     		+ " and BD.cons_number=cm.id ";
	     		if(subdivisionId!=null && subdivisionId.length()>0 ) {
	     			query += " and BD.office_id='"+subdivisionId+"' ";
	     		}
	     		else if(divisionId!=null && divisionId.length()>0 ) {
	     			query +=" and BD.office_id in (select ID from OFFICE_MASTER where parentoffice_id='"+divisionId+"') ";
	     		}
	     		else if(circleId!=null && circleId.length()>0 ) {
	     			query +=" and BD.office_id in (select ID from OFFICE_MASTER where parentoffice_id in (select ID from OFFICE_MASTER where parentoffice_id='"+circleId+"')) ";
	     		}
	     		else if(zoneId!=null && zoneId.length()>0 ) {
	     			query +=" and BD.office_id in (select ID from OFFICE_MASTER where parentoffice_id in (select ID from OFFICE_MASTER where parentoffice_id in (select ID from OFFICE_MASTER where parentoffice_id='"+zoneId+"'))) ";
	     		}
	     		query+= " and BD.billmonth="+dt[0]
	     		+ " and BD.billyear="+dt[1]
	     		+ " and bd.record_status=1  ";
	     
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
 					
 						tempMap.put("SNo",rset.getString("SNo"));
 						tempMap.put("DIVISION",rset.getString("Division"));
 						tempMap.put("SUB_DIVISION",rset.getString("SUB_Division"));
 						tempMap.put("SCNO",rset.getString("scno"));
 						tempMap.put("BILLING_STATUS",rset.getString("billing_status"));
 						tempMap.put("ACCOUNT_NO",rset.getString("account_no"));
 						tempMap.put("BILL_BASIS",rset.getString("bill_basis"));
 						tempMap.put("BILL_MONTH",rset.getString("billmonth"));
 						tempMap.put("BILL_YEAR",rset.getString("billyear"));
 						tempMap.put("METER_READER_ID",rset.getString("meter_reader_id"));
 						tempMap.put("BILL_MODE",rset.getString("bill_mod"));
 						
 						tempMap.put("IMEI",rset.getString("iemi"));
 						tempMap.put("LONGITUDE",rset.getString("longitude"));
 						tempMap.put("LATITUDE",rset.getString("latitude"));
 						
 						tempMap.put("BLISSUE_DATE",rset.getString("blissue_dt"));
 						tempMap.put("DOWNLOAD_DATE",rset.getString("download_date"));
 						tempMap.put("MOB_VERSION_ID",rset.getString("mob_version_id"));
 						
 						tempMap.put("imageName", rset.getString("image_name"));
 						tempMap.put("imageApproved",rset.getString("IMAGE_APPROVED"));
 						tempMap.put("imageRemark",rset.getString("IMAGE_REMARKS"));
 						tempMap.put("imageApprovedBy",rset.getString("IMAGE_APPROVED_BY"));
 						
 						if(rset.getString("FLAG1")!= null) {
 							if(rset.getString("FLAG1").equals("U")) {
 	 							tempMap.put("flag1","true");
 	 						}
 						}
 						else
 						{
 							tempMap.put("flag1","false");
 						}
 						
 						dataList.add(tempMap);
 				}
 				
 				return new ResponseEntity<>(dataList, HttpStatus.OK);
			}
//			connectionDB.close();
//				System.out.println("Connection Closed");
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
	
	@GetMapping("/updateBillingReportData")
	public ResponseEntity<?> updateBillingReportData(
		 	@RequestParam("imageApproved") String imageApproved,
		 	@RequestParam("imageRemark") String imageRemark,
		 	@RequestParam("userName") String userName,
		 	@RequestParam("accountNo") String accountNo,
		 	@RequestParam("bilMonth") String bilMonth,
		 	@RequestParam("billYear") String billYear,
		 	
		HttpServletResponse response) throws Exception{
		
	     PreparedStatement pstmt = null;
		 Map<String, String> tempMap = new HashMap<String, String>();
		 Map<String, String> statusMap = new HashMap<String, String>();
		 
		 try {
		 pstmt=connectionDB.getConnectionPMBDB().prepareStatement("update ONL_OFL_BILL_DETAILS_T set ( FLAG1,IMAGE_APPROVED,IMAGE_REMARKS,IMAGE_APPROVED_BY)= (?,?,?,?) where ACCOUNT_NO=? and BILLMONTH=? and BILLYEAR=?");
		 
		 pstmt.setString(1,"U");
		 pstmt.setString(2,imageApproved);
		 pstmt.setString(3,imageRemark);
		 pstmt.setString(4,userName);
		 pstmt.setString(5,accountNo);
		 pstmt.setString(6,bilMonth);
		 pstmt.setString(7,billYear);
		 
		 
	 		int i= pstmt.executeUpdate();
	 		if(i==1)
	 		{
	 			System.out.println("Data Updated");
	 			tempMap.put("updateFlag","true");
	 			return new ResponseEntity<>(tempMap, HttpStatus.OK);
	 		}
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
	
	private String convertString(String input) {
		
        String[] parts = input.split("_");

        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid input format");
        }

        String firstPart = parts[0];
        String secondPart = parts[1];

        String month = secondPart.substring(0, 2);
        String year = secondPart.substring(2);

        return firstPart + "@" + month + "_" + year;
    }
	
	@GetMapping("/downloadMobileInvoiceReportDataExcel")
	public ResponseEntity<?> downloadInvoiceReportDataExcel(
			@RequestParam("monthYear") String monthYear,
		 	@RequestParam(value="divisionId",required=false) String divisionId,
		 	@RequestParam(value="officeId",required=false) String officeId,
		 	@RequestParam(value="billGroup",required=false) String billGroup,
			HttpServletResponse response) throws Exception{
		
		 String[] headings = {
				 "DIVISION",
				 "SUB_DIVISION",
				 "BILL_GROUP",
				 "TOTAL_COUNT",
				 "NET_Billed",
				 "NA_COUNT",
				 "IDF_COUNT",
				 "IDF_3MONTHS",
				 "NA_2MONTHS",
				 "NA_3MONTHS"
				 
				 };
		   	
		 String[] dt = monthYear.split("/");
		 if(dt[0].length()<2)
	     {
			 dt[0] = "0"+dt[0];
	     }
			String divisionName="";
			
			Map<String, String> statusMap = new HashMap<String, String>();
		     String query="",query1="";
		     PreparedStatement pstmt = null,pstmt1 = null;
			 ResultSet rset=null,rset1=null;

			 if(divisionId!=null && divisionId.length()>0 ) {
		  			query1 += "  SELECT  NAME   from office_master where id='100-"+divisionId+"' ";
		  			 pstmt1=connectionDB.getConnectionPMBDB().prepareStatement(query1);
		  			rset1= pstmt1.executeQuery();
		  			 
		  			 try {
		  				 if(rset1 != null) {
		  					 while(rset1.next())
		  		 				{
		  						 divisionName=rset1.getString("NAME");
		  		 				}
		  					 		
		  					}

		  			 }
		  			 catch(Exception ex) {
		  				 System.out.println("## Error MB 101 : "+ex);
		  				 statusMap.put("status", "ERROR");
		  				 statusMap.put("statusMessage", "ER01: Error while fetching Details : "+ex.getMessage());
		  				 return new ResponseEntity<>(statusMap, HttpStatus.OK);
		  			 }
		  			 

			 }
			 
			 query+="  Select DIV,SUBDIV,BILL_GRP,COUNT(DISTINCT CONS_NUM) TOT_CONS,  "
			 		+" SUM(CASE WHEN BILLED_COUNT>=1 THEN 1 ELSE 0 END) BILLED_COUNT,"
			 		+ " SUM(NA_CURRCOUNT) NA_COUNT, "
			 		+"  SUM(IDF_CURRCOUNT) IDF_COUNT,"
			 		+ " SUM(IDF_3MONTHS) IDF_3MONTHS, "
			 		+"  SUM(NA_3MONTHS) NA_3MONTHS, "
			 		+ " SUM(NA_2MONTHS) NA_2MONTHS "
			 		+"  FROM TDS_INVOICE_DATA "
			 		+"  WHERE TDS_MONTH="+dt[0]+" AND TDS_YEAR="+dt[1] ;
					 if(divisionName!=null && divisionName.length()>0 ) {
			  			query += "  AND DIV='"+divisionName+"' ";
			  		}
			 
			 		if(officeId!=null && officeId.length()>0 ) {
		     			query += " AND office_id ='100-"+officeId+"' ";
		     		}
			 		if(billGroup!=null && billGroup.length()>0 ) {
			 			int blGrp=Integer.parseInt(billGroup);
		     			query += " AND BILL_GRP="+blGrp ;
		     		}
			 		query+="  GROUP BY DIV,SUBDIV,BILL_GRP  order by DIV " ;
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
 					
						tempMap.put("DIVISION",rset.getString("DIV"));
						tempMap.put("SUB_DIVISION",rset.getString("SUBDIV"));
						tempMap.put("BILL_GROUP",rset.getString("BILL_GRP"));
						tempMap.put("TOTAL_COUNT",rset.getString("TOT_CONS"));
						tempMap.put("NET_Billed",rset.getString("BILLED_COUNT"));
						tempMap.put("NA_COUNT",rset.getString("NA_COUNT"));
						
						tempMap.put("NA_2MONTHS",rset.getString("NA_2MONTHS"));
						tempMap.put("NA_3MONTHS",rset.getString("NA_3MONTHS"));
						tempMap.put("IDF_COUNT",rset.getString("IDF_COUNT"));
						tempMap.put("IDF_3MONTHS",rset.getString("IDF_3MONTHS"));
						dataList.add(tempMap);
				}
 				connectionDB.close();
 				System.out.println("Data Fetch successfully");

			}
	      }	   
		 	catch(Exception ex) {
		 		 System.out.println("## Error MB 101 : "+ex);
				 statusMap.put("status", "ERROR");
				 statusMap.put("statusMessage", "ER01: Error while fetching Details : "+ex.getMessage());
				 return new ResponseEntity<>(statusMap, HttpStatus.OK);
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

@GetMapping("/getMobileInvoiceReportData")
	public ResponseEntity<?> getMobileInvoiceReportData(
		 	@RequestParam("monthYear") String monthYear,
		 	@RequestParam(value="divisionId",required=false) String divisionId,
		 	@RequestParam(value="officeId",required=false) String officeId,
		 	@RequestParam(value="billGroup",required=false) String billGroup,
		 	
		HttpServletResponse response) throws Exception{
		
		String divisionName="";
		
		Map<String, String> statusMap = new HashMap<String, String>();
	     String query="",query1="";
	     PreparedStatement pstmt = null,pstmt1 = null;
		 ResultSet rset=null,rset1=null;
		 
		 String[] dt = monthYear.split("/");
		 if(dt[0].length()<2)
	     {
			 dt[0] = "0"+dt[0];
	     }
		 
		 if(divisionId!=null && divisionId.length()>0 ) {
	  			query1 += "  SELECT  NAME   from office_master where id='100-"+divisionId+"' ";
	  			 pstmt1=connectionDB.getConnectionPMBDB().prepareStatement(query1);
	  			rset1= pstmt1.executeQuery();
	  			 
	  			 try {
	  				 if(rset1 != null) {
	  					 while(rset1.next())
	  		 				{
	  						 divisionName=rset1.getString("NAME");
	  		 				}
	  					 		
	  					}

	  			 }
	  			 catch(Exception ex) {
	  				 System.out.println("## Error MB 101 : "+ex);
	  				 statusMap.put("status", "ERROR");
	  				 statusMap.put("statusMessage", "ER01: Error while fetching Details : "+ex.getMessage());
	  				 return new ResponseEntity<>(statusMap, HttpStatus.OK);
	  			 }
	  			 

		 }
		
	 				 
		 query+="  Select DIV,SUBDIV,BILL_GRP,COUNT(DISTINCT CONS_NUM) TOT_CONS,  "
		 		+" SUM(CASE WHEN BILLED_COUNT>=1 THEN 1 ELSE 0 END) BILLED_COUNT,"
		 		+ " SUM(NA_CURRCOUNT) NA_COUNT, "
		 		+"  SUM(IDF_CURRCOUNT) IDF_COUNT,"
		 		+ " SUM(IDF_3MONTHS) IDF_3MONTHS, "
		 		+"  SUM(NA_3MONTHS) NA_3MONTHS, "
		 		+ " SUM(NA_2MONTHS) NA_2MONTHS "
		 		+"  FROM TDS_INVOICE_DATA "
		 		+"  WHERE TDS_MONTH="+dt[0]+" AND TDS_YEAR="+dt[1] ;
				 if(divisionName!=null && divisionName.length()>0 ) {
		  			query += "  AND DIV='"+divisionName+"' ";
		  		}
		 
		 		if(officeId!=null && officeId.length()>0 ) {
	     			query += " AND office_id ='100-"+officeId+"' ";
	     		}
		 		if(billGroup!=null && billGroup.length()>0 ) {
		 			int blGrp=Integer.parseInt(billGroup);
	     			query += " AND BILL_GRP="+blGrp ;
	     		}
		 		query+="  GROUP BY DIV,SUBDIV,BILL_GRP  order by DIV " ;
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
 					
 						tempMap.put("division",rset.getString("DIV"));
 						tempMap.put("subDivision",rset.getString("SUBDIV"));
 						tempMap.put("billGroup",rset.getString("BILL_GRP"));
 						tempMap.put("totCons",rset.getString("TOT_CONS"));
 						tempMap.put("billedCount",rset.getString("BILLED_COUNT"));
 						tempMap.put("naCount",rset.getString("NA_COUNT"));
 						tempMap.put("na3Months",rset.getString("NA_3MONTHS"));
 						tempMap.put("na2Months",rset.getString("NA_2MONTHS"));
 						tempMap.put("idfCount",rset.getString("IDF_COUNT"));
 						tempMap.put("idf3Months",rset.getString("IDF_3MONTHS"));
 						
 						dataList.add(tempMap);
 				}
 				return new ResponseEntity<>(dataList, HttpStatus.OK);
			}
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

	
}
