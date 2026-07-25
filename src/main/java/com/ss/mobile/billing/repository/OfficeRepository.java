package com.ss.mobile.billing.repository;

 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.ss.mobile.billing.model.OfficeModel;
  
@Repository
public interface OfficeRepository  extends JpaRepository<OfficeModel, Long> {
	
	String ZoneQuery = " select * from OFFICE_MASTER where officetype_id='100-400' ";

	@Query(value=ZoneQuery, nativeQuery=true)
	List<Object> getZone();
	

	String circleQuery = " select * from OFFICE_MASTER where parentoffice_id= :zoneId ";

	@Query(value=circleQuery, nativeQuery=true)
	List<Object> getCircle(@PathVariable("zoneId") String zoneId);


	String divQuery = " select * from OFFICE_MASTER where parentoffice_id= :circleId ";

	 @Query(value=divQuery, nativeQuery=true)
	List<Object> getDivision(@PathVariable("circleId") String circleId);

	
	String subdivQuery = " select * from OFFICE_MASTER where parentoffice_id= :divId ";

	@Query(value=subdivQuery, nativeQuery=true)
	List<Object> getSubDiv(@PathVariable("circleId") String divId);
 
	String ofcQuery = " SELECT "
			+ " (SELECT ID FROM OFFICE_MASTER where OFFICETYPE_ID = '100-400' AND RECORD_STATUS=1 START WITH ID = O.ID CONNECT BY PRIOR PARENTOFFICE_ID = ID) AS ZONE_ID,"
			+ " (SELECT NAME FROM OFFICE_MASTER where OFFICETYPE_ID = '100-400' AND RECORD_STATUS=1 START WITH ID = O.ID CONNECT BY PRIOR PARENTOFFICE_ID = ID) AS ZONE,"
			+ " (SELECT ID FROM OFFICE_MASTER where OFFICETYPE_ID = '100-401' AND RECORD_STATUS=1 START WITH ID = O.ID CONNECT BY PRIOR PARENTOFFICE_ID = ID) AS CIRCLE_ID,"
			+ " (SELECT NAME FROM OFFICE_MASTER where OFFICETYPE_ID = '100-401' AND RECORD_STATUS=1 START WITH ID = O.ID CONNECT BY PRIOR PARENTOFFICE_ID = ID) AS CIRCLE,"
			+ " (SELECT ID FROM OFFICE_MASTER WHERE OFFICETYPE_ID = '100-402' AND RECORD_STATUS=1 START WITH ID = O.ID CONNECT BY PRIOR PARENTOFFICE_ID = ID) AS DIVISION_ID,"
			+ " (SELECT NAME FROM OFFICE_MASTER WHERE OFFICETYPE_ID = '100-402' AND RECORD_STATUS=1 START WITH ID = O.ID CONNECT BY PRIOR PARENTOFFICE_ID = ID) AS DIVISION,"
			+ " O.ID AS SUB_DIV_ID,"
			+ " O.NAME AS SUB_DIV_NAME"
			+ " FROM OFFICE_MASTER O"
			+ " WHERE ID = :officeId"
			+ " AND RECORD_STATUS = 1" ;
			

	@Query(value=ofcQuery, nativeQuery=true)
	List<Object> getOffice(@PathVariable("officeId") String officeId);
	
	
}
	
	