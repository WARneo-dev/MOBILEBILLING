package com.ss.mobile.billing.reports;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.servlet.http.HttpServletResponse;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.DmsUploadModel;
import com.ss.mobile.billing.service.ConnectionDB;
import com.ss.mobile.billing.service.DmsUploadService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/readerWise")
@RequiredArgsConstructor
public class ReaderWiseBillReportController {

	private final ConnectionDB connectionDB;

//	private final FileUploadServiceController fileUploadServiceController;
	
	private final DmsUploadService dmsUploadService;

	@GetMapping("/BillDetails")
	public ResponseEntity<?> getReaderWiseBillData(@RequestParam("monthYear") String monthYear,
			@RequestParam("meterReaderId") String meterReaderId, @RequestParam("billBasis") String billBasis,
			@RequestParam("accountNo") String accountNo, HttpServletResponse response) throws Exception {

		Map<String, String> statusMap = new HashMap<String, String>();
		StringBuilder query = new StringBuilder();
		PreparedStatement pstmt = null;
		ResultSet rset = null;

		String[] dt = monthYear.split("/");
		if (dt[0].length() < 2) {
			dt[0] = "0" + dt[0];
			
		}
		query.append("SELECT ROWNUM AS SNO,A.METER_READER_ID, A.ACCOUNT_NO,B.NAME AS CONSUMER_NAME,A.BILL_BASIS,A.BILL_MOD,");
		query.append("A.BLISSUE_DT, (A.ACCOUNT_NO||'_'||(LPAD(A.BILLMONTH,2,0))||A.BILLYEAR) AS IMAGE_NAME 	");
		query.append("FROM ONL_OFL_BILL_DETAILS_T A, CONSUMER_MASTER B WHERE A.METER_READER_ID='");
		query.append(meterReaderId + "' " + " AND A.BILLMONTH=" + dt[0] + " AND A.BILLYEAR=" + dt[1] + " ");
		if(!"ALL".equals(billBasis)) {
			query.append("AND A.BILL_BASIS='" + billBasis + "' ");
		}
		query.append(" AND A.CONS_NUMBER=B.ID ");
		if (accountNo != null && !accountNo.equals("")) {
			query.append(" AND A.ACCOUNT_NO='" + accountNo + "' ");
		}

		System.out.println(" Query :" + query.toString());
		pstmt = connectionDB.getConnectionPMBDB().prepareStatement(query.toString());
		rset = pstmt.executeQuery();
		Map<String, String> tempMap = null;
		List<Map<String, String>> dataList = new ArrayList<Map<String, String>>();

		try {
			if (rset != null) {

				while (rset.next()) {
					
					tempMap = new TreeMap<String, String>();

					tempMap.put("SNo", rset.getString("SNo"));
					tempMap.put("meterReaderId", rset.getString("METER_READER_ID"));
					tempMap.put("accountNo", rset.getString("ACCOUNT_NO"));
					tempMap.put("consumerName", rset.getString("CONSUMER_NAME"));
					tempMap.put("billBasis", rset.getString("BILL_BASIS"));
					tempMap.put("billMode", rset.getString("BILL_MOD"));
					tempMap.put("blissueDate", rset.getString("blissue_dt"));
					tempMap.put("imageName", rset.getString("image_name"));
					
					
//					  String imgData =
//					  fileUploadServiceController.getMeterImage(rset.getString("image_name"),
//					  "PNG");
//					  
//					  if (imgData.contains("ERROR")) { try {
//					  
//					  String referenceNo = convertString(rset.getString("image_name"));
//					  
//					  DmsUploadModel dmsUpload = dmsUploadService.downloadDocumnet(referenceNo);
//					  byte[] docInByte = dmsUpload.getDocInByte(); byte[] encodeBase64 =
//					  Base64.encodeBytesToBytes(docInByte); imgData = new String(encodeBase64,
//					  "UTF-8");
//					  
//					  } catch (Exception e) { } }
//					  
//					  imgData = "data:image/PNG;base64," + imgData; tempMap.put("imageName",
//					  imgData);
					 
					dataList.add(tempMap);
					
				}
				return new ResponseEntity<>(dataList, HttpStatus.OK);
			}
//			connectionDB.close();
//				System.out.println("Connection Closed");
		} catch (Exception e) {
			System.out.println("## Error MB 101 : " + e);
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Details : " + e.getMessage());
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		return new ResponseEntity<>(statusMap, HttpStatus.OK);
	}
	
	
	@GetMapping("/BillDetailsByScno")
	public ResponseEntity<?> getBillDataByScno(
			@RequestParam("scno") String scno) throws Exception {

		Map<String, String> statusMap = new HashMap<String, String>();
		StringBuilder query = new StringBuilder();
		PreparedStatement pstmt = null;
		ResultSet rset = null;

		query.append("SELECT ROWNUM AS SNO,A.METER_READER_ID, A.ACCOUNT_NO,B.NAME AS CONSUMER_NAME,A.BILL_BASIS,A.BILL_MOD,");
		query.append("A.BLISSUE_DT, (A.ACCOUNT_NO||'_'||(LPAD(A.BILLMONTH,2,0))||A.BILLYEAR) AS IMAGE_NAME 	");
		query.append("FROM ONL_OFL_BILL_DETAILS_T A ");
		query.append("JOIN CONSUMER_MASTER B ON A.CONS_NUMBER=B.ID AND (B.ACCOUNT_NO='"+scno+"' OR B.SCNO='"+scno+"')");
		
		System.out.println("Query of BillDetailsByScno :" + query.toString());
		
		pstmt = connectionDB.getConnectionPMBDB().prepareStatement(query.toString());
		rset = pstmt.executeQuery();
		Map<String, String> tempMap = null;
		List<Map<String, String>> dataList = new ArrayList<Map<String, String>>();

		try {
			if (rset != null) {

				while (rset.next()) {
					
					tempMap = new TreeMap<String, String>();

					tempMap.put("SNo", rset.getString("SNo"));
					tempMap.put("meterReaderId", rset.getString("METER_READER_ID"));
					tempMap.put("accountNo", rset.getString("ACCOUNT_NO"));
					tempMap.put("consumerName", rset.getString("CONSUMER_NAME"));
					tempMap.put("billBasis", rset.getString("BILL_BASIS"));
					tempMap.put("billMode", rset.getString("BILL_MOD"));
					tempMap.put("blissueDate", rset.getString("blissue_dt"));
					tempMap.put("imageName", rset.getString("image_name"));
					
					dataList.add(tempMap);
					
				}
				return new ResponseEntity<>(dataList, HttpStatus.OK);
			}
//			connectionDB.close();
//				System.out.println("Connection Closed");
		} catch (Exception e) {
			System.out.println("## Error MB 101 : " + e);
			statusMap.put("status", "ERROR");
			statusMap.put("statusMessage", "ER01: Error while fetching Details : " + e.getMessage());
			return new ResponseEntity<>(statusMap, HttpStatus.OK);
		}
		return new ResponseEntity<>(statusMap, HttpStatus.OK);
	}
	

	@GetMapping("/downlaodBillDetailsImage")
	public ResponseEntity<?> billDetailsImagesDownlaod(@RequestParam(name = "imageName") String input) {

		String[] parts = input.split("_");

		if (parts.length != 2) {
			throw new IllegalArgumentException("Invalid input format");
		}

		String firstPart = parts[0];
		String secondPart = parts[1];
		String month = secondPart.substring(0, 2);
		String year = secondPart.substring(2);
		String referenceNo = firstPart + "@" + month + "_" + year;
		DmsUploadModel dmsUpload = new DmsUploadModel();

		try {

			dmsUpload = dmsUploadService.downloadDocumnet(referenceNo);

		} catch (Exception e) {}
		
		return ResponseEntity.ok().contentType(MediaType.parseMediaType(dmsUpload.getFileType()))
		.header(HttpHeaders.CONTENT_DISPOSITION,
				"attachment; filename=\"" + dmsUpload.getFileName()
		+"\"").body((new ByteArrayResource(dmsUpload.getDocInByte())));
	}
	

}
