package TestScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import GenericUtility.DriverUtility;
import GenericUtility.FileUitility;
import GenericUtility.ListernerImplentaion;

@Listeners(ListernerImplentaion.class)
public class InvalidLoginTest {
	
	@Test(groups = "RegressionTesting" )
	public void invalidLoginTest() throws IOException {
		// Read Data from Property FIle
				FileUitility Fu = new FileUitility();
				String BROWSER = Fu.GetDataFromPropertyFile("browser");
				String URL = Fu.GetDataFromPropertyFile("url");
				String INVALIDUSERNAME = Fu.GetDataFromPropertyFile("invalidusername");
				String INVALIDPASSWORD = Fu.GetDataFromPropertyFile("invalidpassword");
		//launch Browser

				GenericUtility.WebdriverUtility Wu = new GenericUtility.WebdriverUtility();
				Wu.launchBrosweRuntimePoly(BROWSER);

				// 6.implicit wait
				Wu.WaitforPageToLoad();
				DriverUtility.getDriver().get(URL);

				// 7.login
				ObjectRepository.LoginPage Lp = new ObjectRepository.LoginPage(DriverUtility.getDriver());
				Lp.getUsernameedit().sendKeys(INVALIDUSERNAME);
				Lp.getPasswordedit().sendKeys(INVALIDPASSWORD);
				Lp.getLoginBtn().click();

				//verify
			String Errormessage =Lp.getErrorMessage().getText();
			if (Errormessage.contains("internal error")) {
				Assert.assertTrue(true, "verified");
				Reporter.log(Errormessage, true);
			} else {
				Assert.assertTrue(false, "Not verified");
				Reporter.log(Errormessage, true);
			}
			}
		
	}


