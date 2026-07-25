package com.ss.mobile.billing.repository;

  

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.SubDivisionOffice;
  
@Repository
public interface SubDivisionOfficeRepository  extends JpaRepository<SubDivisionOffice, Long> {
	
	String DATA_BY_QUERY = "select s from com.ss.mobile.billing.model.SubDivisionOffice s where s.divId =:divisionId";
	
	@Query(DATA_BY_QUERY)
	List<SubDivisionOffice> findDataByDivisionId(@Param("divisionId") String divisionId);
	
    String SUBDIVISIONS_BY_READER = "select s from com.ss.mobile.billing.model.SubDivisionOffice s where s.id in (select distinct replace(r.subDivisionId,'100-','')  from com.ss.mobile.billing.model.MeterReaderRouteModel r where r.userDetailsId= :readerId) ";
	
	@Query(SUBDIVISIONS_BY_READER)
	List<SubDivisionOffice> findSubdivisionsByReader(@Param("readerId") Long readerId);
	
 }
