package com.ss.mobile.billing.service;

import com.jcraft.jsch.*;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Properties;


@Service
public class DmsSftpServiceImpl implements DmsSftpService {

    private final Logger log = Logger.getLogger(getClass());

    private static final String BASE_PATH = "/SFTPDMS/dmsdata/consumer_documents";
    private static final String SFTP_CHANNEL_TYPE = "sftp";
    private static final String STRICT_HOST_KEY_CHECKING = "StrictHostKeyChecking";
    private static final String STRICT_HOST_KEY_VALUE = "no";

    @Value("${dmsSftpUsername}")
    private String dmsSftpUsername;

    @Value("${dmsSftpHostName}")
    private String dmsSftpHostName;

    @Value("${dmsSftpPort}")
    private int dmsSftpPort;

    @Value("${dmsSftpPassword}")
    private String dmsSftpPassword;
    
    // ================= HELPER METHODS =================

    private Session createSftpSession() throws JSchException {
        JSch jsch = new JSch();
        Session session = jsch.getSession(dmsSftpUsername, dmsSftpHostName, dmsSftpPort);
        session.setPassword(dmsSftpPassword);

        Properties config = new Properties();
        config.put(STRICT_HOST_KEY_CHECKING, STRICT_HOST_KEY_VALUE);
        session.setConfig(config);

        session.connect();
        return session;
    }

    private ChannelSftp openSftpChannel(Session session) throws JSchException {
        Channel channel = session.openChannel(SFTP_CHANNEL_TYPE);
        channel.connect();
        return (ChannelSftp) channel;
    }

    private void disconnectSession(Session session) {
        if (session != null && session.isConnected()) {
            try {
                session.disconnect();
                log.info("SFTP Session disconnected");
            } catch (Exception e) {
                log.error("Error while disconnecting SFTP session", e);
            }
        }
    }

    private void disconnectChannel(ChannelSftp sftp) {
        if (sftp != null && sftp.isConnected()) {
            try {
                sftp.disconnect();
                log.info("SFTP Channel disconnected");
            } catch (Exception e) {
                log.error("Error while disconnecting SFTP channel", e);
            }
        }
    }

    private void createDirectories(ChannelSftp sftp, String folderPath) throws SftpException {
        String[] folders = folderPath.split("/");
        StringBuilder currentPath = new StringBuilder();

        for (String folder : folders) {
            if (folder == null || folder.trim().isEmpty()) {
                continue;
            }

            currentPath.append("/").append(folder);
            String pathStr = currentPath.toString();

            try {
                sftp.cd(pathStr);
            } catch (SftpException e) {
                sftp.mkdir(pathStr);
                sftp.cd(pathStr);
                log.info("Created directory : " + pathStr);
            }
        }
    }

    // ================= UPLOAD =================

    @Override
    public String uploadDocToSftp(byte[] fileData, String folderPath, String fileName) {
        Session session = null;
        ChannelSftp sftp = null;

        try {
            session = createSftpSession();
            log.info("SFTP Session connected successfully");

            sftp = openSftpChannel(session);
            log.info("SFTP Channel opened successfully");

            log.info("Uploading file to path : " + folderPath);

            createDirectories(sftp, folderPath);
            sftp.cd(folderPath);

            try (ByteArrayInputStream inputStream = new ByteArrayInputStream(fileData)) {
                sftp.put(inputStream, fileName);
                log.info("File uploaded successfully : " + fileName);
                return folderPath + "/" + fileName;
            }

        } catch (Exception e) {
            log.error("Error while uploading file to SFTP", e);
            return null;
        } finally {
            disconnectChannel(sftp);
            disconnectSession(session);
        }
    }

    // ================= DOWNLOAD =================

    @Override
    public byte[] downloadFile(String filePath) {
        Session session = null;
        ChannelSftp sftp = null;

        try {
//            String fullPath = filePath.startsWith(BASE_PATH) ? filePath : BASE_PATH + "/" + filePath;


            session = createSftpSession();
            log.info("SFTP Session connected successfully");

            sftp = openSftpChannel(session);
            log.info("SFTP Channel opened successfully");

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            sftp.get(filePath, outputStream);
            log.info("File downloaded successfully : " + filePath);

            return outputStream.toByteArray();

        } catch (Exception e) {
            log.error("Error while downloading file from SFTP", e);
            return null;
        } finally {
            disconnectChannel(sftp);
            disconnectSession(session);
        }
    }

}
