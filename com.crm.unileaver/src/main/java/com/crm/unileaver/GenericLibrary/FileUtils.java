package com.crm.unileaver.GenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtils {
	public String readDataFromProperty(String Key) throws IOException {
		FileInputStream fis=new FileInputStream(Ipathconstants.filepath);
		Properties p=new Properties();
		p.load(fis);
		String data=p.getProperty(Key);
		return data;
		
		
		
	}
	public String readDataFromExcel(String sheetName,int rowNum,int cellNum)  throws IOException {
	FileInputStream fis=new FileInputStream(Ipathconstants.excelpath);
	Workbook wb=WorkbookFactory.create(fis);
	org.apache.poi.ss.usermodel.Sheet sheet= wb.getSheet(sheetName);
	
	DataFormatter formatter=new DataFormatter();
	String value=formatter.formatCellValue(sheet.getRow(rowNum).getCell(cellNum));
	return value;
	

}
}