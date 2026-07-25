package com.ss.mobile.billing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.MeterParameters;
 
@Repository
public interface MeterParametersRepository  extends JpaRepository<MeterParameters, Long> {
 
	String Meter_Parameters_Query = "Select r "+
	" from com.ss.mobile.billing.model.MeterParameters r "+
			" where accountNumber=:account_number "+
	        " and monthOf=:reading_month "+
			" and yearOf=:reading_year";
	@Query(value=Meter_Parameters_Query)
	List<MeterParameters> getMeterParameterReacord(@Param("account_number") String account_number, @Param("reading_month") int reading_month, @Param("reading_year") int reading_year );
}
