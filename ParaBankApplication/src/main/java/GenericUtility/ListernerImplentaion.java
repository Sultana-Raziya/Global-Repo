package GenericUtility;

import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListernerImplentaion implements ITestListener, ISuiteListener{
	
	//implemented ITestlisterner- test level monitor and use its methods - onstart..
	//implemented Isuitelisterner- suite level monitor
	
	//create varible for extentreport for configuration(paths,formatting)details about reports
	public ExtentReports report;
	//create variable for extenttest to create test report
	public ExtentTest test;

	@Override
	public void onStart(ISuite suite) {
		// this works for suite level
		Reporter.log("Suite Execution started...", true);
		//before suite- give configuration details for that do formatting below
		
		//date format
		String date = new Date().toString().replace(" ", "_").replace(":", "-");
		
		//create object of ExtentSparkReporter and store report path in it
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceExtentReport./report" + date +".html");
		
		//give config details for report looking
		spark.config().setDocumentTitle("Document Title");
		spark.config().setReportName("Report");
		spark.config().setTheme(Theme.DARK);
		
		//use object of report and call constructor to pass spark object
		report =new ExtentReports();
		report.attachReporter(spark);
		
		//give system details
		report.setSystemInfo("os", "window-11");
	}

	@Override
	public void onFinish(ISuite suite) {
		//aftersuite
		Reporter.log("Suite Execution Done", true);
		//to close report after complete execution
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		//beforetest
		//fetch method name which is in execution
		System.out.println(result.getName()+"Test execution Started..");
		test = report.createTest(result.getMethod().getMethodName());
		DriverUtility.settest(test);
		DriverUtility.gettest().log(Status.INFO, "Execution of test started");
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		//aftertest
		System.out.println(result.getName()+"Test execution Suceesful..");
		DriverUtility.gettest().log(Status.PASS, "Execution of test sucessful");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(result.getName()+"Test execution failed..");
		DriverUtility.gettest().log(Status.FAIL, "Execution of test Failed");

		//when failed take screenshot and attach with report
		TakesScreenshot ts = (TakesScreenshot)DriverUtility.getDriver();
		String src= ts.getScreenshotAs(OutputType.BASE64);
		DriverUtility.gettest().addScreenCaptureFromBase64String(src, result.getMethod().getMethodName());
		DriverUtility.gettest().log(Status.FAIL, result.getThrowable());	
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println(result.getName()+"Test execution skipped..");
		DriverUtility.gettest().log(Status.SKIP, "Execution of test skipped");

	}
}


