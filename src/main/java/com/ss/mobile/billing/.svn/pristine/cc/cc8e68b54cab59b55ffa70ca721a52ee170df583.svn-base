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
@Table(name = "designation_master")
@Data
public class DesignationModel implements Serializable {
		
	private static final long serialVersionUID = 1L;

	public DesignationModel(){
		super();
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String  id;
//	private String name;
	private String shortName;
//	private Integer recordStatus;
	
}
