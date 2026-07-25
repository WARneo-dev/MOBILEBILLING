package com.ss.mobile.billing.resources;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DashboardDefaults {

	public Map<String, String> getDayWiseCountMap() {
		Map<String, String> dayWiseCountMap = new HashMap<String, String>();
		dayWiseCountMap.put("MU", "0");
		dayWiseCountMap.put("NA", "0");
		dayWiseCountMap.put("NR", "0");
		dayWiseCountMap.put("IDF", "0");
		dayWiseCountMap.put("RDF", "0");
		dayWiseCountMap.put("CDF", "0");
		dayWiseCountMap.put("MC", "0");

		return dayWiseCountMap;

	}

	public Map<String, String> getMonthWiseCountMap() {
		Map<String, String> monthWiseCountMap = new HashMap<String, String>();
		monthWiseCountMap.put("MU", "0");
		monthWiseCountMap.put("NA", "0");
		monthWiseCountMap.put("NR", "0");
		monthWiseCountMap.put("IDF", "0");
		monthWiseCountMap.put("RDF", "0");
		monthWiseCountMap.put("CDF", "0");
		monthWiseCountMap.put("MC", "0");

		return monthWiseCountMap;

	}

	public static String getOffices(String office, Connection connectionPMBDB) {

		PreparedStatement pstmt1;
		ResultSet rset1;
		String officeIds = "";
		List<Object> subdivisions = new ArrayList<>();
		try {

			String subdivisionsQry = "SELECT ID FROM OFFICE_MASTER WHERE ID IN (SELECT ID FROM OFFICE_MASTER START WITH  ID='"
					+ office
					+ "' CONNECT BY PRIOR ID=PARENTOFFICE_ID) AND OFFICETYPE_ID=(SELECT ID FROM OFFICE_TYPE_M WHERE TYPE='SUBDIV' AND RECORD_STATUS='1') AND RECORD_STATUS='1'";
			pstmt1 = connectionPMBDB.prepareStatement(subdivisionsQry);
			rset1 = pstmt1.executeQuery();

			if (!rset1.next()) {

				subdivisionsQry = "SELECT ID FROM OFFICE_MASTER WHERE ID IN (SELECT ID FROM OFFICE_MASTER START WITH  ID='"
						+ office
						+ "' CONNECT BY PRIOR ID=PARENTOFFICE_ID) AND OFFICETYPE_ID=(SELECT ID FROM OFFICE_TYPE_M WHERE TYPE='TESTSUBDIVISION' AND RECORD_STATUS='1') AND RECORD_STATUS='1'";
				pstmt1 = connectionPMBDB.prepareStatement(subdivisionsQry);
				rset1 = pstmt1.executeQuery();
			}

			if (rset1 != null) {
				subdivisions.add(rset1.getString("ID"));

				while (rset1.next()) {
					subdivisions.add(rset1.getString("ID"));
				}
				System.out.println(subdivisions);
			}

			if (subdivisions != null && subdivisions.size() > 0) {
				for (int i = 0; i < subdivisions.size(); i++) {
					if (i == 0) {
						officeIds += " '" + subdivisions.get(i) + "' ";
					} else {
						officeIds += " ,'" + subdivisions.get(i) + "' ";
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return officeIds;
	}

}
