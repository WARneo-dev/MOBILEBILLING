package com.ss.mobile.billing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.PathVariable;

import com.ss.mobile.billing.model.MeterObservationsMModel;

public interface MeterObservationsMRepository extends JpaRepository<MeterObservationsMModel, Long> {
	
	@Query("select b from com.ss.mobile.billing.model.MeterObservationsMModel b where b.displayFlag=:flag")
	List<MeterObservationsMModel> findAllByDisplayFlag(@PathVariable("flag") String flag);

}
