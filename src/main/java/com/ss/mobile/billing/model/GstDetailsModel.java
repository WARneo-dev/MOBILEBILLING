package com.ss.mobile.billing.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GstDetailsModel {
	private String gstin;
	private String legalName;
	private String constitution;
	private String registrationDate;
	private String status;
	private String taxPayerType;
	private String centerJurisdiction;
	private String stateJurisdiction;
	private String cancellationDate;
	private String[] natureBusinessActivities;
	
	private String statusInfo;
	private String statusMsg;
}
