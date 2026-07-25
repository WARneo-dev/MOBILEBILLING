package com.ss.mobile.billing.service;

import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.openkm.sdk4j.OKMWebservices;
import com.openkm.sdk4j.OKMWebservicesFactory;
import com.openkm.sdk4j.bean.Document;
import com.openkm.sdk4j.exception.ItemExistsException;
import com.ss.mobile.billing.model.DmsUploadModel;
import com.ss.mobile.billing.repository.DmsUploadRepository;
import com.ss.mobile.billing.resources.DMSKeyProperties;

import lombok.extern.slf4j.Slf4j;

/**
 * <h1>Infinite Computer Solutions</h1>
 * 
 * @author Vivek S Rawat
 * @since April 26, 2023
 *
 */

@Slf4j
@Service
public class DmsUploadServiceImpl implements DmsUploadService {

	private final OKMWebservices webService;

	private final DMSKeyProperties dmsKeyProperties;

	private final DmsUploadRepository dmsUploadRepository;

	private final RestTemplate restTemplate;

	@Autowired
	DmsUploadServiceImpl(DMSKeyProperties dmsKeyProperties, DmsUploadRepository dmsUploadRepository,
			RestTemplate restTemplate) {
		this.dmsKeyProperties = dmsKeyProperties;
		this.dmsUploadRepository = dmsUploadRepository;
		this.restTemplate = restTemplate;

		webService = OKMWebservicesFactory.newInstance(dmsKeyProperties.getUrl(), dmsKeyProperties.getUsername(),
				dmsKeyProperties.getPassword());
	}

	@Override
	public String createFolder(String module) throws Exception {

		log.info("@@@@@ DMS Creating Folder Method @@@@@@ ");

		String path = "/okm:root/" + module + "/" + new SimpleDateFormat("dd-MMM-yyyy").format(new Date());
		try {
			webService.createFolderSimple(path);
		} catch (ItemExistsException e) {
			log.info("Path already exists in DMS !");
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Module folder not found!");
		}
		return path;
	}

	public DmsUploadModel uploadDocumnet(String module, String path, MultipartFile file,String latitude,String longitude,String referenceNumber) throws Exception {

		log.info("@@@@@ DMS Upload Method @@@@@@ ");

		String originalFileName = StringUtils.cleanPath(file.getOriginalFilename());

		try {
			if (originalFileName.contains("..")) {
				throw new Exception("File name contains invalid path sequence " + originalFileName);
			}
			
			String fileName = referenceNumber+"_"+originalFileName.trim();
			Document document = webService.createDocumentSimple(path + "/" + fileName, file.getInputStream());
			DmsUploadModel dmsUploadModel = new DmsUploadModel(originalFileName, file.getContentType(), module,
					document.getUuid(),referenceNumber,latitude,longitude);
			return dmsUploadRepository.save(dmsUploadModel);

		}catch (ItemExistsException e) {
			e.printStackTrace();
			throw new Exception("document already exists !");
		}catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Could not save file: " + originalFileName);
		}
	}
	
	public DmsUploadModel uploadDocumnet(String module, String path,InputStream file,String referenceNumber,String DocName) throws Exception {

		log.info("@@@@@ DMS Upload Method @@@@@@ ");
		Document document = null;
		try {	
			String fileName = DocName;
			document = webService.createDocumentSimple(path + "/" + fileName, file);
			DmsUploadModel dmsUploadModel = new DmsUploadModel(fileName, "image/jpg", module,
					document.getUuid(),referenceNumber,null,null);
			return dmsUploadRepository.save(dmsUploadModel);

		}catch (ItemExistsException e) {
			e.printStackTrace();
			throw new Exception("document already exists !");
		}catch (Exception e) {
			e.printStackTrace();
			webService.deleteDocument(document.getUuid());
			throw new Exception("Could not save file: " + DocName);
		}
	}

	public DmsUploadModel downloadDocumnet(String referenceNumber) throws Exception {

		log.info("@@@@@ DMS Download Method @@@@@@ ");

		try {
			DmsUploadModel attachment =  dmsUploadRepository.getByReferenceNumber(referenceNumber);
						
			String uuid = attachment.getUuid();
			
			String url = dmsKeyProperties.getUrl() + "/Download?uuid=" + uuid;

			HttpHeaders headers = new HttpHeaders();
			headers.setBasicAuth(dmsKeyProperties.getUsername(), dmsKeyProperties.getPassword());

			ResponseEntity<byte[]> downloadResponse = restTemplate.exchange(url, HttpMethod.GET,
					new HttpEntity<>(headers), byte[].class);

			attachment.setDocInByte(downloadResponse.getBody());
			
			return attachment;
			
		}catch(NullPointerException e) {
			e.printStackTrace();
			throw new Exception("File details not found by referenceNumber");
		}catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Something went wrong while download file");
		}
	}

	@Override
	public void deleteFile(Integer id) throws Exception {
		
		log.info("@@@@@ DMS delete Method @@@@@@ ");
		
		String documentUuid = null;
		
		try {
			
			DmsUploadModel attachment = dmsUploadRepository.getById(id);
			
			documentUuid = attachment.getUuid();
			
			log.info("@@@@@ The Document UUID @@@@@@ " + documentUuid);
			
			webService.deleteDocument(documentUuid);
			dmsUploadRepository.delete(attachment);
			
		}catch (EntityNotFoundException e) {
			e.printStackTrace();
			throw new Exception("File details not found by Id");
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Something went wrong while delete file");
		}
	}
	
	public String  uploadDocumnetByPath(String path,String fileName,MultipartFile file) throws Exception {
		
		Document document = null;
		try {
			
			if (fileName.contains("..")) {
				throw new Exception("File name contains invalid path sequence " + fileName);
			}
			
			document = webService.createDocumentSimple(path + "/" + fileName, file.getInputStream());
			return document.getUuid();
			
		}catch (ItemExistsException e) {
			e.printStackTrace();
			throw new Exception("document already exists !");
		}catch (Exception e) {
			e.printStackTrace();
			webService.deleteDocument(document.getUuid());
			throw new Exception("Could not save file: " + fileName);
		}
		
	}
	
	public ResponseEntity<?>  downloadDocumnetByUuid(String docId) throws Exception {
		
		try {
			
			String url = dmsKeyProperties.getUrl() + "/Download?uuid=" + docId;

			HttpHeaders headers = new HttpHeaders();
			headers.setBasicAuth(dmsKeyProperties.getUsername(), dmsKeyProperties.getPassword());

			return restTemplate.exchange(url, HttpMethod.GET,
					new HttpEntity<>(headers), byte[].class);
			
		}catch(NullPointerException e) {
			e.printStackTrace();
			throw new Exception("File details not found by docId");
		}catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Something went wrong while download file");
		}
	}
}
