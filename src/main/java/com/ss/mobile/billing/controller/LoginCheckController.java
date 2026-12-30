package com.ss.mobile.billing.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ss.mobile.billing.model.EmployeeLoginDetailsModal;
import com.ss.mobile.billing.model.LogInModal;
import com.ss.mobile.billing.resources.APIKeyProperties;
import com.ss.mobile.billing.security.CryptoUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping({"/api/v1/LoginProcess"})
public class LoginCheckController {

    @Autowired
    private APIKeyProperties apiKeyProperties;

    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping({"/login"})
    public ResponseEntity<?> getLoginDetails(@RequestBody Map<String, String> request) throws Exception {
        String responseData = "";
        String encryptedPayload = request.get("payload");
        String decryptedJson = CryptoUtil.decrypt(encryptedPayload);
        LogInModal loginData = objectMapper.readValue(decryptedJson, LogInModal.class);
        String userimei = loginData.getUserimei();
        String appUserName = loginData.getAppUserName();
        String appUserValue = loginData.getAppUserValue();
        Map<String, String> statusMap = new HashMap<>();
        if (userimei == null || appUserName == null || appUserValue == null) {
            statusMap.put("STATUS", "ERROR");
            statusMap.put("STATUSMSG", "Invalid Data");
            return ResponseEntity.status(HttpStatus.OK).body(statusMap);
        }

        BufferedReader reader = null;
        EmployeeLoginDetailsModal employeeLoginDetailsModal = null;
        new EmployeeLoginDetailsModal();

        try {
            System.out.println("# Calling Login Details Service ");
//            String encodedUsername = URLEncoder.encode(appUserName, StandardCharsets.UTF_8);
//            String encodedPassword = URLEncoder.encode(appUserValue, StandardCharsets.UTF_8);
//            String encodedImei = URLEncoder.encode(userimei, StandardCharsets.UTF_8);
            HttpURLConnection connection = getHttpURLConnection(appUserName, appUserValue, userimei);
            int responseCode = connection.getResponseCode();
            if (responseCode != 200) {
                statusMap.put("status", "ERROR");
                statusMap.put("statusmsg", "Invalid Login Details...");
                return ResponseEntity.status(HttpStatus.OK).body(statusMap);
            } else {
                StringBuilder sb = new StringBuilder();
                reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

                while((responseData = reader.readLine()) != null) {
                    sb.append(responseData).append("\n");
                }

                responseData = sb.toString();
                employeeLoginDetailsModal = objectMapper.readValue(responseData, EmployeeLoginDetailsModal.class);
                if (employeeLoginDetailsModal != null && employeeLoginDetailsModal.getEmpUserId() != null) {
                    employeeLoginDetailsModal.setStatus("success");
                    employeeLoginDetailsModal.setStatusmsg("success");
                    return ResponseEntity.status(HttpStatus.OK).body(employeeLoginDetailsModal);
                } else {
                    statusMap.put("status", "ERROR");
                    statusMap.put("statusmsg", "Invalid Login Details...");
                    return ResponseEntity.status(HttpStatus.OK).body(statusMap);
                }
            }
        } catch (Exception e) {
            System.out.println("## Error While calling Login Details Services." + e);
            statusMap.put("status", "ERROR");
            statusMap.put("statusmsg", "E01 : " + e.getMessage());
            return ResponseEntity.status(HttpStatus.OK).body(statusMap);
        }
    }

    private HttpURLConnection getHttpURLConnection(String appUserName, String appUserValue, String userimei) throws IOException {
        URL url = new URL(apiKeyProperties.getMeteringUrl() + "/MobApplogin.htm?username=" + appUserName + "&userpassword=" + appUserValue + "&userimei=" + userimei);

//            URL url = new URL(apiKeyProperties.getMeteringUrl() + "/MobApplogin.htm?username=" + encodedUsername + "&userpassword=" + encodedPassword + "&userimei=" + encodedImei);
        HttpURLConnection connection = (HttpURLConnection)url.openConnection();
        connection.setRequestMethod("POST");
        connection.setDoOutput(true);
        return connection;
    }
}
