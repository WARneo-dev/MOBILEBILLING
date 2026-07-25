package com.ss.mobile.billing.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.User;

@Repository
public interface UserRepository  extends JpaRepository<User, Long> {

	@Query("Select u from com.ss.mobile.billing.model.User u where username=:username")
	Optional<User> getDataByUsername(@Param("username")  String username);

	Optional<User> findByUserCode(String userCode);
	
	@Query("Select u from com.ss.mobile.billing.model.User u where username=:username and userCode=:userCode")
	List<User> getDataByUsernameAndUserCode(@Param("username")  String username, @Param("userCode") String userCode);

	Optional<User> findByUsername(String username);

 
}
