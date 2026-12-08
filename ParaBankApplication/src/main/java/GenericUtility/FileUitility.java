package GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUitility {
	
	public String GetDataFromPropertyFile(String keyword) throws IOException {
		FileInputStream fis = new FileInputStream("./resouces/config.properties");
		Properties pobj = new Properties();
	     pobj.load(fis);
	     String value= pobj.getProperty(keyword);
		 return value;
		
	}
	

}
