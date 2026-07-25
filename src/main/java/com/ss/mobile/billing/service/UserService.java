package com.ss.mobile.billing.service;

import java.util.List;
import java.util.Optional;

import com.ss.mobile.billing.model.Role;
import com.ss.mobile.billing.model.User;

/**
 * @author Satyanarayana.N
 * @date 2020-04-11
 * @time 11:40
 */
public interface UserService
{
    User saveUser(User user);

    User changeRole(Role newRole, String username);

    Optional<User> findByUsername(String username);

    User deleteUser(Long userId);

    List<User> findAllUsers();

	Optional<User> getDataByUsername(String username);
	
	List<User> getDataByUsernameAndUserCode(String username, String userCode);
	
}
