package com.ss.mobile.billing.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.ss.mobile.billing.model.SftpProperties;

@Service
public class UploadDocToSftpServiceImpl implements UploadDocToSftpService {

    private static final Logger log = LoggerFactory.getLogger(UploadDocToSftpServiceImpl.class);

    @Autowired
    private SftpProperties sftpProperties;

    @Override
    public String uploadDocToSftp(byte[] fileData, String module, String fileName) {

        Session session = null;
        Channel channel = null;
        ChannelSftp channelSftp = null;

        try (ByteArrayInputStream inputStream = new ByteArrayInputStream(fileData)) {

            String dir = module;
            if (dir == null) {
                throw new IllegalArgumentException("Invalid module name: " + module);
            }

            String remoteDir =  dir;

            JSch jsch = new JSch();
            session = jsch.getSession(
                    sftpProperties.getUsername(),
                    sftpProperties.getHost(),
                    sftpProperties.getPort());

            session.setPassword(sftpProperties.getPassword());

            Properties config = new Properties();
            config.put("StrictHostKeyChecking", "no");
            session.setConfig(config);

            session.connect();
            log.info("SFTP Session connected successfully");

            channel = session.openChannel("sftp");
            channel.connect();

            channelSftp = (ChannelSftp) channel;

            createDirectories(channelSftp, remoteDir);
            channelSftp.put(inputStream, fileName);

            log.info("File uploaded successfully: {}", fileName);
            return "SUCCESS";

        } catch (Exception e) {
            log.error("Error while uploading file to SFTP", e);
            return "FAIL";
        } finally {
            if (channelSftp != null) channelSftp.exit();
            if (channel != null) channel.disconnect();
            if (session != null) session.disconnect();
        }
    }

    private void createDirectoryIfNotExists1(ChannelSftp channelSftp, String path) {
        try {
            channelSftp.cd(path);
        } catch (Exception e) {
            try {
                channelSftp.mkdir(path);
                channelSftp.cd(path);
            } catch (Exception ex) {
                throw new RuntimeException("Unable to create SFTP directory: " + path, ex);
            }
        }
    }

    private String resolveModuleDirectory(String moduleName) {
        switch (moduleName.toLowerCase()) {
            case "billing": return "billing";
            case "csc": return "/csc";
            case "dnd": return "/dnd";
            case "metering": return "/metering";
            case "mobilebilling": return "/mobile_billing";
            case "collection": return "/collection";
            case "fam": return "/fam";
            default: return null;
        }
    }
    private void createDirectories(ChannelSftp sftp, String path) throws Exception {

        String[] folders = path.split("/");
        String currentPath = "";

        for (String folder : folders) {

            if (folder == null || folder.trim().isEmpty())
                continue;

            currentPath += "/" + folder;

            try {
                sftp.cd(currentPath);
            } catch (Exception e) {
                sftp.mkdir(currentPath);
                sftp.cd(currentPath);
            }
        }
    }

    @Override
    public byte[] downloadFile(String filePath) {

        Session session = null;
        Channel channel = null;
        ChannelSftp channelSftp = null;

        try {

            JSch jsch = new JSch();
            session = jsch.getSession(
                    sftpProperties.getUsername(),
                    sftpProperties.getHost(),
                    sftpProperties.getPort());

            session.setPassword(sftpProperties.getPassword());

            Properties config = new Properties();
            config.put("StrictHostKeyChecking", "no");
            session.setConfig(config);

            session.connect();
            log.info("SFTP Session connected successfully");

            channel = session.openChannel("sftp");
            channel.connect();

            channelSftp = (ChannelSftp) channel;

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            channelSftp.get(filePath, outputStream);

            log.info("File downloaded successfully from SFTP : {}", filePath);

            return outputStream.toByteArray();

        } catch (Exception e) {
            log.error("Error while downloading file from SFTP", e);
        } finally {

            if (channelSftp != null) channelSftp.exit();
            if (channel != null) channel.disconnect();
            if (session != null) session.disconnect();
        }

        return null;
    }

}