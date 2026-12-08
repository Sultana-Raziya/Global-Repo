package GenericUtility;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;


public class DriverUtility {
	//create local driver for parallel execution ,make object to use it
			public static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
			
			//initialise driver
			public static void setDriver(WebDriver driver) {
				DriverUtility.driver.set(driver);
			}
			
			//to get the driver
			public static WebDriver getDriver() {
				return driver.get();
				
			}
			
			public static ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();
			
			//initialise driver
					public static void settest(ExtentTest test) {
						DriverUtility.test.set(test);
					}
					
					//to get the driver
					public static ExtentTest gettest() {
						return test.get();
						
					}
					

}
