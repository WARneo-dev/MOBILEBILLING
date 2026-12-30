//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ss.mobile.billing.controller;

import com.ss.mobile.billing.model.SubmittedDocsTModal;
import com.ss.mobile.billing.service.SubmittedDocsTService;
import com.ss.mobile.billing.service.UploadDocToSftpService;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin({"*"})
@RestController
public class DownloadFileFromDmsController {
    @Autowired
    private SubmittedDocsTService submittedDocsTService;
    @Autowired
    private UploadDocToSftpService uploadDocToSftpService;

    @GetMapping({"/api/v1/attachment/getDmsDocument"})
    public ResponseEntity<?> getDocument(@RequestParam String accountNumber, @RequestParam String monthYear, @RequestParam String docType) {
        Map<String, Object> response = new HashMap();

        try {
            if (!"bill_images".equals(docType)) {
                response.put("status", "FAIL");
                response.put("status", "Invalid docType");
                return ResponseEntity.badRequest().body(response);
            } else {
                List<SubmittedDocsTModal> list = this.submittedDocsTService.findByWhere("o.accountNo='" + accountNumber + "' and o.monthYear='" + monthYear + "'");
                if (list != null && !list.isEmpty()) {
                    String filePath = list.get(0).getFileUrl();
                    String fileName = list.get(0).getFileName();
                    byte[] fileData = this.uploadDocToSftpService.downloadFile(filePath);
                    if (fileData == null) {
                        response.put("status", "FAIL");
                        response.put("statusMessage", "Unable to download file");
                        return ResponseEntity.badRequest().body(response);
                    } else {
                        String base64File = Base64.getEncoder().encodeToString(fileData);
                        String fileType = "application/octet-stream";
                        if (filePath.endsWith(".pdf")) {
                            fileType = "application/pdf";
                        } else if (!filePath.endsWith(".jpg") && !filePath.endsWith(".jpeg")) {
                            if (filePath.endsWith(".png")) {
                                fileType = "image/png";
                            }
                        } else {
                            fileType = "image/jpeg";
                        }

                        response.put("status", "SUCCESS");
                        response.put("statusMessage", "SUCCESS");
                        response.put("fileName", fileName);
                        response.put("fileType", fileType);
                        response.put("fileData", base64File);
                        return ResponseEntity.ok(response);
                    }
                } else {
                    response.put("status", "FAIL");
                    response.put("statusMessage", "Document not found");
                    return ResponseEntity.badRequest().body(response);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.put("status", "FAIL");
            response.put("status", "Error while fetching document");
            return ResponseEntity.internalServerError().body(response);
        }
    }
}
