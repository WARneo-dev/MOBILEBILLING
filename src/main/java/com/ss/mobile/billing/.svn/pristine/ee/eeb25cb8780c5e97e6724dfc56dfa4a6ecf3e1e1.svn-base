package com.ss.mobile.billing.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.ss.mobile.billing.model.ConsMrMtrTModel;

public interface ConsMrMtrTService {
	
	public List<ConsMrMtrTModel> getAllConsMrMtr() throws Exception;
	
	public Page<ConsMrMtrTModel> findConsMrMtrWithPagination(int offSet, int pageSize,String meterReaderId,String date) throws Exception;
	
	public ConsMrMtrTModel getConsMrMtrById(Long id) throws Exception;

	public void saveConsMrMtr(ConsMrMtrTModel consMrMtrTModel) throws Exception;

	public ConsMrMtrTModel updateConsMrMtr(Long id) throws Exception;

	public void deleteConsMrMtr(Long id) throws Exception;

}
