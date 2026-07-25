package com.ss.mobile.billing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ss.mobile.billing.model.ConsMrMtrTModel;

public interface ConsMrMtrTRepo extends JpaRepository<ConsMrMtrTModel, Long> {

	@Query("select mot from com.ss.mobile.billing.model.ConsMrMtrTModel mot "
			+ "where mot.mtrReaderId=:meterUserId and to_char(mot.createDate,'MM/YYYY')=:date and mot.recordStatus=1")
	List<ConsMrMtrTModel> getConsMrMtrByOff(@Param("meterUserId") String meterUserId, @Param("date") String date);

}
