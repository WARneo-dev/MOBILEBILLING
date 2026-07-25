package com.ss.mobile.billing.service;

import java.io.InputStream;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.ss.mobile.billing.model.DmsUploadModel;

/**
 * <h1> Infinite Computer Solutions </h1>
 * @author Vivek S Rawat
 * @since April 26, 2023
 */

public interface DmsUploadService {
	
	public String createFolder(String module) throws Exception;
	
	public DmsUploadModel uploadDocumnet(String module,String path,MultipartFile file,String latitude,String longitude,String referenceNumber) throws Exception;
	
	public DmsUploadModel uploadDocumnet(String module, String path,InputStream file,String referenceNumber,String DocName) throws Exception;

	public String  uploadDocumnetByPath(String path,String fileName,MultipartFile file) throws Exception;

	public DmsUploadModel downloadDocumnet(String referenceNumber) throws Exception;
	
	public ResponseEntity<?> downloadDocumnetByUuid(String docId) throws Exception;
	
	public void deleteFile(Integer id) throws Exception;

}

