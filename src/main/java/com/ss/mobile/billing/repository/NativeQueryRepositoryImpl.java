package com.ss.mobile.billing.repository;

import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NativeQueryRepositoryImpl implements NativeQueryRepository {
	
	@PersistenceContext
    private EntityManager entityManager;
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	 
		@SuppressWarnings("unchecked")
	 	@Transactional(readOnly = true)
	    public List<Object> getDataByNativeQuery(String nativeQuery) throws Exception {
	    	List<Object>  list =  entityManager.createNativeQuery(nativeQuery).getResultList();
	         return list;
	    }
		
		@Transactional
		public List<Map<String, Object>> getDataWithHeaderByNativeQuery(String nativeQuery) throws Exception {
	         return jdbcTemplate.queryForList(nativeQuery);
	    }

}
