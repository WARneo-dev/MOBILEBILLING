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
@Table(name = "MOBILEBILLING_SCREEN_ACCESS")
@Data
public class ScreenAccessModal implements Serializable {
	private static final long serialVersionUID = 595787857830L;
		
	public ScreenAccessModal(){
		super();
	}
	
	@Id 
	private Long id;
	
	private String desigId;
	private String dashbordFlag;
	private String reportFlag;
	private String registrationFlag;
	private String routecreationFlag;
	private String mapFlag;
	private String createdBy;
	private LocalDateTime createDate;
	private String updatedBy;
	private LocalDateTime updateDate;
	private Integer recordStatus;
	
	
	
	
//	private Integer rowStatus;
//	private LocalDateTime insertDate;
	
//	 public String toString() {
//	        String build = "[(ID:" + this.getId() + "), (desig_id:"
//	                + this.getDesigId() + "),(createdby:" + this.getCreatedBy()+
//	               "), (status: "
//	                + this.getRecordStatus() + ")]";
//	        System.out.println(build);
//	        return build;
//	    }

	
	}
