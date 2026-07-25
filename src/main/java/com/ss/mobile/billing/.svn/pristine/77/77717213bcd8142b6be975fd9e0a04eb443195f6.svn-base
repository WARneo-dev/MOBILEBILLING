package com.ss.mobile.billing.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.SequenceGenerator;
import javax.validation.constraints.NotNull;

@MappedSuperclass
public class ObjectModel implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	private Long ID;
	private LocalDateTime CREATE_DATE;
	private LocalDateTime UPDATE_DATE;
	private Integer RECORD_STATUS = 1;
	private String CREATED_BY = "1000-1";
	private String UPDATED_BY = null;
	private String FLAG1 = null;
	private String FLAG2 = null;
	private String CHECK_CONDITION = null;

	protected ObjectModel() {
		init();
	}

	protected void init() {
		CREATE_DATE = UPDATE_DATE = null;
		ID = null;
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "COMMON_MASTER_ID_SEQUENCE")
	@SequenceGenerator(name = "COMMON_MASTER_ID_SEQUENCE", sequenceName = "COMMON_MASTER_ID_SEQ")
	public Long getId() {
		return ID;
	}

	public void setId(Long id) {
		this.ID = id;
	}

	@NotNull
	public LocalDateTime getCreateDate() {
		return CREATE_DATE;
	}

	public void setCreateDate(LocalDateTime create_date) {
		this.CREATE_DATE = create_date;
	}

	public LocalDateTime getUpdateDate() {
		return UPDATE_DATE;
	}

	public void setUpdateDate(LocalDateTime update_date) {
		this.UPDATE_DATE = update_date;
	}

	public Integer getRecordStatus() {
		return RECORD_STATUS;
	}

	public void setRecordStatus(Integer record_status) {
		this.RECORD_STATUS = record_status;
	}

	public String getCreatedBy() {
		return CREATED_BY;
	}

	public void setCreatedBy(String created_by) {
		this.CREATED_BY = created_by;
	}

	public String getUpdatedBy() {
		return UPDATED_BY;
	}

	public void setUpdatedBy(String updated_by) {
		this.UPDATED_BY = updated_by;
	}

	public String getFlag1() {
		return FLAG1;
	}

	public void setFlag1(String flag1) {
		this.FLAG1 = flag1;
	}

	public String getFlag2() {
		return FLAG2;
	}

	public void setFlag2(String flag2) {
		this.FLAG2 = flag2;
	}

	public String getCheckCondition() {
		return CHECK_CONDITION;
	}

	public void setCheckCondition(String checkCondition) {
		this.CHECK_CONDITION = checkCondition;
	}

}
