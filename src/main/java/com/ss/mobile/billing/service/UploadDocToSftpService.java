package com.ss.mobile.billing.service;

public interface UploadDocToSftpService {
    String uploadDocToSftp(byte[] fileData, String module, String fileName);

    byte[] downloadFile(String filePath);
}
