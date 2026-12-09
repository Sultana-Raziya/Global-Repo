package FrameWork;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {
	public static void main(String[] args) {

		WebDriver d=new ChromeDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.get("https://www.amazon.in/");
		d.findElement(By.xpath("//button[text()='Continue shopping']")).click();
		d.findElement(By.id("twotabsearchtextbox")).sendKeys("samsung phone");
		d.findElement(By.id("nav-search-submit-button")).click();
		
		
		WebElement loc=d.findElement(By.xpath("//span[contains(text(),'Galaxy S25 Ultra 5G')]"
				+ "/ancestor::div[@class='puisg-col-inner']/descendant::span[@class='a-price-whole']"));
		System.out.println(loc.getText());
		d.quit();
		
		
	}
}
