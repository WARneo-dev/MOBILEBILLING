package com.ss.mobile.billing.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.ss.mobile.billing.model.ConsMrMtrTModel;
import com.ss.mobile.billing.model.MeterObservationsTModel;
import com.ss.mobile.billing.repository.ConsMrMtrTRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ConsMrMtrTServiceImpl implements ConsMrMtrTService{
	
	private final ConsMrMtrTRepo consMrMtrTRepo;
	
	@Override
	public List<ConsMrMtrTModel> getAllConsMrMtr() throws Exception {
		return consMrMtrTRepo.findAll();
	}
	
	public Page<ConsMrMtrTModel> findConsMrMtrWithPagination(int offSet, int pageSize,String meterReaderId,String date) throws Exception{
		// Add your additional conditions here
	    // For example, let's say you want to retrieve only active users
	    List<ConsMrMtrTModel> consMrMtrTModelList = consMrMtrTRepo.getConsMrMtrByOff(meterReaderId,date);

	    // Now, create a Page object using the active users list, offset, and page size
	    int fromIndex = offSet * pageSize;
	    int toIndex = Math.min(fromIndex + pageSize, consMrMtrTModelList.size());
	    List<ConsMrMtrTModel> paginatedUsers = consMrMtrTModelList.subList(fromIndex, toIndex);

	    // Create a Page object from the paginated users
	    return new PageImpl<>(paginatedUsers, PageRequest.of(offSet, pageSize), consMrMtrTModelList.size());

		//		return consMrMtrTRepo.findAll(PageRequest.of(offSet, pageSize));
	}
	
	@Override
	public ConsMrMtrTModel getConsMrMtrById(Long id) throws Exception {
		return consMrMtrTRepo.findById(id).orElseThrow(()-> new Exception("Details not found"));
	}

	@Override
	public void saveConsMrMtr(ConsMrMtrTModel consMrMtrTModel) throws Exception {
		
		consMrMtrTModel.setCreateDate(LocalDateTime.now());
		consMrMtrTRepo.save(consMrMtrTModel);
	}

	@Override
	public ConsMrMtrTModel updateConsMrMtr(Long id) throws Exception {
		
		ConsMrMtrTModel consMrMtrTModel = consMrMtrTRepo
				.findById(id).orElseThrow(()->new Exception("data not found"));
		
		consMrMtrTModel.setUpdateDate(LocalDateTime.now());
		
		return consMrMtrTRepo.save(consMrMtrTModel);
	}

	@Override
	public void deleteConsMrMtr(Long id) throws Exception {
		
		ConsMrMtrTModel consMrMtrTModel = consMrMtrTRepo
				.findById(id).orElseThrow(()->new Exception("data not found"));
		
		consMrMtrTModel.setUpdateDate(LocalDateTime.now());
		consMrMtrTModel.setRecordStatus(0);
		
		consMrMtrTRepo.save(consMrMtrTModel);
	}
}
