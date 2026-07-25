package com.ss.mobile.billing.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.LTMeterReading;
import com.ss.mobile.billing.model.MeterReading;
 
@Repository
public interface MeterReadingRepository  extends JpaRepository<MeterReading, Long> {
 
	@Query("Select r from com.ss.mobile.billing.model.MeterReading r where accountNumber=:account_number and monthOf=:month and yearOf=:year")
	Optional<LTMeterReading> findLatestMeterReacord(@Param("account_number") String account_number, @Param("month") int month, @Param("year") int year );
}
