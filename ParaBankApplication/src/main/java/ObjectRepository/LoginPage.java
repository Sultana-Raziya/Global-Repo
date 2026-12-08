package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	//find elements by FindBy annotation
		@FindBy(name="username")
		private WebElement usernameedit;
		
		@FindBy(name="password")
		private WebElement passwordedit;
		
		@FindBy(xpath="//input[@value='Log In']")
		private WebElement loginBtn;
		
		@FindBy(xpath = "//p[contains(text(),'An internal error has occurred and has been logged.')]")
		private WebElement ErrorMessage;
		
		 public LoginPage(WebDriver driver) {
			PageFactory.initElements(driver,this);
			
		}

		 public WebElement getUsernameedit() {
			 return usernameedit;
		 }

		 public WebElement getPasswordedit() {
			 return passwordedit;
		 }

		 public WebElement getLoginBtn() {
			 return loginBtn;
		 }

		 public WebElement getErrorMessage() {
			 return ErrorMessage;
		 }

		 
	
	

}
