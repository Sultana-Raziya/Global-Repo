package UtilityClasses;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataReadingClassEx {
	public static void main(String[] args) throws Exception {
		
		FileInputStream fis = new FileInputStream("employees.xlsx");

		Workbook workbook = new XSSFWorkbook(fis);

		Sheet sheet = workbook.getSheetAt(0);

		for (Row row : sheet) {
		    for (Cell cell : row) {
		        System.out.print(cell.toString() + " ");
		    }
		    System.out.println();
		}

		workbook.close();
		fis.close();
	}
}
