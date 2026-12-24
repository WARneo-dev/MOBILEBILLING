package com.ss.mobile.billing.controller;

import com.ss.mobile.billing.service.ConnectionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/meterReader/report")
public class MeterReaderReportController {

	@Autowired
	private ConnectionDB connectionDB;

	/**
	 * API to fetch meter reader wise month wise data with bill details
	 * Returns JSON response with meter reader information and billing statistics
	 */
	@GetMapping("/monthWiseData")
	public ResponseEntity<?> getMeterReaderWiseMonthWiseData(
			@RequestParam(required = false) String divisionId,
			@RequestParam(required = false) String subDivisionId,
            @RequestParam(required = false) String meterReaderId,
			@RequestParam(required = false) String month,
			@RequestParam(required = false) String year,
            @RequestParam(required = false) @DateTimeFormat(pattern = "dd/MM/yyyy") Date requestDate) throws Exception {

		Map<String, Object> response = new HashMap<>();
		PreparedStatement pstmt = null;
		ResultSet rset = null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		try {

            if(requestDate == null || requestDate.toString().isEmpty()) {
                // Use provided month and year, or default to current month/year
                if (month == null || month.trim().isEmpty() || year == null || year.trim().isEmpty()) {
                    Calendar calendar = Calendar.getInstance();
                    month = "" + (calendar.get(Calendar.MONTH) + 1);
                    year = "" + calendar.get(Calendar.YEAR);
                }

                if (month.length() < 2) {
                    month = "0" + month;
                }
            }

			// Query to fetch meter reader wise data with billing statistics
            StringBuilder query = new StringBuilder();

            query.append("SELECT A.METER_READER_ID AS meterReaderId, ");
            query.append("M.FULLNAME AS meterReaderName, ");
            query.append("A.ONL_MU AS onlMu, ");
            query.append("A.OFF_MU AS oflMu, ");
            query.append("A.NA AS na, ");
            query.append("A.NR as nr, ");
            query.append("A.IDF as idf, ");
            query.append("A.RDF as rdf, ");
            query.append("(A.ONL_MU + A.OFF_MU + A.NA + A.NR + A.IDF + A.RDF) AS totalCount ");
            query.append("FROM ( ");

            query.append("SELECT METER_READER_ID, ");
            query.append("SUM(CASE WHEN BILL_MOD = 'ONL' AND BILL_BASIS = 'MU' THEN 1 ELSE 0 END) AS ONL_MU, ");
            query.append("SUM(CASE WHEN BILL_MOD = 'OFL' AND BILL_BASIS = 'MU' THEN 1 ELSE 0 END) AS OFF_MU, ");
            query.append("SUM(CASE WHEN BILL_BASIS = 'NA' THEN 1 ELSE 0 END) AS NA, ");
            query.append("SUM(CASE WHEN BILL_BASIS = 'NR' THEN 1 ELSE 0 END) AS NR, ");
            query.append("SUM(CASE WHEN BILL_BASIS = 'IDF' THEN 1 ELSE 0 END) AS IDF, ");
            query.append("SUM(CASE WHEN BILL_BASIS = 'RDF' THEN 1 ELSE 0 END) AS RDF ");
            query.append("FROM ONL_OFL_BILL_DETAILS_T ");
            query.append("WHERE 1=1 ");
            if(month != null && !month.trim().isEmpty() || year != null && !year.trim().isEmpty()){
                query.append("AND BILLMONTH = ").append(month);
                query.append(" AND BILLYEAR = ").append(year);
            }

            query.append(" AND RECORD_STATUS = 1 ");
            if(requestDate!=null && !requestDate.toString().isEmpty()){
                query.append(" AND TRUNC(BLISSUE_DT) = DATE('").append(sdf.format(requestDate)).append("')");
            }

            if (meterReaderId != null && !meterReaderId.trim().isEmpty()) {
                query.append(" AND METER_READER_ID = '").append(meterReaderId).append("' ");
            }
            if (subDivisionId != null && !subDivisionId.trim().isEmpty()) {
                query.append(" AND OFFICE_ID = '100-").append(subDivisionId).append("' ");
            } else if (divisionId != null && !divisionId.trim().isEmpty()) {
                query.append(" AND OFFICE_ID IN (SELECT ID FROM OFFICE_MASTER WHERE parentoffice_id = '100-").append(divisionId).append("') ");
            }
            query.append(" GROUP BY METER_READER_ID ");

            query.append(") A ");
            query.append("JOIN MOBILE_USER_DETAILS M ");
            query.append("ON A.METER_READER_ID = M.USERNAME ");
            query.append("AND M.ROW_STATUS = 1");

			System.out.println("Query: " + query);

			Connection connection = connectionDB.getConnectionPMBDB();
			pstmt = connection.prepareStatement(query.toString());
			rset = pstmt.executeQuery();

			List<Map<String, Object>> dataList = new ArrayList<>();

			if (rset != null) {
				while (rset.next()) {
					Map<String, Object> readerData = new HashMap<>();
					readerData.put("meterReaderId", rset.getString("meterReaderId"));
					readerData.put("meterReaderName", rset.getString("meterReaderName"));
					readerData.put("oflMu", rset.getInt("oflMu"));
					readerData.put("onlMu", rset.getInt("onlMu"));
					readerData.put("na", rset.getInt("na"));
					readerData.put("nr", rset.getInt("nr"));
					readerData.put("idf", rset.getInt("idf"));
					readerData.put("rdf", rset.getInt("rdf"));
					readerData.put("totalCount", rset.getInt("totalCount"));

					dataList.add(readerData);
				}
				connectionDB.close();
				System.out.println("Data fetched successfully. Total records: " + dataList.size());
			}

			response.put("status", "SUCCESS");
            			response.put("message", "Data fetched successfully");
			response.put("data", dataList);

			return new ResponseEntity<>(response, HttpStatus.OK);

		} catch (Exception e) {
			System.out.println("## Exception At Meter Reader Month Wise Report: " + e.getMessage());
			e.printStackTrace();
			response.put("status", "ERROR");
			response.put("message", "Error while fetching data: " + e.getMessage());
			response.put("data", new ArrayList<>());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			try {
				if (rset != null)
					rset.close();
				if (pstmt != null)
					pstmt.close();
			} catch (Exception e) {
				System.out.println("Error closing resources: " + e.getMessage());
			}
		}
	}
}
