package GenericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;



public class WebdriverUtility {
	
	 public WebDriver driver = null;
	 
	 public void WaitforPageToLoad() {
			//implicitly wait		
		 DriverUtility.getDriver().manage().window().maximize();
		 DriverUtility.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
	 public void launchBrosweRuntimePoly(String BROWSER) {
		 WebDriver driver;
		 if (BROWSER.equals("chrome")) {
		 	 driver = new ChromeDriver();			
		 }else if (BROWSER.equals("firefox")) {
		 	driver = new FirefoxDriver();			
		 }else if (BROWSER.equals("edge")) {
		 	driver = new EdgeDriver();			
		 }else {
		 	driver = new ChromeDriver();
		 }
		 DriverUtility.setDriver(driver);
		
	}
	 public WebDriver getDriver() {
			return driver;
		}
		 

}
