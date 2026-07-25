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
@Table(name = "division_office")
@Data
public class DivisionOffice implements Serializable {
		
	private static final long serialVersionUID = 1L;

	public DivisionOffice(){
		super();
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  id;
	private String divCode;
	private String divName;
	private Integer rowStatus;
	private LocalDateTime insertDate;
}
