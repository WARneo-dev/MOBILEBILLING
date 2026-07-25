package com.ss.mobile.billing.excel;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReportExporter {

	private XSSFWorkbook workbook;
	private XSSFSheet sheet;
	private List<Map<String, String>> dataList;
	private String[] headings;
	private String topHeader; 
	
	public ExcelReportExporter(List<Map<String, String>> dataList, String headings[], String topHeader) {
		this.dataList = dataList;
		this.headings = headings;
		this.topHeader = topHeader; 
		workbook = new XSSFWorkbook();
		sheet = workbook.createSheet("DATA SHEET");
	}
	
	
	private void writeHeaderRow()
	{
		  XSSFFont headerFont = workbook.createFont();
		  headerFont.setColor(IndexedColors.WHITE.index);
		  CellStyle headerCellStyle = sheet.getWorkbook().createCellStyle();
		  // fill foreground color ...
		  headerCellStyle.setFillForegroundColor(IndexedColors.GREY_50_PERCENT.index);
		  // and solid fill pattern produces solid grey cell fill
		  headerCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		  headerCellStyle.setFont(headerFont);
		  headerCellStyle.setAlignment(HorizontalAlignment.CENTER);
			  
		XSSFRow row = sheet.createRow(1);
		XSSFCell cell = null;
		for(int i=0; i < headings.length; i++)
		{
		   cell = row.createCell(i);
		   cell.setCellValue(headings[i]);
		   cell.setCellStyle(headerCellStyle);
		   //sheet.autoSizeColumn(i);
		   sheet.setColumnWidth(i,25*256);
		}
	}
	private void writeDataRows() {
		XSSFRow row = null;
		XSSFCell cell = null;

//		   String office="";
		for(int i=0; i < dataList.size(); i++)
		{
	 		row = sheet.createRow(i+2);
	 		Map<String,String> rowData =   dataList.get(i);
	 		
	 		String err="N";
	   		String s="";
	   		double d=0;
	 		
	 		for(int j=0; j < headings.length; j++)
	 		{
	 			s="";
	   			d=0;
	   			err="N";
	   			try
	   			{
	   				s=rowData.get(headings[j]).toString();
	   				d=Double.parseDouble(rowData.get(headings[j]).toString());
	   			}
	   			catch(Exception e)
	   			{
	   				err="Y";
	   			}
			
	   			if(err.equals("N"))
	   			{
	   				if(headings[j].equals("SCNO") || headings[j].equals("ACCOUNT_NO") || headings[j].equals("METER_READER_ID") || headings[j].equals("LONGITUDE") || headings[j].equals("LATITUDE"))
		 			   {
	   					cell = row.createCell(j);
		   				cell.setCellValue(""+rowData.get(headings[j]));
		   				//sheet.autoSizeColumn(i);
						   sheet.setColumnWidth(i,25*256);
		 			   }
	   			else {
	   				cell = row.createCell(j);
	   				cell.setCellType(CellType.NUMERIC);
	   				long x = 0;
	   				try {
	   					BigDecimal bd = new BigDecimal(""+rowData.get(headings[j]));
	   					x = bd.setScale(0,RoundingMode.HALF_EVEN).longValue();
	   				}
	   				catch(Exception e) {
	   					x = 0;
	   				}
	   				cell.setCellValue(x);
	   			//sheet.autoSizeColumn(i);
					   sheet.setColumnWidth(i,25*256);
	   			}
 		   
	   			}
	   			else
	   			{
	   				cell = row.createCell(j);
	   				cell.setCellValue(""+rowData.get(headings[j]));
	   				//sheet.autoSizeColumn(i);
					   sheet.setColumnWidth(i,25*256);
	   			}
//	 			try
//	 			{
//	 				cell = row.createCell(j);
//	 				cell.setCellValue(rowData.get(headings[j]));
//	 				//sheet.autoSizeColumn(j);
//	 				sheet.setColumnWidth(j,25*256);
//	 	 	    	
// 			
//	 			}
//	 			catch(Exception e)
//	 			{
//	 				e.printStackTrace();
//	 				cell = row.createCell(j);
//	 				cell.setCellValue("");
//	 				//sheet.autoSizeColumn(j);
//	 				sheet.setColumnWidth(j,25*256);
//	 	 	    	
//	 			}
	 			
	 		}
		}
	}
	
	public void exportExcelFile(HttpServletResponse response) throws IOException {
		
	 
		//  writeTopHeader();
		 
		
		writeHeaderRow();
		writeDataRows();
		ServletOutputStream stream = response.getOutputStream();
		workbook.write(stream);
		workbook.close();
		stream.close();
	}
}
