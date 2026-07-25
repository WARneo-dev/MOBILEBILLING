package com.ss.mobile.billing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ss.mobile.billing.model.VendorModel;

public interface VendorRepository extends JpaRepository<VendorModel, Long> {

}
