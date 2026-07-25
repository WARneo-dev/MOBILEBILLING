package com.ss.mobile.billing.model;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;



@Entity
@Table(name = "consumer_details")
@Data
public class ConsumerMasterData implements Serializable {
		
	private static final long serialVersionUID = 1L;

	public ConsumerMasterData(){
		super();
	}
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  id;
	
	private String name;
	private String billingStatus; 
	private String scno;
	private String accountNo; 
	private String consId;
	private String officeId;
    private String areaCode;
    private String category;
    private String groupId;

}
