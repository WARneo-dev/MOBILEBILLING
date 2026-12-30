package com.ss.mobile.billing.reports;

import com.ss.mobile.billing.controller.DownloadFileFromDmsController;
import com.ss.mobile.billing.model.DmsUploadModel;
import com.ss.mobile.billing.model.SubmittedDocsTModal;
import com.ss.mobile.billing.service.ConnectionDB;
import com.ss.mobile.billing.service.DmsUploadService;
import com.ss.mobile.billing.service.SubmittedDocsTService;
import com.ss.mobile.billing.service.UploadDocToSftpService;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/v1/readerWise"})
public class ReaderWiseBillReportController {
    @Autowired
    private ConnectionDB connectionDB;
    @Autowired
    private DmsUploadService dmsUploadService;
    @Autowired
    private SubmittedDocsTService submittedDocsTService;
    @Autowired
    private UploadDocToSftpService uploadDocToSftpService;
    @Autowired
    private DownloadFileFromDmsController downloadFileFromDmsController;

    @GetMapping({"/BillDetails"})
    public ResponseEntity<?> getReaderWiseBillData(@RequestParam("monthYear") String monthYear, @RequestParam("meterReaderId") String meterReaderId1, @RequestParam("billBasis") String billBasis, @RequestParam("accountNo") String accountNo, HttpServletResponse response) throws Exception {
        Map<String, String> statusMap = new HashMap<>();
        StringBuilder query = new StringBuilder();
        PreparedStatement pstmt = null;
        ResultSet rset = null;
        String[] mtrDetails = meterReaderId1.split("/");
        String meterReaderId = mtrDetails[1].trim();
        String[] dt = monthYear.split("/");
        if (dt[0].length() < 2) {
            dt[0] = "0" + dt[0];
        }

        query.append("SELECT ROWNUM AS SNO,((select FULLNAME  from MOBILE_USER_DETAILS  where ROW_STATUS=1 and USERNAME=A.METER_READER_ID)||' / '||(A.METER_READER_ID)) as METER_READER_ID , A.ACCOUNT_NO,B.NAME AS CONSUMER_NAME,A.BILL_BASIS,A.BILL_MOD,");
        query.append("A.BLISSUE_DT, (A.ACCOUNT_NO||'_'||(LPAD(A.BILLMONTH,2,0))||A.BILLYEAR) AS IMAGE_NAME ");
        query.append("FROM ONL_OFL_BILL_DETAILS_T A, CONSUMER_MASTER B WHERE A.METER_READER_ID='");
        query.append(meterReaderId).append("' ").append(" AND A.BILLMONTH=").append(dt[0]).append(" AND A.BILLYEAR=").append(dt[1]).append(" ");
        if (!"ALL".equals(billBasis)) {
            query.append("AND A.BILL_BASIS='" + billBasis + "' ");
        }

        query.append(" AND A.CONS_NUMBER=B.ID ");
        if (accountNo != null && !accountNo.isEmpty()) {
            query.append(" AND A.ACCOUNT_NO='").append(accountNo).append("' ");
        }

        System.out.println(" Query :" + query.toString());
        pstmt = this.connectionDB.getConnectionPMBDB().prepareStatement(query.toString());
        rset = pstmt.executeQuery();
        Map<String, String> tempMap = null;
        List<Map<String, String>> dataList = new ArrayList<>();

        try {
            if (rset != null) {
                while(rset.next()) {
                    tempMap = new TreeMap<>();
                    tempMap.put("SNo", rset.getString("SNo"));
                    tempMap.put("meterReaderId", rset.getString("METER_READER_ID"));
                    tempMap.put("accountNo", rset.getString("ACCOUNT_NO"));
                    tempMap.put("consumerName", rset.getString("CONSUMER_NAME"));
                    tempMap.put("billBasis", rset.getString("BILL_BASIS"));
                    tempMap.put("billMode", rset.getString("BILL_MOD"));
                    tempMap.put("blissueDate", rset.getString("blissue_dt"));
                    tempMap.put("imageName", rset.getString("image_name"));
                    dataList.add(tempMap);
                }

                return new ResponseEntity<>(dataList, HttpStatus.OK);
            }
        } catch (Exception e) {
            System.out.println("## Error MB 101 : " + e);
            statusMap.put("status", "ERROR");
            statusMap.put("statusMessage", "ER01: Error while fetching Details : " + e.getMessage());
            return new ResponseEntity<>(statusMap, HttpStatus.OK);
        }

        return new ResponseEntity<>(statusMap, HttpStatus.OK);
    }

    @GetMapping({"/BillDetailsByScno"})
    public ResponseEntity<?> getBillDataByScno(@RequestParam("scno") String scno) throws Exception {
        Map<String, String> statusMap = new HashMap<>();
        StringBuilder query = new StringBuilder();
        PreparedStatement pstmt = null;
        ResultSet rset = null;
        query.append("SELECT ROWNUM AS SNO,((select FULLNAME  from MOBILE_USER_DETAILS  where ROW_STATUS=1 and USERNAME=A.METER_READER_ID)||' / '||(A.METER_READER_ID)) as METER_READER_ID, A.ACCOUNT_NO,B.NAME AS CONSUMER_NAME,A.BILL_BASIS,A.BILL_MOD,");
        query.append("A.BLISSUE_DT, (A.ACCOUNT_NO||'_'||(LPAD(A.BILLMONTH,2,0))||A.BILLYEAR) AS IMAGE_NAME ");
        query.append("FROM ONL_OFL_BILL_DETAILS_T A ");
        query.append("JOIN CONSUMER_MASTER B ON A.CONS_NUMBER=B.ID AND (B.ACCOUNT_NO='").append(scno).append("' OR B.SCNO='").append(scno).append("')");
        System.out.println("Query of BillDetailsByScno :" + query.toString());
        pstmt = this.connectionDB.getConnectionPMBDB().prepareStatement(query.toString());
        rset = pstmt.executeQuery();
        Map<String, String> tempMap = null;
        List<Map<String, String>> dataList = new ArrayList<>();

        try {
            if (rset != null) {
                while(rset.next()) {
                    tempMap = new TreeMap<>();
                    tempMap.put("SNo", rset.getString("SNo"));
                    tempMap.put("meterReaderId", rset.getString("METER_READER_ID"));
                    tempMap.put("accountNo", rset.getString("ACCOUNT_NO"));
                    tempMap.put("consumerName", rset.getString("CONSUMER_NAME"));
                    tempMap.put("billBasis", rset.getString("BILL_BASIS"));
                    tempMap.put("billMode", rset.getString("BILL_MOD"));
                    tempMap.put("blissueDate", rset.getString("blissue_dt"));
                    tempMap.put("imageName", rset.getString("image_name"));
                    dataList.add(tempMap);
                }

                return new ResponseEntity<>(dataList, HttpStatus.OK);
            }
        } catch (Exception e) {
            System.out.println("## Error MB 101 : " + e);
            statusMap.put("status", "ERROR");
            statusMap.put("statusMessage", "ER01: Error while fetching Details : " + e.getMessage());
            return new ResponseEntity<>(statusMap, HttpStatus.OK);
        }

        return new ResponseEntity<>(statusMap, HttpStatus.OK);
    }

    @GetMapping({"/downlaodBillDetailsImage_OLD_USE"})
    public ResponseEntity<?> billDetailsImagesDownlaodOld(@RequestParam(name = "imageName") String input) {
        String[] parts = input.split("_");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid input format");
        } else {
            String firstPart = parts[0];
            String secondPart = parts[1];
            String month = secondPart.substring(0, 2);
            String year = secondPart.substring(2);
            String referenceNo = String.valueOf(firstPart) + "@" + month + "_" + year;
            DmsUploadModel dmsUpload = new DmsUploadModel();

            try {
                dmsUpload = this.dmsUploadService.downloadDocumnet(referenceNo);
            } catch (Exception var10) {
            }

            return ((ResponseEntity.BodyBuilder)ResponseEntity.ok().contentType(MediaType.parseMediaType(dmsUpload.getFileType())).header("Content-Disposition", new String[]{"attachment; filename=\"" + dmsUpload.getFileName() + "\""})).body(new ByteArrayResource(dmsUpload.getDocInByte()));
        }
    }

    @GetMapping({"/downlaodBillDetailsImage"})
    public ResponseEntity<?> billDetailsImagesDownlaod(@RequestParam(name = "imageName") String input) {
        Map<String, Object> response = new HashMap<>();
        String[] parts = input.split("_");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid input format");
        } else {
            String firstPart = parts[0];
            String secondPart = parts[1];
            String month = secondPart.substring(0, 2);
            String year = secondPart.substring(2);
            String referenceNo = String.valueOf(firstPart);
            String monthYear = year + "/" + month;

            try {
                List<SubmittedDocsTModal> list = this.submittedDocsTService.findByWhere("o.accountNo='" + referenceNo + "' and o.monthYear='" + monthYear + "'");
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
                        return ((ResponseEntity.BodyBuilder)((ResponseEntity.BodyBuilder)((ResponseEntity.BodyBuilder)ResponseEntity.ok().contentType(MediaType.parseMediaType(fileType)).header("Content-Disposition", new String[]{"attachment; filename=\"" + fileName + "\""})).header("Cross-Origin-Resource-Policy", new String[]{"cross-origin"})).header("Access-Control-Allow-Origin", new String[]{"*"})).body(new ByteArrayResource(fileData));
                    }
                } else {
                    response.put("status", "FAIL");
                    response.put("statusMessage", "Document not found");
                    return ResponseEntity.badRequest().body(response);
                }
            } catch (Exception e) {
                e.printStackTrace();
                response.put("status", "FAIL");
                response.put("statusMessage", "Unable to download file");
                return ResponseEntity.badRequest().body(response);
            }
        }
    }

    @PostMapping("/BillDetailsByScnoAndMonthYear")
    public ResponseEntity<?> getBillDataByScnoAndMonthYear(@RequestBody Map<String, String> request) throws Exception {

        String scno = request.get("scno");
        String monthYear = request.get("monthYear");

        String[] dateParts = monthYear.split("/", -1);
        if (dateParts.length != 2) {
            return new ResponseEntity<>("monthYear must be in MM/yyyy format", HttpStatus.BAD_REQUEST);
        }

        int month;
        int year;
        try {
            month = Integer.parseInt(dateParts[0]);
            year = Integer.parseInt(dateParts[1]);
        } catch (NumberFormatException e) {
            return new ResponseEntity<>("monthYear must be in MM/yyyy format", HttpStatus.BAD_REQUEST);
        }
        if (month < 1 || month > 12) {
            return new ResponseEntity<>("monthYear must be in MM/yyyy format", HttpStatus.BAD_REQUEST);
        }

        StringBuilder query = new StringBuilder("SELECT ROWNUM AS SNO,((select FULLNAME  from MOBILE_USER_DETAILS  where ROW_STATUS=1 and USERNAME=A.METER_READER_ID)||' / '||(A.METER_READER_ID)) as METER_READER_ID, A.ACCOUNT_NO,B.NAME AS CONSUMER_NAME,")
                .append("A.BILL_BASIS,A.BILL_MOD,A.BLISSUE_DT,")
                .append("A.LONGITUDE,A.LATITUDE,")
                .append("(A.ACCOUNT_NO||'_'||(LPAD(A.BILLMONTH,2,0))||A.BILLYEAR) AS IMAGE_NAME ")
                .append("FROM ONL_OFL_BILL_DETAILS_T A ")
                .append("JOIN CONSUMER_MASTER B ON A.CONS_NUMBER=B.ID ")
                .append("WHERE (B.ACCOUNT_NO=? OR B.SCNO=?) AND A.BILLMONTH=? AND A.BILLYEAR=?");

        System.out.println("Query of BillDetailsByScno :" + query);

        Map<String, String> statusMap = new HashMap<String, String>();
        List<Map<String, String>> dataList = new ArrayList<Map<String, String>>();
        try (PreparedStatement pstmt = connectionDB.getConnectionPMBDB().prepareStatement(query.toString())) {
            pstmt.setString(1, scno);
            pstmt.setString(2, scno);
            pstmt.setInt(3, month);
            pstmt.setInt(4, year);

            try (ResultSet rset = pstmt.executeQuery()) {
                while (rset.next()) {
                    Map<String, String> tempMap = new TreeMap<String, String>();
                    tempMap.put("SNo", rset.getString("SNo"));
                    tempMap.put("meterReaderId", rset.getString("METER_READER_ID"));
                    tempMap.put("accountNo", rset.getString("ACCOUNT_NO"));
                    tempMap.put("consumerName", rset.getString("CONSUMER_NAME"));
                    tempMap.put("billBasis", rset.getString("BILL_BASIS"));
                    tempMap.put("billMode", rset.getString("BILL_MOD"));
                    tempMap.put("blissueDate", rset.getString("blissue_dt"));
                    tempMap.put("imageData", getBillImageData(rset.getString("ACCOUNT_NO"), month, year));
                    tempMap.put("longitude", rset.getString("LONGITUDE"));
                    tempMap.put("latitude", rset.getString("LATITUDE"));
                    dataList.add(tempMap);
                }
            }
            return new ResponseEntity<>(dataList, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("## Error MB 101 : " + e);
            statusMap.put("status", "ERROR");
            statusMap.put("statusMessage", "ER01: Error while fetching Details : " + e.getMessage());
            return new ResponseEntity<>(statusMap, HttpStatus.OK);
        }
    }

    private String getBillImageData(String accountNumber, int month, int year) {
        ResponseEntity<?> documentResponse = downloadFileFromDmsController.getDocument(accountNumber,
                String.format("%04d/%02d", year, month), "bill_images");
        if (documentResponse.getStatusCode().is2xxSuccessful()
                && documentResponse.getBody() instanceof Map<?, ?>) {
            Map<?, ?> document = (Map<?, ?>) documentResponse.getBody();
            if ("SUCCESS".equals(document.get("status")) && document.get("fileData") instanceof String) {
                return (String) document.get("fileData");
            }
        }
        return null;
    }
}
