package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	 public RegisterPage(WebDriver driver) {
			PageFactory.initElements(driver,this);
			
		}

	//find elements by FindBy annotation
			@FindBy(id ="customer.firstName")
			private WebElement FirstNameEdit;
			
			@FindBy(id ="customer.lastName")
			private WebElement LastNameEdit;
			
			@FindBy(id ="customer.address.street")
			private WebElement AddressEdit1;

			@FindBy(id ="customer.address.city")
			private WebElement CityEdit;
			

			@FindBy(id ="customer.address.state")
			private WebElement StateEdit;
			

			@FindBy(id ="customer.address.zipCode")
			private WebElement ZipcodeEdit;
			

			@FindBy(id ="customer.phoneNumber")
			private WebElement PhoneNumEdit;
			

			@FindBy(id ="customer.ssn")
			private WebElement SSNEdit;

			@FindBy(id ="customer.username")
			private WebElement UserNameEdit;
			

			@FindBy(id ="customer.password")
			private WebElement PasswordEdit;
			
			@FindBy(id ="repeatedPassword")
			private WebElement ConfirmPasswordEdit;
			
			
			
			@FindBy(xpath ="//input[@value='Register']")
			private WebElement RegisterBtn;

			public WebElement getRegisterBtn() {
				return RegisterBtn;
			}

			public WebElement getFirstNameEdit() {
				return FirstNameEdit;
			}

			public WebElement getLastNameEdit() {
				return LastNameEdit;
			}

			public WebElement getAddressEdit1() {
				return AddressEdit1;
			}

			public WebElement getCityEdit() {
				return CityEdit;
			}

			public WebElement getStateEdit() {
				return StateEdit;
			}

			public WebElement getZipcodeEdit() {
				return ZipcodeEdit;
			}

			public WebElement getPhoneNumEdit() {
				return PhoneNumEdit;
			}

			public WebElement getSSNEdit() {
				return SSNEdit;
			}

			public WebElement getUserNameEdit() {
				return UserNameEdit;
			}

			public WebElement getPasswordEdit() {
				return PasswordEdit;
			}

			public WebElement getConfirmPasswordEdit() {
				return ConfirmPasswordEdit;
			}

			
			
			
			
			
			
			
			
			
			
}
