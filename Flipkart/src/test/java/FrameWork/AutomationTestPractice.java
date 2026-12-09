package FrameWork;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class AutomationTestPractice {

	@Test
	public void LocateAllEleTest() throws InterruptedException {

		// launch the browser
		WebDriver driver = new ChromeDriver();

		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// maximize the window
		driver.manage().window().maximize();

		// navigate to an appln
		driver.get("https://testautomationpractice.blogspot.com/");

		// identify the nameTF
		driver.findElement(By.cssSelector("input[placeholder='Enter Name']")).sendKeys("selenium");

		// identify the email
		driver.findElement(By.xpath("//input[@maxlength=25]")).sendKeys("seruss1@gmail.com");

		// identify the phone number
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("9876543102");

		// identify the address
		driver.findElement(By.cssSelector("textarea[id='textarea']")).sendKeys("jntu,hyd");

		// identify the gender

		driver.findElement(By.id("female")).click();

		// identify the days
		driver.findElement(By.xpath("//input[@value='sunday']")).click();

		driver.findElement(By.id("monday")).click();

		driver.findElement(By.id("tuesday")).click();

		driver.findElement(By.id("wednesday")).click();

		driver.findElement(By.id("thursday")).click();

		driver.findElement(By.id("friday")).click();

		driver.findElement(By.id("saturday")).click();

		// identify the country
		WebElement countryDropdown = driver.findElement(By.id("country"));
		Select country = new Select(countryDropdown);

		country.selectByValue("australia");

		// identify the colors
		WebElement colorDropdown = driver.findElement(By.id("colors"));
		Select colors = new Select(colorDropdown);

		colors.selectByIndex(5);

		colors.selectByValue("yellow");

		colors.selectByContainsVisibleText("Bl");

		colors.selectByVisibleText("Red");

		// identify the Sorted list
		WebElement sortedDropdown = driver.findElement(By.id("animals"));
		Select sorted = new Select(sortedDropdown);

		sorted.selectByIndex(5);

		sorted.selectByValue("fox");

		sorted.selectByContainsVisibleText("heetah");
		Thread.sleep(3000);

		// pick the date-1:-
		driver.findElement(By.id("datepicker")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement date1 = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("18")));

		date1.click();

		Thread.sleep(3000);

		// pick the date-2:-
		driver.findElement(By.id("txtDate")).click();

		WebElement date2 = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("24")));

		date2.click();

		Thread.sleep(3000);

		// Capture system date
		Date date = new Date();

		// for start date in custom way
		SimpleDateFormat sDF = new SimpleDateFormat("MM/dd/yyyy");
		String startDT = sDF.format(date);

		// for end date we can directly use calender class for how many days
		Calendar cal = sDF.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 30);
		String endDT = sDF.format(cal.getTime());

		// give the date in range
		driver.findElement(By.id("start-date")).sendKeys(startDT);

		driver.findElement(By.id("end-date")).sendKeys(endDT);

		Thread.sleep(3000);

		// click on submit btn
		driver.findElement(By.xpath("(//button[text()='Submit'])[1]")).click();

		// upload the file

		// Alert handles:-

		// simple alert
		driver.findElement(By.id("alertBtn")).click();
		Alert al = driver.switchTo().alert();
		al.accept();

		Thread.sleep(3000);

		// confirmation alert
		driver.findElement(By.id("confirmBtn")).click();
		driver.switchTo().alert().dismiss();

		Thread.sleep(3000);

		// prompt alert
		driver.findElement(By.id("promptBtn")).click();
		Alert value = driver.switchTo().alert();
		value.sendKeys("Anything");
		value.accept();
		Thread.sleep(3000);

		// new tab handling:-
		driver.findElement(By.xpath("//button[text()='New Tab']")).click();
		String parWin = driver.getWindowHandle();
		Set<String> all = driver.getWindowHandles();
		for (String win : all) {
			driver.switchTo().window(win);
			String actualTab = driver.getCurrentUrl();

			if (actualTab.equals("https://www.pavantestingtools.com/")) {
				driver.findElement(By.name("q")).sendKeys("Cypress" + Keys.ENTER);
				break;
			}
		}

		driver.switchTo().window(parWin);

		// popup windows
		driver.findElement(By.id("PopUp")).click();
		String parPopup = driver.getWindowHandle();
		Set<String> allPop = driver.getWindowHandles();
		for (String pop : allPop) {
			driver.switchTo().window(pop);
			String actualTab = driver.getCurrentUrl();

			if (actualTab.equals("https://www.selenium.dev/")) {
				Actions act = new Actions(driver);
				WebElement scroll = driver.findElement(By.xpath("//img[@title='Jenkins']"));
				act.scrollToElement(scroll).click().perform();

				break;
			}
		}

		driver.switchTo().window(parPopup);
		System.out.println(driver.getTitle());

		Actions act1 = new Actions(driver);
		WebElement draggable = driver.findElement(By.id("draggable"));
		WebElement droppable = driver.findElement(By.id("droppable"));

		act1.moveToElement(draggable);
		act1.dragAndDrop(draggable, droppable).perform();
		Thread.sleep(4000);

		// from table fetch the price of any element and click on checkbox

//		driver.findElement(By.linkText("2")).click();

//		Thread.sleep(4000);

		driver.findElement(By.linkText("1")).click();

		String name = "Smartwatch";

		String price = driver.findElement(By.xpath("//td[text()='" + name + "']/following-sibling::td")).getText();
		System.out.println(price);
		// td[text()='Smartwatch']/following-sibling::td/descendant::input[@type='checkbox']

		driver.findElement(By.xpath("//td[text()='" + name + "']/../descendant::input[@type='checkbox']")).click();
		Thread.sleep(4000);

		driver.findElement(By.linkText("3")).click();

		Thread.sleep(4000);
		// quit the browser
		driver.quit();
	}

}
