package com.ss.mobile.billing.resources;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@ConfigurationProperties(prefix="spring.ss")
@Configuration
@Data
public class APIKeyProperties {
	private String apiKey;
	private String releaseId;
	private String commonMessageInBillPrint;
	private String meteringUrl;
	private String billingUrl;
	private String nscUrl;
	private String cscUrl;
}
