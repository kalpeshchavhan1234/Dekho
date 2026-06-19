package eionix_Assignment;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class Listener_S implements ITestListener {

	ExtentReports report = Utility_Box.getReport();
	ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest test1 = report.createTest(result.getMethod().getMethodName());
		test.set(test1);
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		test.get().pass("Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {

		test.get().fail(result.getThrowable());

		WebDriver driver = null; 
		try {
			result.getTestClass().getRealClass().getField("driver").get(result.getInstance());

		} catch (Exception e) { 
			e.printStackTrace();
		}
		try {

			String path = Utility_Box.screenshot(driver, result.getMethod().getMethodName());
			test.get().addScreenCaptureFromPath(path);
		} catch (Exception e) {

			e.printStackTrace(); 
		}

	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}

}
