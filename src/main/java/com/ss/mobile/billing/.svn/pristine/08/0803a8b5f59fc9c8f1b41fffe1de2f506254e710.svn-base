package com.ss.mobile.billing.model;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <h1> Infinite Computer Solutions </h1>
 * @author Vivek S Rawat
 * @since April 26, 2023
 */

@Entity
@Table(name = "mobile_dms_upload")
@Data@NoArgsConstructor
public class DmsUploadModel implements Serializable {	


	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "MOBILE_DMS_UPLOAD_SEQUENCE")
    @SequenceGenerator(name = "MOBILE_DMS_UPLOAD_SEQUENCE", sequenceName = "MOBILE_DMS_UPLOAD_SEQUENCE")
   	private Integer id;
	
	@NotNull
	private String referenceNumber;
	
	private String fileName;
	private String fileType;
	private String module;
	private String uuid;
	private String latitude;
	private String longitude;
	
	@Transient
	private byte[] docInByte;
	


	public DmsUploadModel(String fileName, String fileType, String module, String uuid,
			String referenceNumber,String latitude, String longitude) {
		super();
		this.referenceNumber = referenceNumber;
		this.fileName = fileName;
		this.fileType = fileType;
		this.module = module;
		this.uuid = uuid;
		this.latitude = latitude;
		this.longitude = longitude;
	}
}
