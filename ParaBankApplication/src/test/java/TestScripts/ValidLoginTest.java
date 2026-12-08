package TestScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.DriverUtility;
import GenericUtility.FileUitility;
import GenericUtility.ListernerImplentaion;
import ObjectRepository.HomePage;
@Listeners(ListernerImplentaion.class)
public class ValidLoginTest {

	@Test(groups = "SmokeTesting" )
	public void validLoginTest() throws IOException {

		// Read Data from Property FIle
		FileUitility Fu = new FileUitility();
		String BROWSER = Fu.GetDataFromPropertyFile("browser");
		String URL = Fu.GetDataFromPropertyFile("url");
		String USERNAME = Fu.GetDataFromPropertyFile("username");
		String PASSWORD = Fu.GetDataFromPropertyFile("password");
		
		//launch Browser
		GenericUtility.WebdriverUtility Wu = new GenericUtility.WebdriverUtility();
		Wu.launchBrosweRuntimePoly(BROWSER);

		// 6.implicit wait
		Wu.WaitforPageToLoad();
		DriverUtility.getDriver().get(URL);

		// 7.login
		ObjectRepository.LoginPage Lp = new ObjectRepository.LoginPage(DriverUtility.getDriver());
		Lp.getUsernameedit().sendKeys(USERNAME);
		Lp.getPasswordedit().sendKeys(PASSWORD);
		Lp.getLoginBtn().click();

		// verify
		HomePage hp = new HomePage(DriverUtility.getDriver());
		String AccountOverview = hp.getVerifyLogin().getText();
		if (AccountOverview.contains("Accounts Overview")) {
			Assert.assertTrue(true, " verified");
		} else {
			Assert.assertTrue(false, " verified");
		}
		// Assert.assertTrue(AccountOverview, );
		// System.out.println("verified");

	}

}
