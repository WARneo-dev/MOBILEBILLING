package com.ss.mobile.billing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ss.mobile.billing.model.RoleModel;

public interface RoleRepository extends JpaRepository<RoleModel, Long> {
	
}
