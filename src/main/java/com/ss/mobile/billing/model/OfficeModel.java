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
@Table(name = "office_master")
@Data
public class OfficeModel implements Serializable {
		
	private static final long serialVersionUID = 1L;

	public OfficeModel(){
		super();
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String  id;
	
	 private String  code;
	private String  name;
	private LocalDate officetypeId;
	private String parentofficeId;
	private Integer recordStatus;
	
}
