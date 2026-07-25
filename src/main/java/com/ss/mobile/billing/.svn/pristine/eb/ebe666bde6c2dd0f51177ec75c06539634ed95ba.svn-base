package com.ss.mobile.billing.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ss.mobile.billing.model.EasNppDataModal;
import com.ss.mobile.billing.model.MeterParameters;
 
@Repository
public interface NPPDataRepository  extends JpaRepository<EasNppDataModal, Long> {
 
	
      
	String NPP_Query = "Select  feeder_code, " + 
			"	 	 feeder_type, " + 
			"		 no_of_power_failure as no_of_power_failure, " + 
			"		 duration_of_power_failure as duration_of_power_failure, " + 
			"		 minimum_voltage as minimum_voltage, " + 
			"		 max_current as max_current, " + 
			"		 input_energy_kwh  as input_energy_kwh, " + 
			"		 expot_energy_kwh  as expot_energy_kwh, " + 
		 	"		 ht_i_t_s  as ht_i_t_s, " + 
			"		 ht_c_t_s  as ht_c_t_s, " + 
			"		 lt_i_t_s  as lt_i_t_s, " + 
			"		 lt_c_t_s  as lt_c_t_s, " + 
			"		 lt_d_t_s  as lt_d_t_s, " + 
			"		 gvt_t_s  as gvt_t_s, " + 
			"		 ag_t_s  as ag_t_s, " + 
			"		 o_t_s  as o_t_s " + 
		 	 			" from eas_npp_data r "+
			" where substring(r.bill_period_to,1,7)=:toDate and substring(r.bill_period_from,1,7)=:toDate ";
	@Query(value=NPP_Query, nativeQuery=true)
	List<Object> getDataByGivenDate(@Param("toDate") String toDate);
}
