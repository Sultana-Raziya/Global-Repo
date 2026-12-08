package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath= "//h1[contains(text(),'Accounts Overview')]")
	private WebElement VerifyLogin;
	
	@FindBy(xpath = "//h1[contains(text(),'Welcome')]")
	private WebElement RegisterMsg;

	public WebElement getRegisterMsg() {
		return RegisterMsg;
	}

	public WebElement getVerifyLogin() {
		return VerifyLogin;
	}

	public void setVerifyLogin(WebElement verifyLogin) {
		VerifyLogin = verifyLogin;
	}

	
	

}
