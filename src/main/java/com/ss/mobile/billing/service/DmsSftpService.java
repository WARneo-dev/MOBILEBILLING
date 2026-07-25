package com.ss.mobile.billing.service;

public interface DmsSftpService {

    public String uploadDocToSftp(byte[] fileData,String folderPath,String fileName);
    public byte[] downloadFile(String filePath);
}

