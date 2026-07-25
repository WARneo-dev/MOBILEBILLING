package com.ss.mobile.billing.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.ss.mobile.billing.model.MeterObservationsTModel;

public interface MeterObservationsTService {

	public List<MeterObservationsTModel> findAllMeterObservations() throws Exception;
	
	public Page<MeterObservationsTModel> findMeterObservationsWithPagination(int offSet, int pageSize,String meterReaderId,String date) throws Exception;

	public MeterObservationsTModel findMeterObservationsById(Long id) throws Exception;
	
	public void saveMeterObservations(MeterObservationsTModel meterObservationsTModel) throws Exception;

	public MeterObservationsTModel updateMeterObservations(Long id) throws Exception;

	public void deleteMeterObservations(Long id) throws Exception;

}
