package com.ss.mobile.billing.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Where;

import lombok.Data;



@Entity
@Table(name = "book_grp_data")
@Where(clause = "row_Status=1")
@Data
public class BookGroupDataModel implements Serializable {
		
	private static final long serialVersionUID = 1L;

	public BookGroupDataModel(){
		super();
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  id;
	private String subdivisionId;
	private String bookId;
	private String bookCode;
	private String groupNumber;
	private Integer rowStatus;
	private LocalDateTime insertDate;
	private LocalDateTime updateDate;
}
