package com.ss.mobile.billing;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

@SpringBootApplication
@PropertySource(value = "file:D:/Billing/secret/spring.properties")
//@PropertySource(value = "file:/opt/jboss-eap-7.2_Clustered/standalone/secret/spring.properties")
public class MobilebillingtestApplication implements CommandLineRunner {


    @Autowired
    private Environment environment;

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		// This will create encrypted, secure,... password.
		// This will internally generate a random salt so you will handle different
		// result for each call.
		return new BCryptPasswordEncoder();
	}

	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}

	@Bean
	public ObjectMapper objectMapper() {

		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true);
		objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
		objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);

		SimpleModule simpleModule = new SimpleModule();
		simpleModule.addSerializer(LocalDateTime.class,
				new LocalDateTimeSerializer(DateTimeFormatter.ofPattern("dd-MMM-yyyy")));

		simpleModule.addSerializer(Long.class, new JsonSerializer<Long>() {
			@Override
			public void serialize(Long value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
				gen.writeString(value.toString());
			}
		});
		objectMapper.registerModule(simpleModule);
		
		return objectMapper;
	}

	public static void main(String[] args)  {
		SpringApplication.run(MobilebillingtestApplication.class, args);
	}

    @Override
    public void run(String... args) {
        System.out.println("Host: " + environment.getProperty("dmsSftpHostName"));
        System.out.println("Port: " + environment.getProperty("dmsSftpPort"));
        System.out.println("Username: " + environment.getProperty("dmsSftpUsername"));
        System.out.println("Password: " + environment.getProperty("dmsSftpPassword"));
    }
}
