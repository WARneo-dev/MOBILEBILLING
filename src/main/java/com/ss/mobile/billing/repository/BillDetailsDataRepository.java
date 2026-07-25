package com.ss.mobile.billing.repository;

 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.ss.mobile.billing.model.BillDetailsResponse; 
  
@Repository
public interface BillDetailsDataRepository  extends JpaRepository<BillDetailsResponse, Long> {
 
	String DAY_WISE_COUNT = " select bill_basis, count(0) as CNT  "
			+ " from bill_details_t b "
			+ " where trunc(blissue_dt) = trunc(sysdate) "
			+ " and b.record_status = 1"
			+ " and ID like '36%'  "
			+ " group by bill_basis";
	 
	@Query(value=DAY_WISE_COUNT, nativeQuery=true)
	List<Object> getDayWiseBillCount();
	

	String MONTH_WISE_COUNT = " select bill_basis, count(0) as CNT  "
			+ " from bill_details_t b "
			+ " where to_char(blissue_dt,'MM-RRRR') = :monthYear "
			+ " and b.record_status = 1"
			+ " and ID like '36%'  "
			+ " group by bill_basis ";

	@Query(value=MONTH_WISE_COUNT, nativeQuery=true)
	List<Object> getMonthWiseBillCount(@PathVariable("monthYear") String monthYear);

	                                                            
	String READER_WISE_LIST = "select " +
			" new com.ss.mobile.billing.model.BillDetailsResponse (accountNumber,consumerName,meterNumber,billNumber,billBasis,billUnits,billAmount,currReadingKwh,currReadingKvah,imageName, monthYear, longitude, latitude) " + 
			" from com.ss.mobile.billing.model.BillDetailsResponse " +
			" where (monthYear= :monthYear or 'ALL'= :monthYear) " + 
			" and (userId= :userId or 0=:userId) "+
			" and (bill_basis= :billBasis or 'ALL' = :billBasis) "+
			" and (account_number= :accountNumber  or scno=:accountNumber or 'ALL'=:accountNumber) ";
	
	@Query(value=READER_WISE_LIST)
	List<BillDetailsResponse> getReaderWiseBillDetailsList(@Param("monthYear") String monthYear, @Param("userId") String userId, @Param("billBasis") String billBasis, @Param("accountNumber") String accountNumber);
	
	String READER_WISE_MONTH_WISE_COUNT = "(select"
			+ " (select name from office_master where id in (select parentoffice_id from office_master where id=OFFICE_IDD)) DIVISION,"
			+ " (select name from office_master where id=OFFICE_IDD) Sub_division,"
			+ " (select USERNAME from MOBILE_USER_DETAILS where USERID=USER_DETAILS_IDD) USERNAME,"
			+ " (select FULLNAME from MOBILE_USER_DETAILS where USERID=USER_DETAILS_IDD) FULLNAME,"
			+ " (select MOBILE_NUMBER from MOBILE_USER_DETAILS where USERID=USER_DETAILS_IDD) MOBILE_NUMBER,"
			+ " (select count(bd.id) from BILL_DETAILS_T BD,consumer_master cm where cm.ID=bd.CONS_NUM and cm.OFFICE_ID=OFFICE_IDD and  bd.BILLMONTH=:billMonth and bd.BILLYEAR=:billYear and BILL_TYPE='Comp_MOB' and  "
			+ " bd.RECORD_STATUS=1 and USER_ID=USER_DETAILS_IDD) TOTAL_Bill_count from (select OFFICE_ID as OFFICE_IDD,USER_DETAILS_ID as USER_DETAILS_IDD,count(*) BOOK_no"
			+ " from METER_READER_ROUTE where row_status=1 group by OFFICE_ID,USER_DETAILS_ID))";
		 
	
	//List<Object> getReaderWiseMonthWiseBillCount(@Param("divisionId") String divisionId, @Param("subDivisionId") String subDivisionId, @Param("meterReaderId") String meterReaderId,@Param("billBasis") String billBasis,@Param("billMonth") String billMonth, @Param("billYear") String billYear );
	@Query(value=READER_WISE_MONTH_WISE_COUNT, nativeQuery=true)
	List<Object> getReaderWiseMonthWiseBillCount(@Param("billMonth") String billMonth, @Param("billYear") String billYear);
	
	/*String BILL_MONTHS_BY_READER = "select distinct month_year " + 
			" from bill_details where user_id=:userId " + 
			" order by concat(substring(month_year,4),substring(month_year,1,2)) desc limit 2";*/
	String BILL_MONTHS_BY_READER = "select distinct month_year " + 
			" from bill_details where user_id=:userId " + 
			" order by 1 desc";
	@Query(value = BILL_MONTHS_BY_READER, nativeQuery = true)
	List<Object> getBillMonthsByReader(@Param("userId") long userId);
	
	/*String BILL_MONTHS = "select distinct month_year " + 
			" from bill_details " + 
			" order by 1 desc";*/
	String BILL_MONTHS = "select distinct (Lpad(BILLMONTH,2,0) || '/' || BILLYEAR) as monthYear, BILLYEAR,BILLMONTH " + 
			" from BILL_DETAILS_T " + 
			" order by BILLYEAR desc,BILLMONTH desc";
	@Query(value = BILL_MONTHS, nativeQuery = true)
	List<Object> getBillMonths();
	
	
	String BILLBASIS_READER_MONTH_YEAR = "select  bill_basis, count(account_number) as scs " + 
			" from bill_details where month_year= :monthYear and user_id= :userId and row_status=1 " + 
			" group by bill_basis";
	@Query(value = BILLBASIS_READER_MONTH_YEAR, nativeQuery = true)
	List<Object> getBillBasisByReaderAndMonthYear(@Param("monthYear") String monthYear, @Param("userId") long userId);
	

	String BILL_YEAR_MONTH_QUERY = "select billmonth_year from "
			+ "( "
			+ "  select distinct  billyear||LPAD(billmonth,2,'0') as billmonth_year "
			+ "  from bill_details_t bill "
			+ "  where billyear||LPAD(billmonth,2,'0') > :yearmonth "
			+ "    and bill_type = 'Comp_MOB' "
			+ "    and record_status=1 "
			+ ") "
			+ "order by billmonth_year desc "; 
	
	@Query(value = BILL_YEAR_MONTH_QUERY, nativeQuery=true)
    List<Object> getLastThreeBillMonthsOfMobileBilling(@Param("yearmonth") String yearmonth);
	
   }
