package PomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPomPage {

	@FindBy(xpath = "//div[contains(text(),'Vivo T4 Lite 5G (Prism')]")
	private WebElement prodName;

	@FindBy(xpath = "//div[text()='Buy now']")
	private WebElement buyNow;

	public ProductPomPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getProdName() {
		return prodName;
	}

	public WebElement getBuyNow() {
		return buyNow;
	}

}
