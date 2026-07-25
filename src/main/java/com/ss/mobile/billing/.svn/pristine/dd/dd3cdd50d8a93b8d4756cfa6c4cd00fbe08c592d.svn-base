package com.ss.mobile.billing.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.ss.mobile.billing.model.ConsMrMtrTModel;
import com.ss.mobile.billing.model.MeterReaderUser;
import com.ss.mobile.billing.model.Role;
import com.ss.mobile.billing.model.User;

/**
 * @author Satyanarayana.N
 * @date 2020-04-11
 * @time 11:40
 */
public interface MeterReaderUserService
{
	MeterReaderUser saveUser(MeterReaderUser meterReaderUser);

    MeterReaderUser changeRole(Role newRole, String username);

    Optional<MeterReaderUser> findByUsername(String username);

    MeterReaderUser deleteUser(Long userId);

    List<MeterReaderUser> findAllUsers();
    
	Page<MeterReaderUser> findMeterReadersWithPagination(int offSet, int pageSize,String officeId) throws Exception;
	
	List<MeterReaderUser> findAllByUsernameStartingWith(String namePrefix) throws Exception;

	MeterReaderUser getDataByUsername(String username);
	
	List<MeterReaderUser> getDataByUsernameAndEmployeeId(String username, String employeeId);
	
}
