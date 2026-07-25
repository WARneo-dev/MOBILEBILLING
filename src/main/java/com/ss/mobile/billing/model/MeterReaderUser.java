package com.ss.mobile.billing.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Where;

import lombok.Data;

@Data
@Entity
@Table(name="mobile_user_details")
@Where(clause = "row_status=1")
public class MeterReaderUser implements Serializable  {
		 
 
	private static final long serialVersionUID = 1036390836165178432L;

	public MeterReaderUser(){
		super();
	}
 
	@Id
   	private Long userid;
	
	private String email;
	private String fullname;
	private String mobileNumber;
 	private String  username;
	private String  password;
	private Integer loginStatus;
	private Integer activeStatus;
	private Long registrationid;
	private String accountNumber;
	private Integer roleid;
	private Integer  rowStatus;
	private LocalDateTime insertDate;
	private LocalDateTime updateDate;
	private Long insertedBy;
	private Long updatedBy;
	private String userCode; 
	private String employeeId;
	private String imeiNumber;
	@Enumerated(EnumType.STRING)
	private Role role;
 
//	@Transient
	private String  token;
	
	private String flag;
	private String loginTime;
	private String logoutTime;
	private String accessto;
	private String uploadFlag;
	private String maxBilledUnit;
	private Integer billBasisValidation;
	private String exportBillData;
	private String dViolenceMsg;
	
	public MeterReaderUser(Long userid, String fullname, String mobileNumber) {
		this.userid = userid;
		this.fullname = fullname;
		this.mobileNumber = mobileNumber;
		
	}
}
