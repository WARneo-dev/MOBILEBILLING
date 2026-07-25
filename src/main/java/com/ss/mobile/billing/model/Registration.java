package com.ss.mobile.billing.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;

import org.hibernate.annotations.Where;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
import lombok.NonNull;

@Data
@Entity
@Table(name="user_registration")
@Where(clause = "ROW_STATUS=1")
public class Registration implements Serializable {

 	private static final long serialVersionUID = 3877298450831764307L;

 	public Registration(){
 		super();
 	}
 	
	 @Id
	 private Long registrationid;

	 @NonNull
	 @NotBlank
	 @NotEmpty
	 private String username;
    
	 @NonNull
	 @NotBlank
	 @NotEmpty
	 private String firstname;
    
	 private String middlename;
    
     @NonNull
	 @NotBlank
	 @NotEmpty
	 private String lastname;
     
     @NonNull
	 @NotBlank
	 @NotEmpty
     private String password;

     @NonNull
	 @NotBlank
	 @NotEmpty
     private String email;

     @NonNull
	 @NotBlank
	 @NotEmpty
	 private String mobileNumber;
    
     @NonNull
	 @NotBlank
	 @NotEmpty
     private String address1;
     private String address2;
     private String address3;
     private String landmark;

     private String city;
     private String district;
     private String state;
     private String employeeCode;

     private LocalDate dateOfBirth;
     
     private Integer rowStatus;
     private LocalDateTime insertDate;
     private LocalDateTime updateDate;
     private Long insertedBy;
     private Long updatedBy;
     private Integer registrationStatus;
     private Integer roleid;
     private String token;
     private String bankName;
     private String ifscCode;
     private String bankAccountNumber;
     private String adharDocumentId;
     private String photoImageId;
     private String uanNumber;
     private String panNumber;  
     private String divisionId;
     private String subdivisionId;
     private String agency;
     private String source;
     private String imeiNumber;
     
     @Transient
     private String dateOfBirth1;
  }
