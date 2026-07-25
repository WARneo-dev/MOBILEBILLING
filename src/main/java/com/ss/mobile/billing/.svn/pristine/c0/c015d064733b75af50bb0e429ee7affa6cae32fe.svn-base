package com.ss.mobile.billing.repository;

 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.BillDetailsResponse;
import com.ss.mobile.billing.model.MeterParameters;
  
@Repository
public interface MeterReaderReportsRepository  extends JpaRepository<BillDetailsResponse, Long> {
  
	String READER_WISE_MONTH_WISE_COUNT = " select  d.div_name,s.subdiv_name, m.fullname, m.mobile_number,b.bill_basis,  count(0) as scs_count" + 
			" from consumer_details c, bill_details b, mobile_user_details m,  subdivision_office s, division_office d" + 
			" where " + 
			" c.account_no = b.account_number " + 
			" and date_format(STR_TO_DATE(b.bl_issue_date,'%d-%m-%Y'),'%m-%Y') = date_format(sysdate(),'%m-%Y')" + 
			" and s.id = replace(c.office_id,'100-','') " + 
			" and b.user_id = m.userid " + 
			" and m.roleid = 5 " + 
			" and d.id = s.div_id "+
 			" and (b.bill_basis in( :billBasis) or 'ALL' in ( :billBasis) ) "+
			" and (s.id = :subDivisionId or 'ALL' = :subDivisionId) "+
			" and (d.id = :divisionId or 'ALL' = :divisionId) "+
			" group by  d.div_name,s.subdiv_name, m.fullname, m.mobile_number,b.bill_basis";
		 
	@Query(value=READER_WISE_MONTH_WISE_COUNT, nativeQuery=true)
	List<Object> getReaderWiseMonthWiseBillCount(@Param("divisionId") String divisionId,@Param("subDivisionId") String subDivisionId,@Param("billBasis") String billBasis );

 
	String READER_IN_SUBDIVISION = 	"select u.userid, u.fullname,mobile_number  " + 
			"from mobile_user_details u " + 
			"where u.userid in ( " + 
			"select  user_details_id from meter_reader_route rt" + 
			"where  rt.sub_division_id= :subDivisionId " + 
			"and rt.consider_flag='Y' " + 
			"and  rt.row_status=1 " + 
			" )" + 
			"and u.row_status=1 " + 
			"and u.roleid = 5" + 
			"order by fullname" ;
			    
	@Query(value=READER_IN_SUBDIVISION, nativeQuery=true)
	List<Object> getReadersBySubdivision(@Param("subDivisionId") String subDivisionId);
	
	String SUBDIVISION_WISE_BILL_COUNT = "select DIVISION,Sub_division,sum(TOTAL_Bill_count) TOTAL_Bill_count  "
			+ "from  "
			+ "( "
			+ "    select "
			+ "    (select name from office_master where id in (select parentoffice_id from office_master where id=OFFICE_IDD)) DIVISION, "
			+ "    (select name from office_master where id=OFFICE_IDD) Sub_division, "
			+ "    (select USERNAME from MOBILE_USER_DETAILS where USERID=USER_DETAILS_IDD) USERNAME, "
			+ "    (select FULLNAME from MOBILE_USER_DETAILS where USERID=USER_DETAILS_IDD) FULLNAME, "
			+ "    (select MOBILE_NUMBER from MOBILE_USER_DETAILS where USERID=USER_DETAILS_IDD) MOBILE_NUMBER, "
			+ "    (select count(bd.id) from BILL_DETAILS_T BD,consumer_master cm where cm.ID=bd.CONS_NUM and "
			+ "     cm.OFFICE_ID=OFFICE_IDD and  bd.BILLMONTH= :billMonth and bd.BILLYEAR = :billYear and BILL_TYPE='Comp_MOB' and bd.RECORD_STATUS=1 and USER_ID=USER_DETAILS_IDD) TOTAL_Bill_count "
			+ "    from ( "
			+ "    select OFFICE_ID as OFFICE_IDD,USER_DETAILS_ID as USER_DETAILS_IDD,count(1) BOOK_no   "
			+ "        from "
			+ "     METER_READER_ROUTE where row_status=1  "
			+ "    group by OFFICE_ID,USER_DETAILS_ID) "
			+ ") "
			+ "group by DIVISION,Sub_division "
			+ "order by 1 ";
	@Query(value = SUBDIVISION_WISE_BILL_COUNT, nativeQuery = true)
	List<Object> getDivisionSubdivisionBillCount(@Param("billMonth") String billMonth, @Param("billYear") String billYear);
}
