package com.ss.mobile.billing.repository;

 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.ss.mobile.billing.model.BookGroupDataModel;
  
@Repository
public interface BookGroupRepository  extends JpaRepository<BookGroupDataModel, Long> {
	
	@Query("select b from com.ss.mobile.billing.model.BookGroupDataModel b where b.subdivisionId=:subdivId and b.groupNumber=:billGrp")
	List<BookGroupDataModel> findDataBySubdivisionId(@PathVariable("subdivId") String subdivId,@PathVariable("billGrp") String billGrp);
	
    List<BookGroupDataModel> findByBookId(String bookId);

    }
