package com.ss.mobile.billing.repository;

  

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.ss.mobile.billing.model.ConsumerDataFromLocal; 
  
@Repository
public interface ConsumerMasterDataLocalRepository  extends JpaRepository<ConsumerDataFromLocal, Long> {
 
/*	String CONSUMER_QUERY = " select c from com.ss.mobile.billing.model.ConsumerDataFromLocal c "
			+ " where (accountNumber = :accountNumber or 'ALL' = :accountNumber)"
			+ " and (instr(c.meter_no, :mtrNo) > 0 or 'ALL' = :mtrNo )  "
			+ " and (substring(service_number,4) = :scNo or 'ALL'= :scNo) "
		 	+ " and consumerType=:consumerType "
		 	+ " and billingStatus in ('L','F','N','D') "
			+ " and c.officeId in (select m.subDivisionId from com.ss.mobile.billing.model.MeterReaderRouteModel m where m.userDetailsId = :readerOfficeId and m.considerFlag='Y' and m.rowStatus=1 ) " ;
	 
	@Query(value=CONSUMER_QUERY)
	ConsumerDataFromLocal getDataByAccountNumberTypeAndReader(@Param("accountNumber") String accountNumber, @Param("consumerType") String consumerType, @Param("readerOfficeId") Long readerOfficeId, @Param("mtrNo") String mtrNo, @Param("scNo") String scNo);
*/
	
	String CONSUMER_QUERY_BY_ACCOUNT_NO = " select c from com.ss.mobile.billing.model.ConsumerDataFromLocal c "
			+ " where (accountNumber = :accountNumber or 'ALL' = :accountNumber)"
		   	+ " and consumerType=:consumerType "
		 	+ " and billingStatus in ('L','F','N','D') "
			+ " and c.officeId in (select m.subDivisionId from com.ss.mobile.billing.model.MeterReaderRouteModel m where m.userDetailsId = :readerOfficeId and m.considerFlag='Y' and m.rowStatus=1 ) " ;
	 
	@Query(value=CONSUMER_QUERY_BY_ACCOUNT_NO)
	ConsumerDataFromLocal getDataByAccountNumberTypeAndReaderNew(@Param("accountNumber") String accountNumber, @Param("consumerType") String consumerType, @Param("readerOfficeId") String readerOfficeId);

	
	String CONSUMER_QUERY_BY_SERVICE_NUMBER = " select c from com.ss.mobile.billing.model.ConsumerDataFromLocal c "
			+ " where "
 			+ " (substring(serviceNumber,4) = :scNo or 'ALL'= :scNo) "
		 	+ " and consumerType=:consumerType "
		 	+ " and billingStatus in ('L','F','N','D') "
			+ " and c.officeId in (select distinct m.subDivisionId from com.ss.mobile.billing.model.MeterReaderRouteModel m where m.userDetailsId = :readerOfficeId and m.considerFlag='Y' and m.rowStatus=1 ) " ;
	 
	@Query(value=CONSUMER_QUERY_BY_SERVICE_NUMBER)
	ConsumerDataFromLocal getDataByServiceNumberTypeAndReader( @Param("scNo") String scNo,  @Param("consumerType") String consumerType, @Param("readerOfficeId") String readerOfficeId);


	
	String CONSUMER_QUERY_METER_NUMBER = " select c from com.ss.mobile.billing.model.ConsumerDataFromLocal c "
			+ " where  "
			+ "  c.officeId in (select distinct m.subDivisionId from com.ss.mobile.billing.model.MeterReaderRouteModel m where m.userDetailsId = :readerOfficeId and m.considerFlag='Y' and m.rowStatus=1 ) " 
	  		+ " and (instr(c.meterNo, :mtrNo) > 0 or 'ALL' = :mtrNo )  "
	 	 	+ " and consumerType=:consumerType "
		 	+ " and billingStatus in ('L','F','N','D') ";
		
	@Query(value=CONSUMER_QUERY_METER_NUMBER)
	ConsumerDataFromLocal getDataByMeterNumberTypeAndReader( @Param("mtrNo") String mtrNo, @Param("consumerType") String consumerType, @Param("readerOfficeId") String readerOfficeId);

	
	String CONSUMER_QUERY_BY_ACCNO = " select c from com.ss.mobile.billing.model.ConsumerDataFromLocal c "
			+ " where accountNumber=:accountNumber ";
			 
	@Query(value=CONSUMER_QUERY_BY_ACCNO)
	ConsumerDataFromLocal getDataByAccountNumberForUpdate(@Param("accountNumber") String accountNumber);

}
