package PomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomPomPage {

	// declare
	@FindBy(name = "q")
	private WebElement searchTf;

	@FindBy(xpath = "//span[text()='✕']")
	private WebElement crossMark;

	// initilize
	public HomPomPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// utilize
	public WebElement getSearchTf() {
		return searchTf;
	}

	public WebElement getCrossMark() {
		return crossMark;
	}

}
