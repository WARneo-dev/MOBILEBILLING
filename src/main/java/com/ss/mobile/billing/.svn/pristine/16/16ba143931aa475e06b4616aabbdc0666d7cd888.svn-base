package com.ss.mobile.billing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.DmsUploadModel;

/**
 * <h1> Infinite Computer Solutions </h1>
 * @author Vivek S Rawat
 * @since April 26, 2023
 */

@Repository
public interface DmsUploadRepository extends JpaRepository<DmsUploadModel,Integer> {
	
	@Query("select o from com.ss.mobile.billing.model.DmsUploadModel o where o.referenceNumber = :referenceNumber")
	DmsUploadModel getByReferenceNumber(@Param("referenceNumber") String referenceNumber );

}

