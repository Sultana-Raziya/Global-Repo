package GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
public String GetDataFromExcelFile(String sheetname , int rownum, int cellnum) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream("./resouces/TestData.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet(sheetname);
        Row row = sheet.getRow(rownum);      
		String data = row.getCell(cellnum).toString();
		System.out.println(data);
       // wb.close();
         return data;
		
	}

}
