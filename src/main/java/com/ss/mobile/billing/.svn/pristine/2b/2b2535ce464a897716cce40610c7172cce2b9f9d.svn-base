package com.ss.mobile.billing.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ss.mobile.billing.service.DmsSftpService;

/**
 * <h1> Infinite Computer Solutions </h1>
 * REST Controller for DMS SFTP file upload and download operations
 * @author Vivek S Rawat
 * @since July 08, 2026
 */

@RestController
@RequestMapping("/api/v1/dms-sftp")
public class DmsSftpController {

	@Autowired
	private DmsSftpService dmsSftpService;

	/**
	 * Upload a file to SFTP server
	 * @param file MultipartFile to upload
	 * @param folderPath Directory path on SFTP server
	 * @return Response with upload status and file path
	 */
	@PostMapping("/upload")
	public ResponseEntity<?> uploadFile(
			@RequestParam("file") MultipartFile file,
			@RequestParam("folderPath") String folderPath) {

		Map<String, String> responseData = new HashMap<>();

		try {
			if (file == null || file.isEmpty()) {
				throw new Exception("File should not be empty");
			}
			
			if (folderPath == null || folderPath.isBlank()) {
				throw new Exception("Folder path should not be empty");
			}

			byte[] fileData = file.getBytes();
			String fileName = file.getOriginalFilename();
			
			String uploadedPath = dmsSftpService.uploadDocToSftp(fileData, folderPath, fileName);
			
			if (uploadedPath == null) {
				throw new Exception("Failed to upload file to SFTP server");
			}

			responseData.put("status", "success");
			responseData.put("message", "File uploaded successfully");
			responseData.put("filePath", uploadedPath);
			responseData.put("fileName", fileName);

			return new ResponseEntity<>(responseData, HttpStatus.OK);

		} catch (Exception e) {
			responseData.put("status", "ERROR");
			responseData.put("message", e.getMessage());
			responseData.put("filePath", "");
			return new ResponseEntity<>(responseData, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	/**
	 * Download a file from SFTP server
	 * @param filePath File path on SFTP server (relative or absolute path)
	 * @return File content as byte array with appropriate headers
	 */
	@GetMapping("/download")
	public ResponseEntity<?> downloadFile(@RequestParam("filePath") String filePath) {

		Map<String, String> responseData = new HashMap<>();

		try {
			if (filePath == null || filePath.isBlank()) {
				throw new Exception("File path should not be empty");
			}

			byte[] fileData = dmsSftpService.downloadFile(filePath);

			if (fileData == null || fileData.length == 0) {
				throw new Exception("Failed to download file from SFTP server");
			}

			String fileName = extractFileName(filePath);

			return ResponseEntity.ok()
					.contentType(MediaType.APPLICATION_OCTET_STREAM)
					.header(HttpHeaders.CONTENT_DISPOSITION,
							"attachment; filename=\"" + fileName + "\"")
					.body(new ByteArrayResource(fileData));

		} catch (Exception e) {
			responseData.put("status", "ERROR");
			responseData.put("message", e.getMessage());
			return new ResponseEntity<>(responseData, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	/**
	 * Extract file name from file path
	 * @param filePath Full file path
	 * @return File name
	 */
	private String extractFileName(String filePath) {
		if (filePath == null || filePath.isEmpty()) {
			return "download";
		}
		int lastSlashIndex = filePath.lastIndexOf('/');
		return lastSlashIndex >= 0 ? filePath.substring(lastSlashIndex + 1) : filePath;
	}
}
