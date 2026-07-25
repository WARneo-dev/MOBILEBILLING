package com.ss.mobile.billing.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Where;

import lombok.Data;

@Data
@Entity
@Table(name="meter_reader_route")
@Where(clause = "ROW_STATUS=1")
public class MeterReaderRouteModel implements Serializable {
	
	private static final long serialVersionUID = 595787857830L;
	 
	@Id 
	private Long id;
	private Long   userDetailsId;
	private String divisionId;
	private String subDivisionId;
	private String officeId;
	private String bookId;
	private String categoryId;
	private String billGroup;
	private Integer rowStatus=1;
	private LocalDateTime insertDate;
	private Integer monthOf;
	private Integer yearOf;
	private String considerFlag;
	private String bookNo;
	
	@Transient
	private String[] bookIds;
		
 }
