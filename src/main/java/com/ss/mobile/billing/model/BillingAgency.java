package com.ss.mobile.billing.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;



@Entity
@Table(name = "billing_agency")
@Data
public class BillingAgency implements Serializable {
		
	private static final long serialVersionUID = 1L;

	public BillingAgency(){
		super();
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  id;

	private String agencyName;
	private String  gstin;
	private String  location;
	private LocalDate establishedOn;
	private String address1;
	private String address2;
	private String address3;
	private String contactNumber;
	private Integer rowStatus;
	private LocalDateTime insertDate;
}
