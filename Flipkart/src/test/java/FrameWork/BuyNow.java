package FrameWork;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import PomPages.HomPomPage;
import PomPages.ProductPomPage;
import UtilityClasses.Utilities;

public class BuyNow {

	@Test
	public void flipkart() throws InterruptedException, IOException {

		Utilities util = new Utilities();

		util.launchTheBrowser("chrome");

		util.maximizeTheWidow();

		util.implicitWait(10);

		util.navigateToUrl("https://www.flipkart.com/");

		HomPomPage hPage = new HomPomPage(util.driver);

		hPage.getCrossMark().click();

		WebElement search = hPage.getSearchTf();
		search.sendKeys("mobile");

		Actions act = new Actions(util.driver);
		act.moveToElement(search).keyDown(Keys.ENTER).keyUp(Keys.ENTER).build().perform();

		ProductPomPage prodPg = new ProductPomPage(util.driver);
		prodPg.getProdName().click();

		Set<String> allWinId = util.fetchAllWindowsId();

		for (String winId : allWinId) {

			util.switchWindow(winId);
			
			String title = util.getTitleOfWebpage();

			WebElement buy = prodPg.getBuyNow();

			Thread.sleep(3000);
			
			if (title.contains("vivo T4 Lite 5G (64 GB Storage, 4 GB RAM) ")) {
				buy.click();
			}
		}

			Thread.sleep(3000);
			
			TakesScreenshot tsk=(TakesScreenshot)util.driver;
			
			File src = tsk.getScreenshotAs(OutputType.FILE);
			
			File dest = new File("./screenshs/qsp.png");

			FileUtils.copyFile(src, dest);
			
			util.switchToParentWind();
			
			util.quitBrowser();
		
	}
}
