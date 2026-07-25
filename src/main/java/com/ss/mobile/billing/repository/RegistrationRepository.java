package com.ss.mobile.billing.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.Registration;
 
@Repository
public interface RegistrationRepository  extends JpaRepository<Registration, Long> {

	Optional<Registration> findByUsername(String username); 
	Optional<Registration> findByEmployeeCode(String employeeCode);
}
