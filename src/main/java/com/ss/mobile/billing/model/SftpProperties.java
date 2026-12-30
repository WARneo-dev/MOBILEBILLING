package com.ss.mobile.billing.model;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(
        prefix = "sftp"
)
public class SftpProperties {
    private String host;
    private int port;
    private String username;
    private String password;
    private String baseDir;
    private boolean strictHostKeyChecking;
    private int sessionTimeout;
    private int channelTimeout;
}
