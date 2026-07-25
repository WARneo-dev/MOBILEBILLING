package com.ss.mobile.billing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.MeterReaderRouteModel;
import com.ss.mobile.billing.model.SubDivisionOffice;
 
@Repository
public interface MeterReaderRouteRepository  extends JpaRepository<MeterReaderRouteModel, Long> {
	
	
	 List<MeterReaderRouteModel> findByuserDetailsId(Long userDetailsId);
 
	/*@Query("Select r from com.ss.mobile.billing.model.MeterReaderRouteModel r "
			+ " where userDetailsId=:userId "
			+ " and officeId=:officeId"
	 		+ " and bookId=:bookId"
			+ " and billGroup=:groupId"			
			)
	List<MeterReaderRouteModel> getDataByReaderRoute(
			@Param("userId") String userId, 
			@Param("officeId") String officeId,
 			@Param("bookId") String bookId,
			@Param("groupId") String groupId
		 	);*/
	
	@Query("Select r from com.ss.mobile.billing.model.MeterReaderRouteModel r "
			+ " where userDetailsId=:userId "
			+ " and officeId=:officeId"
			
	 		)
	List<MeterReaderRouteModel> getDataByReaderRouteOfiiceId(
			@Param("userId") Long userId, 
			@Param("officeId") String officeId
 			);
	
	@Query(value="select distinct sub_division_id from meter_reader_route where user_details_id=:userId and sub_division_id =:subDivisionId ", nativeQuery=true)
    List<Object> getOfficeByUserId(@Param("userId") Long userId, @Param("subDivisionId") String subDivisionId);
    
    @Query(value="select cast(nvl(max(m.id),0)+1 as Decimal(30,0)) from meter_reader_route m",nativeQuery=true)
    Object getMaxMeterReaderRouteId(); 
    
    @Query(value="select sub_division_id,book_id,book_no,bill_group from meter_reader_route where user_details_id=:userId and sub_division_id =:subDivisionId ", nativeQuery=true)
    List<Object> getBooksByOfficeAndUserId(@Param("userId") Long userId, @Param("subDivisionId") String subDivisionId);

    
    String BOOKID_BY_READER = "select s from com.ss.mobile.billing.model.MeterReaderRouteModel s where s.userDetailsId = "
    		+ "(select userid  from com.ss.mobile.billing.model.MeterReaderUser r where r.username= :userName)and s.officeId= :officeId";
	
	@Query(BOOKID_BY_READER)
	List<MeterReaderRouteModel> findBookIdByReader(@Param("userName") String userName,@Param("officeId") String officeId);
    
}
