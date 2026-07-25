package com.ss.mobile.billing.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.repository.MeterReaderRouteRepository;

@CrossOrigin(origins = "*")
@RestController
public class MeterReaderBookDetailsController {
		  
	 	@Autowired
		private MeterReaderRouteRepository meterReaderRouteRepository;
	 	
	 	
		@PostMapping("/api/v1/meterReader/getBooksDetails")
		public ResponseEntity<?> getBokkDetails(@RequestParam("userId") Long userId,
				@RequestParam("officeId") String officeId)
		{ 
			
			System.out.println("# Request service for meter Reader book details");	 		
			Map<String, String> statusMap = new HashMap<String, String>();	 	
			List<Object> bookDeatilsList = null;
			JSONArray jsonBookDetailsData = null;
			
				try{	
					bookDeatilsList = meterReaderRouteRepository.getBooksByOfficeAndUserId(userId, officeId);
					
					if (bookDeatilsList!=null && !bookDeatilsList.isEmpty() && bookDeatilsList.size()>0) 
			        {	
						 jsonBookDetailsData= new JSONArray();
						
						for(int i=0;i<bookDeatilsList.size();i++) {
							   JSONObject bookData= new JSONObject();   
							   Object obj[] = (Object[]) bookDeatilsList.get(i);
							   bookData.put("officeId",obj[0]!=null?obj[0]:"" );
							   bookData.put("bookId",obj[1]!=null?obj[1]:"" );
							   bookData.put("bookNo",obj[2]!=null?obj[2]:"" );
							   bookData.put("billGrp",obj[3]!=null?obj[3]:"" );
							   jsonBookDetailsData.put(bookData);
						   }
						
			        } else {
			            statusMap.put("status", "ERROR");
		   				statusMap.put("statusmsg", "NO DATA FOR THIS REQUESTTYPE, PLEASE SEND VALID REQUEST DETAILAS.");
		   				return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
			        }
					
					if(jsonBookDetailsData!=null&& jsonBookDetailsData.length()>0){
						JSONObject BookDataJSON = new JSONObject();
				    	BookDataJSON.put("book_data", jsonBookDetailsData);		
				    	return new ResponseEntity<>(BookDataJSON.toString(),HttpStatus.OK);	
				    }else{
				    	statusMap.put("status", "ERROR");
		   				statusMap.put("statusmsg", "NO DATA FOR THIS REQUESTTYPE, PLEASE SEND VALID REQUEST DETAILAS.");
		   				return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);
				    }						  
					
				}catch (Exception e) {
					 System.out.println("## Error While calling..: "+e);
	 	         	 statusMap.put("status", "ERROR");
					 statusMap.put("statusmsg", "E01 : "+e.getMessage());
					 return new ResponseEntity<>(statusMap,HttpStatus.EXPECTATION_FAILED);             
				}
		}

}
