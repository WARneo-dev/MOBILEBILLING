package com.ss.mobile.billing.controller;

import com.ss.mobile.billing.service.ConnectionDB;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/api/v1/meterReadingCount/report")
public class MeterReadingCountReportController {
    @Autowired
    private ConnectionDB connectionDB;

    @GetMapping({"/monthWiseData"})
    public ResponseEntity<?> getMeterReadingMonthWiseData(@RequestParam(required = false) String divisionId, @RequestParam(required = false) String subDivisionId, @RequestParam(required = false) String meterReaderId, @RequestParam(required = false) String month, @RequestParam(required = false) String year, @RequestParam(required = false) @DateTimeFormat(pattern = "dd/MM/yyyy") Date requestDate) throws Exception {
        Map<String, Object> response = new HashMap<>();
        PreparedStatement pstmt = null;
        ResultSet rset = null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        try {
            if (requestDate == null || requestDate.toString().isEmpty()) {
                if (month == null || month.trim().isEmpty() || year == null || year.trim().isEmpty()) {
                    Calendar calendar = Calendar.getInstance();
                    int calenderMonth = calendar.get(2);
                    month = "" + (calenderMonth + 1);
                    year = "" + calendar.get(1);
                }

                if (month.length() < 2) {
                    month = "0" + month;
                }
            }
            StringBuilder query = new StringBuilder();

            query.append("SELECT BT.MTR_READER_ID AS meterReaderId ,MD.FULLNAME AS meterReaderName, ");
            query.append("COUNT(DISTINCT(BT.ACCOUNT_NO)) AS billCount ");
            query.append("FROM BILL_PRINT_DETAILS_T BT ");
            query.append("JOIN MOBILE_USER_DETAILS MD ON BT.MTR_READER_ID = MD.USERNAME ");
            query.append("AND MD.ROW_STATUS=1 AND MD.ACTIVE_STATUS=1 ");
            query.append("WHERE 1=1 ");
            query.append("AND BT.SMART_MTR_FLAG IN ('POS', 'PRE') ");
            if (month != null && !month.trim().isEmpty() || year != null && !year.trim().isEmpty()) {
                query.append(" AND TO_CHAR(BT.CREATE_DATE, 'MM') = ").append(month);
                query.append(" AND TO_CHAR(BT.CREATE_DATE, 'YYYY') = ").append(year);
            }

            query.append(" AND BT.RECORD_STATUS = 1 ");
            if (requestDate != null && !requestDate.toString().isEmpty()) {
                query.append(" AND TRUNC(BT.CREATE_DATE) = DATE('").append(sdf.format(requestDate)).append("')");
            }

            if (meterReaderId != null && !meterReaderId.trim().isEmpty()) {
                query.append(" AND BT.MTR_READER_ID = '").append(meterReaderId).append("' ");
            }

            if (subDivisionId != null && !subDivisionId.trim().isEmpty()) {
                query.append(" AND BT.OFFICE_ID = '100-").append(subDivisionId).append("' ");
            } else if (divisionId != null && !divisionId.trim().isEmpty()) {
                query.append(" AND BT.OFFICE_ID IN (SELECT ID FROM OFFICE_MASTER WHERE parentoffice_id = '100-").append(divisionId).append("') ");
            }
            query.append(" GROUP BY BT.MTR_READER_ID,MD.FULLNAME");

            System.out.println("Query: " + query);
            Connection connection = this.connectionDB.getConnectionPMBDB();
            pstmt = connection.prepareStatement(query.toString());
            rset = pstmt.executeQuery();
            List<Map<String, Object>> dataList = new ArrayList();
            if (rset != null) {
                while(rset.next()) {
                    Map<String, Object> readerData = new HashMap();
                    readerData.put("meterReaderId", rset.getString("meterReaderId"));
                    readerData.put("meterReaderName", rset.getString("meterReaderName"));
                    readerData.put("billCount", rset.getInt("billCount"));
                    dataList.add(readerData);
                }

                this.connectionDB.close();
                System.out.println("Data fetched successfully. Total records: " + dataList.size());
            }

            response.put("status", "SUCCESS");
            response.put("message", "Data fetched successfully");
            response.put("data", dataList);
            return new ResponseEntity(response, HttpStatus.OK);

        } catch (Exception e) {
            System.out.println("## Exception At Meter Reader Month Wise Report: " + e.getMessage());
            e.printStackTrace();
            response.put("status", "ERROR");
            response.put("message", "Error while fetching data: " + e.getMessage());
            response.put("data", new ArrayList());
            return new ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
        } finally {
            try {
                if (rset != null) {
                    rset.close();
                }

                if (pstmt != null) {
                    pstmt.close();
                }
            } catch (Exception e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }

        }
    }
}
