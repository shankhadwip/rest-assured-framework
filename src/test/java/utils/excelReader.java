package utils;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class excelReader {

	
	public static Object[][] readExcelFIle(String filePath, String sheetName) {
		
		List <Object[]> data = new ArrayList<>();
		
		System.out.println("Looking for a file at location: " + filePath);
		
		try {
			FileInputStream file = new FileInputStream(filePath);
			Workbook workbook = new XSSFWorkbook(file);
			Sheet sheet =  workbook.getSheet(sheetName);
			
			System.out.println("Reading data from sheet: " + sheetName);
			
			int totalRows = sheet.getLastRowNum();
			int totalColumns  = sheet.getRow(0).getLastCellNum();
			
			for(int i =1; i<= totalRows; i++) {
			Row row = sheet.getRow(i);
			Object[ ]rowData = new Object[totalColumns];
			
			for(int j=0; j< totalColumns;j++) {
				rowData[j] = getCellValueAsString(row.getCell(j));
			}
			data.add(rowData);
		}
			workbook.close();
			file.close();
			
	}catch (Exception e) {
        System.out.println("Excel read failed: " + e.getMessage());
        e.printStackTrace();
		
	}
		return data.toArray(new Object[0][]);
		
	
	
}
	private static String getCellValueAsString(Cell cell) {
		if(cell == null) return "";
		switch (cell.getCellType()) {
        case STRING:  return cell.getStringCellValue().trim();
        case NUMERIC:
            double val = cell.getNumericCellValue();
            if (val == Math.floor(val)) return String.valueOf((int) val);
            return String.valueOf(val);
        case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
        case BLANK:   return "";
        default:      return "";
    }
	}
}
