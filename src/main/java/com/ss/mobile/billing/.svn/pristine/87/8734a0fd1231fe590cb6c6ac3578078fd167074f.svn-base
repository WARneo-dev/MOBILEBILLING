package com.ss.mobile.billing.repository;

 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.ss.mobile.billing.model.DesignationModel;
import com.ss.mobile.billing.model.OfficeModel;
  
@Repository
public interface DesignationRepository  extends JpaRepository<DesignationModel, Long> {
	
	String Query = " select ID ,SHORT_NAME from designation_master where RECORD_STATUS=1 ";

	@Query(value=Query, nativeQuery=true)
	List<DesignationModel> getDesignationData();
	
//	public List<DesignationModel> getDataByNativeQuery(String nativeQuery) throws Exception;

	
    }
