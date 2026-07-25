package com.ss.mobile.billing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.PaymentDataModal;
 
@Repository
public interface PaymentDataRepository  extends JpaRepository<PaymentDataModal, Long> {
 
	
      
	String PAYMENT_ABSTRACT_QUERY = "select concat(lpad(payment_month,2,'0'),'/',payment_year) as monthYear, sum(amount_paid) as amount" + 
			"  from  payment_details " + 
			"  group by concat(lpad(payment_month,2,'0'),'/',payment_year);    ";
	@Query(value=PAYMENT_ABSTRACT_QUERY, nativeQuery=true)
	List<Object> getDataByGivenDate();
}
