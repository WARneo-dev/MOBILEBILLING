package com.ss.mobile.billing.model;

import lombok.Data;

@Data
public class SubdivisionWiseReaderWiseBilledCount {

  	private String divName;
	private String subdivName;
	private String readerCount;
	private String billedScsCount;
	private String todayBilled;
	private String totalScs;
}
