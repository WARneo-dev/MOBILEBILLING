package com.ss.mobile.billing.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class MeterStatusServiceImpl implements MeterStatusService {

	Map<String, String> meter_status_map = new HashMap<String, String>();
	
	@Override
	public String getMeterStatusIdByCode(String code){
		String id = null;
		meter_status_map.put("MU",	"100-1");
		meter_status_map.put("IDF",	"100-2");
		meter_status_map.put("RDF",	"100-3");
		meter_status_map.put("ADF",	"100-4");
		meter_status_map.put("NA",	"100-5");
		meter_status_map.put("NR",	"100-6");
		meter_status_map.put("UDC",	"100-10");
		meter_status_map.put("MC",	"100-11");
		meter_status_map.put("DO",	"100-30");
		
		try{
			id = meter_status_map.get(code);
		}
		catch(Exception e) {
			id = null;
		}
		return id;
	}
}
