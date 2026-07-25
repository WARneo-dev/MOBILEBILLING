package com.ss.mobile.billing.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CommonModel implements Serializable {
	
	private static final long serialVersionUID = 4859671758159557830L;
	
	private Integer  rowStatus;
	private LocalDateTime insertDate;
	private LocalDateTime update_date;
	private Long inserted_by;
	private Long updated_by;
	
	
}
