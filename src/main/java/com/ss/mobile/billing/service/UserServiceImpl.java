package com.ss.mobile.billing.service;
 
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ss.mobile.billing.model.Role;
import com.ss.mobile.billing.model.User;
import com.ss.mobile.billing.repository.UserRepository;
 
@Service
public class UserServiceImpl implements UserService
{
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public User saveUser(User user)
    {
    	passwordEncoder = new BCryptPasswordEncoder();
    	System.out.println("# Going To Save........"+user.getPassword());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        System.out.println("# Encrypted ........"+user.getPassword());
        
        user.setInsertDate(LocalDateTime.now());
        //Default role is USER.
       // user.setRole(Role.ROLE_USER);
        return userRepository.save(user);
    }

    @Override
    public User changeRole(Role newRole, String username)
    {
        User user = userRepository.getDataByUsername(username).orElseThrow(() -> new RuntimeException());
        user.setRole(newRole);
        return userRepository.save(user);
    }

    @Override
    public Optional<User> getDataByUsername(String username)
    {
    	System.out.println("FInd By User Name (User Service Impl) ....");
    	User user = userRepository.getDataByUsername(username).orElse(null);
        return null;
    }

    @Override
    public User deleteUser(Long userId)
    {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException());
        userRepository.delete(user);
        return user;
    }

    @Override
    public List<User> findAllUsers()
    {
        return userRepository.findAll();
    }

	@Override
	public Optional<User> findByUsername(String username) {
		// TODO Auto-generated method stub
		return userRepository.findByUsername(username);
	}

	@Override
	public List<User> getDataByUsernameAndUserCode(String username, String userCode) {
		return userRepository.getDataByUsernameAndUserCode(username, userCode);
	}
}
