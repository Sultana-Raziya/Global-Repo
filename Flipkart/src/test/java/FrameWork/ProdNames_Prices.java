package FrameWork;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ProdNames_Prices {
	@Test
	public void get() {
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.amazon.in/s?k=laptops");

		List<WebElement> products = driver.findElements(
		    By.xpath("//div[@data-component-type='s-search-result']")
		);

		for (WebElement product : products) {

		    try {
		        String productName = product.findElement(
		            By.xpath(".//h2//span")
		        ).getText();

		        String price = product.findElement(
		            By.xpath(".//span[@class='a-price-whole']")
		        ).getText();

		        System.out.println("Product: " + productName);
		        System.out.println("Price: ₹" + price);
		        System.out.println("----------------------");

		    } catch (NoSuchElementException e) {
		        System.out.println("Product name or price unavailable");
		    }
		}

		driver.quit();
	}
	
}


