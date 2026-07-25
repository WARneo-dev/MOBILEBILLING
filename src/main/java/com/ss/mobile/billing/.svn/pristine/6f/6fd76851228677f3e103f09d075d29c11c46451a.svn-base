package com.ss.mobile.billing.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.ResponseData;
import com.ss.mobile.billing.repository.NativeQueryRepository;
import com.ss.mobile.billing.service.TDSImagesToDMSServerService;

@RestController
@RequestMapping("/api/v1/TDSImagesToDMSServer/")
public class TDSImagesToDMSServerController {

	@Autowired
	private NativeQueryRepository nativeQueryRepository;

	@Autowired
	private TDSImagesToDMSServerService tDSImagesToDMSServerService;

	@GetMapping("{month}/{year}")
	public ResponseEntity<?> uploadData(@PathVariable int month, @PathVariable int year) {

		String nativeQuery = "SELECT * FROM TDS_IMAGES_T WHERE IMAGE_MONTH=" + month + " AND IMAGE_YEAR=" + year;

		try {

			List<Map<String, Object>> queryForList = nativeQueryRepository.getDataWithHeaderByNativeQuery(nativeQuery);

			if (queryForList.isEmpty()) {
				
				throw new Exception("Data not present in db");
			} else {
				
				try {

					tDSImagesToDMSServerService.saveImageListToDMS(queryForList,month,year);

				} catch (Exception e) {}

			}

			return ResponseEntity.ok(new ResponseData("success", "document upload successfully"));

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.ok(new ResponseData("ERROR", e.getMessage()));
		}

	}

}
