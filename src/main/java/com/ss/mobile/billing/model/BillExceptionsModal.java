package com.ss.mobile.billing.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;



@Entity
@Table(name = "bill_exceptions")
@Data
public class BillExceptionsModal implements Serializable {
		
	private static final long serialVersionUID = 1L;

	public BillExceptionsModal(){
		super();
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  id;
	private String accountNumber;
	private String billDate;
 	private LocalDateTime insertDate;
}
