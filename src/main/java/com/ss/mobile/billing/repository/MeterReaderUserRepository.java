package com.ss.mobile.billing.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.MeterReaderUser;
 
@Repository
public interface MeterReaderUserRepository  extends JpaRepository<MeterReaderUser, Long> {

	@Query("Select u from com.ss.mobile.billing.model.MeterReaderUser u where username=:username")
	Optional<MeterReaderUser> getDataByUsername(@Param("username")  String username);

	Optional<MeterReaderUser> findByUserCode(String userCode);
	
	@Query("Select u from com.ss.mobile.billing.model.MeterReaderUser u where username=:username and employeeId=:employeeId")
	List<MeterReaderUser> getDataByUsernameAndEmployeeId(@Param("username")  String username, @Param("employeeId") String employeeId);

	Optional<MeterReaderUser> findByUsername(String username);
	
	List<MeterReaderUser> findAllByUsernameStartingWith(String namePrefix);
	
	@Query("Select u from com.ss.mobile.billing.model.MeterReaderUser u where username=:username and userCode=:userCode")
	List<MeterReaderUser> getDataByUsernameAndUserCode(@Param("username")  String username, @Param("userCode") String userCode);

//	@Query("Select u from com.ss.mobile.billing.model.MeterReaderUser u where u.activeStatus=1 and u.roleid=:roleId")
//	List<MeterReaderUser> getReaderDataByActiveStatus(@Param("roleId")String roleId);
	
	@Query("select mud from com.ss.mobile.billing.model.MeterReaderUser mud " +
		       "join com.ss.mobile.billing.model.Registration ur on mud.registrationid = ur.registrationid " +
		       "where mud.rowStatus=1 and ur.rowStatus=1 and ur.agency = :agencyId and "
		       + "(ur.divisionId=:officeId or ur.subdivisionId=:officeId or 'ALL'=:officeId)")
		List<MeterReaderUser> getReaderDataByActiveStatus(@Param("agencyId") String agencyId,@Param("officeId") String officeId);

	@Query("Select new com.ss.mobile.billing.model.MeterReaderUser(userid, fullname, mobileNumber) from com.ss.mobile.billing.model.MeterReaderUser u"
			+ " where u.activeStatus=1"
			+ " and u.userid in"
			+" (select  r.userDetailsId from com.ss.mobile.billing.model.MeterReaderRouteModel r where r.subDivisionId= :subdivisionId and r.considerFlag = 'Y' and r.rowStatus=1) "
			)
	List<MeterReaderUser> getActiveReadersDataBySubdivision(@Param ("subdivisionId") String subdivisionId);

	/* To show the data in interface to update the password */
	@Query(value="SELECT USERID, USERNAME, FULLNAME, MOBILE_NUMBER, ROLE,'-' AS CONSIDER_FLAG,LISTAGG(SUBDIVISION, ', ') SUBDIVISION, "
			+ "SUM(BOOK_COUNT) AS BOOK_COUNT, USER_CODE, IMEI_NUMBER FROM "
			+ "( "
			+ "SELECT (A.USERID) AS USERID, USERNAME, FULLNAME, MOBILE_NUMBER, ROLE, CAST(NVL(CONSIDER_FLAG,'-') AS VARCHAR) AS CONSIDER_FLAG, "
			+ "CAST(NVL(S.SUBDIV_NAME,'-') AS VARCHAR) AS SUBDIVISION, "
			+ "COUNT(DISTINCT B.BOOK_ID) AS BOOK_COUNT, USER_CODE, IMEI_NUMBER "
			+ "FROM MOBILE_USER_DETAILS A "
			+ "LEFT JOIN METER_READER_ROUTE B ON A.USERID = B.USER_DETAILS_ID  AND B.ROW_STATUS = 1 "
			+ "LEFT JOIN SUBDIVISION_OFFICE S ON REPLACE(B.SUB_DIVISION_ID,'100-','') = S.ID "
			+ "WHERE (B.SUB_DIVISION_ID IN :subDivOfficeIds or 'ALL' IN :subDivOfficeIds ) AND A.ROW_STATUS = 1 AND A.ACTIVE_STATUS= 1 "
			+ "GROUP BY USERID, USERNAME, FULLNAME, MOBILE_NUMBER, ROLE, CONSIDER_FLAG, SUBDIV_NAME, USER_CODE, IMEI_NUMBER "
			+ ") "
			+ "GROUP BY USERID, USERNAME, FULLNAME, MOBILE_NUMBER, ROLE, USER_CODE, IMEI_NUMBER ", nativeQuery = true)
	List<Object> getAllActiveReadersData(@Param ("subDivOfficeIds") List<String> subDivOfficeIds);
	
	@Query("select mud from com.ss.mobile.billing.model.MeterReaderUser mud " +
		       "join com.ss.mobile.billing.model.Registration ur on mud.registrationid = ur.registrationid " +
		       "where mud.rowStatus=1 and ur.rowStatus=1 and (ur.divisionId=:officeId or ur.subdivisionId=:officeId or 'ALL'=:officeId)")
		List<MeterReaderUser> getReaderDataByOffice(@Param("officeId") String officeId);

 
 }
