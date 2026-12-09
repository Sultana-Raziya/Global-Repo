package TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.DriverUtility;
import GenericUtility.FileUitility;
import GenericUtility.ListernerImplentaion;
import ObjectRepository.HomePage;
import ObjectRepository.RegisterPage;

@Listeners(ListernerImplentaion.class)
public class RegistrationTest {

	@Test(groups = "SmokeTesting" )
	public void register() throws EncryptedDocumentException, IOException {
		
		
		// Read Data from Property FIle
		FileUitility Fu = new FileUitility();
		String BROWSER = Fu.GetDataFromPropertyFile("browser");
		String URL = Fu.GetDataFromPropertyFile("url");
		
		//launch Browser
		GenericUtility.WebdriverUtility Wu = new GenericUtility.WebdriverUtility();
		Wu.launchBrosweRuntimePoly(BROWSER);

		// 6.implicit wait
		Wu.WaitforPageToLoad();
		DriverUtility.getDriver().get(URL);
		
		//click Regsiter
		DriverUtility.getDriver().findElement(By.linkText("Register")).click();
		
		

		GenericUtility.JavaUtility Ju = new GenericUtility.JavaUtility();
		 int  randomnum=Ju.getRandomNumber();
		//4.read data from excel sheet from Excelutility
		  GenericUtility.ExcelUtility Eu = new GenericUtility.ExcelUtility();
		  RegisterPage Rp = new RegisterPage(DriverUtility.getDriver());
		  
		  String FirstName = Eu.GetDataFromExcelFile("ParaBankRegister", 1, 0) + randomnum;
		  Rp.getFirstNameEdit().sendKeys(FirstName);
		  
		  String LastName = Eu.GetDataFromExcelFile("ParaBankRegister", 1, 1)+ randomnum;
		  Rp.getLastNameEdit().sendKeys(LastName);
		  
		  String Address = Eu.GetDataFromExcelFile("ParaBankRegister", 1, 2)+ randomnum;
		  Rp.getAddressEdit1().sendKeys(Address);
		  
		  String City = Eu.GetDataFromExcelFile("ParaBankRegister", 1, 3)+ randomnum;
		  Rp.getCityEdit().sendKeys(City);
		  
		  String State = Eu.GetDataFromExcelFile("ParaBankRegister", 1, 4)+ randomnum;
		  Rp.getStateEdit().sendKeys(State);
		  
		  String Zipcode = Eu.GetDataFromExcelFile("ParaBankRegister", 1, 5)+ randomnum;
		  Rp.getZipcodeEdit().sendKeys(Zipcode);
		  
		  String Phonenum = Eu.GetDataFromExcelFile("ParaBankRegister", 1, 6)+ randomnum;
		  Rp.getPhoneNumEdit().sendKeys(Phonenum);
		  
		  String SSN = Eu.GetDataFromExcelFile("ParaBankRegister", 1, 7)+ randomnum;
		  Rp.getSSNEdit().sendKeys(SSN);
		  
		  String Username = Eu.GetDataFromExcelFile("ParaBankRegister", 1, 8)+ randomnum;
		  Rp.getUserNameEdit().sendKeys(Username);
		  
		  String Password = Eu.GetDataFromExcelFile("ParaBankRegister", 1, 9)+ randomnum;
		  Rp.getPasswordEdit().sendKeys(Password);
		  
		  String ConfrimPasword = Eu.GetDataFromExcelFile("ParaBankRegister", 1, 10)+ randomnum;
		  Rp.getConfirmPasswordEdit().sendKeys(ConfrimPasword);
		  
		  Rp.getRegisterBtn().click();
		  
		  
		  //Verify
		HomePage Hp = new HomePage(DriverUtility.getDriver());
			String RegisterMsg =Hp.getRegisterMsg().getText();
			if (RegisterMsg.contains(Username)) {
				//Assert.assertTrue(true, "verified");
				Reporter.log(RegisterMsg, true);
			} else {
				
				//Assert.assertTrue(false, "Not verified");
				Reporter.log(RegisterMsg, true);
			}
		  
		  DriverUtility.getDriver().quit();
	}
}
