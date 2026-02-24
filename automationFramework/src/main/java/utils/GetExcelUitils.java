package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class GetExcelUitils {

	
	public static Object[][] getExcelData(String filePath, String sheetName) throws IOException {
		System.out.println(filePath);
		FileInputStream file = new FileInputStream(filePath);
		
		Workbook workbook = new XSSFWorkbook(file);
		
		Sheet sheet = workbook.getSheet(sheetName);
		
		int rowCount =sheet.getPhysicalNumberOfRows();
		int colCount = sheet.getRow(0).getPhysicalNumberOfCells();
		System.out.println(rowCount+","+colCount);
		
		Object[][] data = new Object[rowCount-1][colCount];
		
		
		for(int i =1;i <rowCount;i++) {
			Row row = 	sheet.getRow(i);
			
			
			for(int j =0; j<colCount;j++) {
				Cell cell = row.getCell(j);
				
				
				
				DataFormatter formatter = new DataFormatter();
				data[i-1][j] = formatter.formatCellValue(cell);
					
			}
		}
		
		
		workbook.close();
		file.close();
		return data;
		
		
	}
	
	
	
	
	
}
