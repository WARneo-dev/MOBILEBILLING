package com.ss.mobile.billing.reports;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.DmsUploadModel;
import com.ss.mobile.billing.model.SubDivisionOffice;
import com.ss.mobile.billing.repository.MeterReaderUserRepository;
import com.ss.mobile.billing.repository.SubDivisionOfficeRepository;
import com.ss.mobile.billing.service.DmsUploadService;

import lombok.RequiredArgsConstructor;
import net.iharder.Base64;


@RestController
@RequestMapping("/api/v1/meterReaderData")
@RequiredArgsConstructor
public class UserListReportController {
   
	 	private final MeterReaderUserRepository meterReaderUserRepository;
	 		 	
	 	private final DmsUploadService dmsUploadService;
	 	
	 	private final SubDivisionOfficeRepository subDivisionOfficeRepository;
	
	 @GetMapping("/activeList")
	 	public ResponseEntity<?> getMeterReaderData(@RequestParam("selectedDate") String selectedDate,
	 			@RequestParam String divOfficeId,@RequestParam String desig)
		{ 
		 	Map<String, String> statusMap = new HashMap<String, String>();
		 	String base64DataString;
		 	
			List<Object> dataList = null;
			List<String> subdivisions = new ArrayList<>();
			Map<String, String> meterReaderUserMap = new HashMap<String, String>();
			List<Map> meterReaderUserList = new ArrayList<Map>();
			try{
				subdivisions = getsubDivOfficeIds(divOfficeId,desig);
				
				dataList =  meterReaderUserRepository.getAllActiveReadersData(subdivisions);
				if(dataList != null && !dataList.isEmpty())
				 {
					String fileName="";
					
					for(int i=0;i<dataList.size();i++)
				    {
						base64DataString="";
						meterReaderUserMap = new HashMap<String, String>();
						Object obj[]=(Object[]) dataList.get(i);
						String imgCode = obj[8]!=null?obj[8].toString():"";
						imgCode=imgCode + '_'+selectedDate;
				        
				        meterReaderUserMap.put("userid", obj[0]!=null?obj[0].toString():"");
				        meterReaderUserMap.put("userName", obj[1]!=null?obj[1].toString():"");
				        meterReaderUserMap.put("fullName", obj[2]!=null?obj[2].toString():"");
				        meterReaderUserMap.put("mobileNumber", obj[3]!=null?obj[3].toString():"");
				        meterReaderUserMap.put("role", obj[4]!=null?obj[4].toString():"");
//				        meterReaderUserMap.put("considerFlag", obj[5]!=null?obj[5].toString():"");
				        meterReaderUserMap.put("subdivision", obj[6]!=null?obj[6].toString():"");
				        meterReaderUserMap.put("bookCount", obj[7]!=null?obj[7].toString():"");
						meterReaderUserMap.put("userCode", obj[8]!=null?obj[8].toString():"");
						
						try {
							DmsUploadModel dmsUpload = dmsUploadService.downloadDocumnet(imgCode);

							fileName = dmsUpload.getFileName();
							if (fileName != null) {
								String[] fn = fileName.split("_");
								if (fn.length > 1) {
									fileName = fn[1].substring(0, fn[1].indexOf('.'));
									fileName = selectedDate + "_" + fileName;
								} else {
									fileName = selectedDate;
								}

								byte[] imageBytes = dmsUpload.getDocInByte();
								byte[] encodeBase64 = Base64.encodeBytesToBytes(imageBytes);
								base64DataString = new String(encodeBase64, "UTF-8");

								base64DataString = "data:image/PNG;base64," + base64DataString;
								meterReaderUserMap.put("imageByteCode", base64DataString);
							} else {
								meterReaderUserMap.put("imageByteCode", "");
							}

//							JSONObject jsonObject = new JSONObject(response.getBody());
//							imgStatus=jsonObject.get("status").toString();
							
							meterReaderUserMap.put("imageName", fileName);
							
							meterReaderUserList.add(meterReaderUserMap);
							
						} catch (Exception e) {
							System.out.println("## Error : " + e);
						}
						
				     }
					  return new ResponseEntity<>(meterReaderUserList, HttpStatus.OK);
				 }
				 else {
						statusMap.put("status", "ERROR");
						statusMap.put("statusMessage", "ER01: Reader Data Not Available");
					
					 return new ResponseEntity<>(statusMap, HttpStatus.OK);
				 }
			}
			catch(Exception e) {
				System.out.println("## Error : "+e);
				statusMap.put("status", "ERROR");
				statusMap.put("statusMessage", "ER01: Error while fetching Meter Reader Details");		 
				return new ResponseEntity<>(statusMap, HttpStatus.OK);
			}
			
		}
	 
		public List<String> getsubDivOfficeIds(String divOfficeId, String desig) {
			
			List<String> subdivisions  = new ArrayList<>();
			
			if("EE-DIST".equals(desig)) {
				
				divOfficeId = divOfficeId.replace("100-","");
				List<SubDivisionOffice> findDataByDivisionId = subDivisionOfficeRepository.findDataByDivisionId(divOfficeId);
				
				subdivisions = findDataByDivisionId.stream()
				.map(subDivisionOffice-> "100-"+subDivisionOffice.getId().toString())
				.collect(Collectors.toList());
				
			}else {
				subdivisions.add(divOfficeId);
			}
			
			return subdivisions;
		}

	
}
