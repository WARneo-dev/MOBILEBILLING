package com.ss.mobile.billing.excel;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelExporter {

	private XSSFWorkbook workbook;
	private XSSFSheet sheet;
	private List<Object> dataList;
	private String[] headings;
	private String topHeader; 
	
	public ExcelExporter(List<Object> dataList, String headings[], String topHeader) {
		this.dataList = dataList;
		this.headings = headings;
		this.topHeader = topHeader; 
		workbook = new XSSFWorkbook();
		sheet = workbook.createSheet("DATA SHEET");
	}
	
	private void writeTopHeader() {
		  XSSFFont headerFont = workbook.createFont();
		  headerFont.setColor(IndexedColors.WHITE.index);
		  headerFont.setBold(true);
		  CellStyle headerCellStyle = sheet.getWorkbook().createCellStyle();
		  // fill foreground color ...
		     headerCellStyle.setFillForegroundColor(IndexedColors.ROYAL_BLUE.index);
		     
		  // and solid fill pattern produces solid grey cell fill
		  headerCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		  headerCellStyle.setFont(headerFont);
		  headerCellStyle.setAlignment(HorizontalAlignment.CENTER);
		  CellRangeAddress mergedRegion = new CellRangeAddress(0,0,0,headings.length-1);
		 
		  sheet.addMergedRegion(mergedRegion);
		  XSSFRow row = sheet.createRow(0);
		  XSSFCell cell = null;
		  cell = row.createCell(0);
		  cell.setCellValue(topHeader);
		  cell.setCellStyle(headerCellStyle);   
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
		if(dataList!=null) {
		for(int i=0; i < dataList.size(); i++)
		{
	 		row = sheet.createRow(i+2);
	 		Object[] rowData = (Object[]) dataList.get(i);
	 		for(int r=0; r<rowData.length; r++)
	 		{
	 		   if(headings[r].equals("BILLED SCS"))
	 		   {
	 			  cell = row.createCell(r);
 			       cell.setCellType(CellType.NUMERIC);
 			       long x = 0;
 			       try {
 			    	   BigDecimal bd = new BigDecimal(""+rowData[r]);
 			    	   x = bd.setScale(0,BigDecimal.ROUND_HALF_EVEN).longValue();
 			       }
 			       catch(Exception e) {
 			    	   x = 0;
 			       }
			       cell.setCellValue(x);
			     //sheet.autoSizeColumn(i);
				   sheet.setColumnWidth(i,25*256);
		 		   
	 		   }
	 		   else 
	 		   {
	 		   cell = row.createCell(r);
		       cell.setCellValue(""+rowData[r]);
		     //sheet.autoSizeColumn(i);
			   sheet.setColumnWidth(i,25*256);
	 		   }
	 		}
		}
	}
	}
	
	public void exportExcelFile(HttpServletResponse response) throws IOException {
		writeTopHeader();
		writeHeaderRow();
		writeDataRows();
		ServletOutputStream stream = response.getOutputStream();
		workbook.write(stream);
		workbook.close();
		stream.close();
		
	}
}
