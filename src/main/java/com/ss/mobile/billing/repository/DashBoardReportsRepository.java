package com.ss.mobile.billing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.MeterReading;
import com.ss.mobile.billing.model.SubdivisionWiseReaderWiseBilledCount;
 
@Repository
public interface DashBoardReportsRepository  extends JpaRepository<MeterReading, Long> {
 
	String SUBDIVISION_WISE_READER_WISE_BILLED_COUNT = "select a.div_name, a.subdiv_name, a.reader_count, a.scs_count, a.today_billed, t.total_consumers as to_be_billed "+ 
			" from "+ 
			" ( "+ 
			" select s.div_id as div_id, s.id as subdiv_id,   "+ 
			" d.div_name, "+ 
			" s.subdiv_name,  "+ 
			" count(distinct m.fullname) as reader_count,  "+ 
			" count(c.account_no) as scs_count, "+ 
			" sum(case when  date_format(STR_TO_DATE(bl_issue_date,'%d-%m-%Y'),'%d-%m-%Y')  = date_format(sysdate(),'%d-%m-%Y') then 1 "+ 
			"      else 0 "+ 
			"      end) as today_billed  "+ 
			" from consumer_details c, bill_details b, mobile_user_details m, "+ 
			" subdivision_office s, division_office d "+ 
			" where  c.account_no = b.account_number   "+ 
			" and date_format(STR_TO_DATE(b.bl_issue_date,'%d-%m-%Y'),'%m-%Y') = date_format(sysdate(),'%m-%Y')  "+ 
			" and s.id = replace(c.office_id,'100-','')   "+ 
			" and b.user_id = m.userid   "+ 
			" and m.roleid = 5   "+ 
			" and d.id = s.div_id    "+ 
			" group by  s.div_id, s.id,d.div_name,s.subdiv_name "+ 
			" "+ 
			") a, "+ 
			" tobe_billed_details t "+ 
			" where a.div_id = t.division_id "+ 
			" and a.subdiv_id = t.subdivision_id "+ 
			" and t.month_year = date_format(sysdate(),'%m/%Y') ";
	 		 
	@Query(value=SUBDIVISION_WISE_READER_WISE_BILLED_COUNT, nativeQuery=true)
	List<Object> getSubdivisionWiseReaderWiseBilledCount();

 
  }
