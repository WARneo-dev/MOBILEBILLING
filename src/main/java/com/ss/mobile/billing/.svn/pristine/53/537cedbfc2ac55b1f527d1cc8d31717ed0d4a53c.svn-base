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

@Data
@Entity
@Table(name="payment_details") 
public class PaymentDataModal implements Serializable {

	private static final long serialVersionUID = 35586136957L;
	
	public PaymentDataModal(){
		super();
	}
 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  id;
	
	private String paymentMonth;
	private String	paymentYear;
	private String	subdivision;
	private String	catCode;
	private Double	amountPaid;
	private Integer rowStatus;
	private LocalDateTime insertDate;
	
    }
