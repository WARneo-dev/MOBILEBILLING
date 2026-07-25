package com.ss.mobile.billing.service;
 
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ss.mobile.billing.model.MeterReaderUser;
import com.ss.mobile.billing.model.Role;
import com.ss.mobile.billing.repository.MeterReaderUserRepository;
 
@Service
public class MeterReaderUserServiceImpl implements MeterReaderUserService
{
    @Autowired
    private MeterReaderUserRepository meterReaderUserRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public MeterReaderUser saveUser(MeterReaderUser user)
    {
    	passwordEncoder = new BCryptPasswordEncoder();
    	System.out.println("# Going To Save........"+user.getPassword());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        System.out.println("# Encrypted ........"+user.getPassword());
        
        user.setInsertDate(LocalDateTime.now());
        //Default role is USER.
       // user.setRole(Role.ROLE_USER);
        return meterReaderUserRepository.save(user);
    }

    @Override
    public MeterReaderUser changeRole(Role newRole, String username)
    {
    	MeterReaderUser user = meterReaderUserRepository.getDataByUsername(username).orElseThrow(() -> new RuntimeException());
        user.setRole(newRole);
        return meterReaderUserRepository.save(user);
    }

    @Override
    public MeterReaderUser getDataByUsername(String username)
    {
    	System.out.println("Find By User Name (User Service Impl ....");
    	MeterReaderUser user = meterReaderUserRepository.getDataByUsername(username).orElse(null);
        return user;
    }

    @Override
    public MeterReaderUser deleteUser(Long userId)
    {
    	MeterReaderUser meterReaderUser = meterReaderUserRepository.findById(userId).orElseThrow(() -> new RuntimeException());
        meterReaderUserRepository.delete(meterReaderUser);
        return meterReaderUser;
    }

    @Override
    public List<MeterReaderUser> findAllUsers()
    {
        return meterReaderUserRepository.findAll();
    }
    
	public Page<MeterReaderUser> findMeterReadersWithPagination(int offSet, int pageSize,String officeId) throws Exception{
		// Add your additional conditions here
	    // For example, let's say you want to retrieve only active users
	    List<MeterReaderUser> meterReaderUserList = meterReaderUserRepository.getReaderDataByOffice(officeId);

	    // Now, create a Page object using the active users list, offset, and page size
	    int fromIndex = offSet * pageSize;
	    int toIndex = Math.min(fromIndex + pageSize, meterReaderUserList.size());
	    List<MeterReaderUser> paginatedUsers = meterReaderUserList.subList(fromIndex, toIndex);

	    // Create a Page object from the paginated users
	    return new PageImpl<>(paginatedUsers, PageRequest.of(offSet, pageSize), meterReaderUserList.size());
 
//		return meterReaderUserRepository.findAll(PageRequest.of(offSet, pageSize));
	}
	
	public List<MeterReaderUser> findAllByUsernameStartingWith(String namePrefix) throws Exception{
		return meterReaderUserRepository.findAllByUsernameStartingWith(namePrefix);
	}

	@Override
	public Optional<MeterReaderUser> findByUsername(String username) {
		// TODO Auto-generated method stub
		return meterReaderUserRepository.findByUsername(username);
	}

	@Override
	public List<MeterReaderUser> getDataByUsernameAndEmployeeId(String username, String employeeId) {
		return meterReaderUserRepository.getDataByUsernameAndEmployeeId(username, employeeId);
	}
}
