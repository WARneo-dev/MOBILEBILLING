package com.ss.mobile.billing.repository;

 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.ConsumerMasterData;
  
@Repository
public interface ConsumerMasterDataRepository  extends JpaRepository<ConsumerMasterData, Long> {
 /*
	String Total_Meter_Query = "select count(1) from com.ss.mobile.billing.model.MeterReading m where m.monthOf=:reading_month and yearOf=:reading_year ";
			 
	@Query(value=Total_Meter_Query)
	List<MeterParameters> getTotalMeterRecodsCount(@Param("reading_month") int reading_month, @Param("reading_year") int reading_year );

	String Defective_Meter_Query = "select count(1) from com.ss.mobile.billing.model.MeterReading m where m.monthOf=:reading_month and yearOf=:reading_year  and meterStatus in (3,4,6) ";
	 
	@Query(value=Defective_Meter_Query)
	List<MeterParameters> getDefectiveMeterRecodsCount(@Param("reading_month") int reading_month, @Param("reading_year") int reading_year );

	
	String NANR_Meter_Query = "select count(1) from com.ss.mobile.billing.model.MeterReading m where m.monthOf=11 and yearOf=2020 and meterStatus in (2)";
	 
	@Query(value=NANR_Meter_Query)
	List<MeterParameters> getNANRMeterRecodsCount(@Param("reading_month") int reading_month, @Param("reading_year") int reading_year );

*/
		
	String Total_Meter_Query = "select c from com.ss.mobile.billing.model.ConsumerMasterData c where accountNo=:accountNumber ";
	 
	@Query(value=Total_Meter_Query)
	List<ConsumerMasterData> getDataByAccountNumber(@Param("accountNumber") String accountNumber );

	
  }
