package com.ss.mobile.billing.repository;

import java.util.List;
import java.util.Map;

public interface NativeQueryRepository{
	
	public List<Object> getDataByNativeQuery(String nativeQuery) throws Exception;
	
	public List<Map<String, Object>> getDataWithHeaderByNativeQuery(String nativeQuery) throws Exception;


}
