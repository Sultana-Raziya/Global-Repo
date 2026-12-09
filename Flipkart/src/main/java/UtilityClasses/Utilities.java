package UtilityClasses;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class Utilities {

	public WebDriver driver = null;

	// launch the browser
	public void launchTheBrowser(String browser) {
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new SafariDriver();
		}
	}

	// maximize the window
	public void maximizeTheWidow() {
		driver.manage().window().maximize();
	}

	// implicit wait
	public void implicitWait(long sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}

	// navigate to appln
	public void navigateToUrl(String url) {
		driver.get(url);
	}

	// fetch the title of webpage
	public String getTitleOfWebpage() {
		return driver.getTitle();
	}

	// get all window Id
	public Set<String> fetchAllWindowsId() {
		return driver.getWindowHandles();
	}

	// get parent window Id
	public String fetchParentWindowId() {
		return driver.getWindowHandle();
	}

	// switch to another window
	public void switchWindow(String windId) {
		driver.switchTo().window(windId);
	}
	
	public void switchToParentWind() {
		driver.switchTo().defaultContent();
	}

	// quit the browser
	public void quitBrowser() {
		driver.quit();
	}

}