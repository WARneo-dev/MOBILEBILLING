package com.ss.mobile.billing.repository;

  

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.ss.mobile.billing.model.ScreenAccessModal;
  
@Repository
public interface ScreenAccessRepository  extends JpaRepository<ScreenAccessModal, Long> {
	
	String DATA_BY_QUERY = "select s from com.ss.mobile.billing.model.ScreenAccessModal s where s.desigId =:desigId";
	
	@Query(DATA_BY_QUERY)
	List<ScreenAccessModal> findDataByDesigId(@Param("desigId") String desigId);
	
	
	String ofcQuery = "  SELECT MAX(ID) as ID from MOBILEBILLING_SCREEN_ACCESS  " ;
	@Query(value=ofcQuery, nativeQuery=true)
	List<Object> getTableID();

	
	
	
  // public List<Object> getDataByNativeQuery(String nativeQuery) throws Exception;
 }
