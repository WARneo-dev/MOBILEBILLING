package com.ss.mobile.billing.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.BillDetailsResponse;
import com.ss.mobile.billing.model.LTMeterReading;
import com.ss.mobile.billing.model.MeterReaderMeterReading;
 
@Repository
public interface MeterReaderMeterReadingRepository  extends JpaRepository<MeterReaderMeterReading, Long> {
 
	@Query("Select r from com.ss.mobile.billing.model.MeterReaderMeterReading r where accountNumber=:account_number and monthOf=:month and yearOf=:year")
	Optional<LTMeterReading> findLatestMeterReacord(@Param("account_number") String account_number, @Param("month") int month, @Param("year") int year );

//	Optional<LTMeterReading> findLatestMeterReacord(@Param("account_number") String account_number, @Param("month") int month, @Param("year") int year );

	String location_query = " select new com.ss.mobile.billing.model.BillDetailsResponse(id,"
			+ " consumerName, accountNumber, scno, billNumber, billUnits,blIssueDate, categoryCode, billAmount, "
			+ " longitude, latitude, billBasis, insertDate) "
			+ " from com.ss.mobile.billing.model.BillDetailsResponse bd "
			+ " where bd.monthYear =  DATE_FORMAT(sysdate(), '%m/%Y') "
			+ " and bd.userId= :userId "
			+" and bd.blIssueDate= :billDate "
			+" order by insertDate ";
	@Query(location_query)
	List<BillDetailsResponse> getLocationDetailsByMeterReader(@Param("userId") Long userId, @Param("billDate") String billDate);

	

}
