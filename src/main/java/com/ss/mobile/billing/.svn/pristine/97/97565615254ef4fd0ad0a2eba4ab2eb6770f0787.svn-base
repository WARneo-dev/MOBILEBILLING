package com.ss.mobile.billing.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.ss.mobile.billing.model.MeterObservationsTModel;
import com.ss.mobile.billing.repository.MeterObservationsTRepository;

import lombok.RequiredArgsConstructor;

/**
 * <p>Title: Mobile Billing</p>
 * <p>Description: This service is use to do CRUD operations in Meter_Observation_T Table</p>
 * <p>Company: Infinite Computer Solutions Ltd.</p>
 * @author Vivek S Rawat
 */


@Service
@RequiredArgsConstructor
public class MeterObservationsTServiceImpl implements MeterObservationsTService {
	
	private final MeterObservationsTRepository meterObserRepo;

	@Override
	public List<MeterObservationsTModel> findAllMeterObservations() throws Exception {
		return meterObserRepo.findAll();
	}
	
	public Page<MeterObservationsTModel> findMeterObservationsWithPagination(int offSet, int pageSize,String meterReaderId,String date) throws Exception{
		// Add your additional conditions here
	    // For example, let's say you want to retrieve only active users
	    List<MeterObservationsTModel> meterObservationsTModelList = meterObserRepo.getMtrObByOff(meterReaderId,date);

	    // Now, create a Page object using the active users list, offset, and page size
	    int fromIndex = offSet * pageSize;
	    int toIndex = Math.min(fromIndex + pageSize, meterObservationsTModelList.size());
	    List<MeterObservationsTModel> paginatedUsers = meterObservationsTModelList.subList(fromIndex, toIndex);

	    // Create a Page object from the paginated users
	    return new PageImpl<>(paginatedUsers, PageRequest.of(offSet, pageSize), meterObservationsTModelList.size());
 
		//		return meterObserRepo.findAll(PageRequest.of(offSet, pageSize));
	}
	
	public MeterObservationsTModel findMeterObservationsById(Long id) throws Exception{
		return  meterObserRepo.findById(id).orElseThrow(()->new Exception("data not found"));
	}


	@Override
	public void saveMeterObservations(MeterObservationsTModel meterObservationsTModel) throws Exception {
		meterObservationsTModel.setCreateDate(LocalDateTime.now());
		meterObserRepo.save(meterObservationsTModel);
	}
	
	@Override
	public MeterObservationsTModel updateMeterObservations(Long id) throws Exception {
		
		MeterObservationsTModel meterObservationsTModel = meterObserRepo
				.findById(id).orElseThrow(()->new Exception("data not found"));
		
		meterObservationsTModel.setUpdateDate(LocalDateTime.now());
		return meterObserRepo.save(meterObservationsTModel);
	}

	@Override
	public void deleteMeterObservations(Long id) throws Exception {
		
		MeterObservationsTModel meterObservationsTModel = meterObserRepo
				.findById(id).orElseThrow(()->new Exception("data not found"));
		
		 meterObserRepo.delete(meterObservationsTModel);
	}

}
