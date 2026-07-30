package com.ss.mobile.billing.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.service.ConnectionDB;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/meterReader")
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
			@RequestParam(required = false) String month,
			@RequestParam(required = false) String year) throws Exception {

		Map<String, Object> response = new HashMap<>();
		PreparedStatement pstmt = null;
		ResultSet rset = null;

		try {
			// Use provided month and year, or default to current month/year
			if (month == null || month.trim().isEmpty() || year == null || year.trim().isEmpty()) {
				Calendar calendar = Calendar.getInstance();
				month = "" + (calendar.get(Calendar.MONTH) + 1);
				year = "" + calendar.get(Calendar.YEAR);
			}

			if (month.length() < 2) {
				month = "0" + month;
			}

			// Query to fetch meter reader wise data with billing statistics
			String query = "SELECT "
					+ " bd.METER_READER_ID as meterReaderId, "
					+ " (SELECT name FROM office_master WHERE id IN "
					+ "   (SELECT parentoffice_id FROM office_master WHERE id=bd.office_id)) as division, "
					+ " (SELECT name FROM office_master WHERE id=bd.office_id) as subDivision, "
					+ " bd.METER_READER_NAME as meterReaderName, "
					+ " SUM(CASE WHEN bd.BILL_BASIS='OFL' THEN 1 ELSE 0 END) as oflMu, "
					+ " SUM(CASE WHEN bd.BILL_BASIS='ONL' THEN 1 ELSE 0 END) as onlMu, "
					+ " SUM(CASE WHEN bd.BILL_MOD='NA' AND bd.BILL_BASIS='ONL' THEN 1 ELSE 0 END) as onlNa, "
					+ " SUM(CASE WHEN bd.BILL_MOD='NR' AND bd.BILL_BASIS='ONL' THEN 1 ELSE 0 END) as onlNr, "
					+ " SUM(CASE WHEN bd.BILL_MOD='IDF' AND bd.BILL_BASIS='ONL' THEN 1 ELSE 0 END) as onlIdf, "
					+ " SUM(CASE WHEN bd.BILL_MOD='RDF' AND bd.BILL_BASIS='ONL' THEN 1 ELSE 0 END) as onlRdf, "
					+ " SUM(CASE WHEN bd.BILL_MOD='MC' AND bd.BILL_BASIS='ONL' THEN 1 ELSE 0 END) as onlMc, "
					+ " COUNT(bd.ID) as totalBilled "
					+ " FROM ONL_OFL_BILL_DETAILS_T bd "
					+ " WHERE bd.BILLMONTH=" + month + " AND bd.BILLYEAR=" + year
					+ " AND bd.RECORD_STATUS=1 ";

			if (subDivisionId != null && subDivisionId.trim().length() > 0) {
				query += " AND bd.office_id = '100-" + subDivisionId + "' ";
			} else if (divisionId != null && divisionId.trim().length() > 0) {
				query += " AND bd.office_id IN (SELECT ID FROM OFFICE_MASTER WHERE parentoffice_id = '100-"
						+ divisionId + "') ";
			}

			query += " GROUP BY bd.METER_READER_ID, bd.office_id, bd.METER_READER_NAME "
					+ " ORDER BY division, subDivision, meterReaderName";

			System.out.println("Query: " + query);

			Connection connection = connectionDB.getConnectionPMBDB();
			pstmt = connection.prepareStatement(query);
			rset = pstmt.executeQuery();

			List<Map<String, Object>> dataList = new ArrayList<>();

			if (rset != null) {
				while (rset.next()) {
					Map<String, Object> readerData = new HashMap<>();
					readerData.put("meterReaderId", rset.getString("meterReaderId"));
					readerData.put("meterReaderName", rset.getString("meterReaderName"));
					readerData.put("division", rset.getString("division"));
					readerData.put("subDivision", rset.getString("subDivision"));
					readerData.put("oflMu", rset.getInt("oflMu"));
					readerData.put("onlMu", rset.getInt("onlMu"));
					readerData.put("onlNa", rset.getInt("onlNa"));
					readerData.put("onlNr", rset.getInt("onlNr"));
					readerData.put("onlIdf", rset.getInt("onlIdf"));
					readerData.put("onlRdf", rset.getInt("onlRdf"));
					readerData.put("onlMc", rset.getInt("onlMc"));
					readerData.put("totalBilled", rset.getInt("totalBilled"));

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

	/**
	 * API to fetch meter reader wise month wise data with division and subdivision
	 * filters Optional parameters allow filtering by specific division or
	 * subdivision
	 */
	@GetMapping("/filtered")
	public ResponseEntity<?> getMeterReaderDataFiltered(
			@RequestParam(required = false) String divisionId,
			@RequestParam(required = false) String subDivisionId,
			@RequestParam(required = false) String meterReaderId,
			@RequestParam(required = false) String month,
			@RequestParam(required = false) String year) throws Exception {

		Map<String, Object> response = new HashMap<>();
		PreparedStatement pstmt = null;
		ResultSet rset = null;

		try {
			// Use provided month and year, or default to current month/year
			if (month == null || month.trim().isEmpty() || year == null || year.trim().isEmpty()) {
				Calendar calendar = Calendar.getInstance();
				month = "" + (calendar.get(Calendar.MONTH) + 1);
				year = "" + calendar.get(Calendar.YEAR);
			}

			if (month.length() < 2) {
				month = "0" + month;
			}

			String query = "SELECT "
					+ " bd.METER_READER_ID as meterReaderId, "
					+ " (SELECT name FROM office_master WHERE id IN "
					+ "   (SELECT parentoffice_id FROM office_master WHERE id=bd.office_id)) as division, "
					+ " (SELECT name FROM office_master WHERE id=bd.office_id) as subDivision, "
					+ " bd.METER_READER_NAME as meterReaderName, "
					+ " SUM(CASE WHEN bd.BILL_BASIS='OFL' THEN 1 ELSE 0 END) as oflMu, "
					+ " SUM(CASE WHEN bd.BILL_BASIS='ONL' THEN 1 ELSE 0 END) as onlMu, "
					+ " SUM(CASE WHEN bd.BILL_MOD='NA' AND bd.BILL_BASIS='ONL' THEN 1 ELSE 0 END) as onlNa, "
					+ " SUM(CASE WHEN bd.BILL_MOD='NR' AND bd.BILL_BASIS='ONL' THEN 1 ELSE 0 END) as onlNr, "
					+ " SUM(CASE WHEN bd.BILL_MOD='IDF' AND bd.BILL_BASIS='ONL' THEN 1 ELSE 0 END) as onlIdf, "
					+ " SUM(CASE WHEN bd.BILL_MOD='RDF' AND bd.BILL_BASIS='ONL' THEN 1 ELSE 0 END) as onlRdf, "
					+ " SUM(CASE WHEN bd.BILL_MOD='MC' AND bd.BILL_BASIS='ONL' THEN 1 ELSE 0 END) as onlMc, "
					+ " COUNT(bd.ID) as totalBilled "
					+ " FROM ONL_OFL_BILL_DETAILS_T bd "
					+ " WHERE bd.BILLMONTH=" + month + " AND bd.BILLYEAR=" + year
					+ " AND bd.RECORD_STATUS=1 ";

			if (meterReaderId != null && meterReaderId.trim().length() > 0) {
				query += " AND bd.METER_READER_ID = '" + meterReaderId + "' ";
			} else if (subDivisionId != null && subDivisionId.trim().length() > 0) {
				query += " AND bd.office_id = '100-" + subDivisionId + "' ";
			} else if (divisionId != null && divisionId.trim().length() > 0) {
				query += " AND bd.office_id IN (SELECT ID FROM OFFICE_MASTER WHERE parentoffice_id = '100-"
						+ divisionId + "') ";
			}

			query += " GROUP BY bd.METER_READER_ID, bd.office_id, bd.METER_READER_NAME "
					+ " ORDER BY division, subDivision, meterReaderName";

			System.out.println("Query: " + query);

			Connection connection = connectionDB.getConnectionPMBDB();
			pstmt = connection.prepareStatement(query);
			rset = pstmt.executeQuery();

			List<Map<String, Object>> dataList = new ArrayList<>();

			if (rset != null) {
				while (rset.next()) {
					Map<String, Object> readerData = new HashMap<>();
					readerData.put("meterReaderId", rset.getString("meterReaderId"));
					readerData.put("meterReaderName", rset.getString("meterReaderName"));
					readerData.put("division", rset.getString("division"));
					readerData.put("subDivision", rset.getString("subDivision"));
					readerData.put("oflMu", rset.getInt("oflMu"));
					readerData.put("onlMu", rset.getInt("onlMu"));
					readerData.put("onlNa", rset.getInt("onlNa"));
					readerData.put("onlNr", rset.getInt("onlNr"));
					readerData.put("onlIdf", rset.getInt("onlIdf"));
					readerData.put("onlRdf", rset.getInt("onlRdf"));
					readerData.put("onlMc", rset.getInt("onlMc"));
					readerData.put("totalBilled", rset.getInt("totalBilled"));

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
			System.out.println("## Exception At Meter Reader Filtered Report: " + e.getMessage());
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
