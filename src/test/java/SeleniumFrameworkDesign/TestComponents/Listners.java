package SeleniumFrameworkDesign.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import SeleniumFrameworkDesign.resources.ExtentReporter;

public class Listners extends BaseTest implements ITestListener {

	ExtentReports extent = ExtentReporter.getReporterObject();
	ExtentTest test;
	ThreadLocal<ExtentTest> extentTestThread = new ThreadLocal();

	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
		extentTestThread.set(test);

	}

	public void onTestSuccess(ITestResult result) {
		extentTestThread.get().log(Status.PASS, "Test passed");

	}

	public void onTestFailure(ITestResult result) {
		extentTestThread.get().fail(result.getThrowable());

		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		String path = null;
		try {
			path = getScreenshot(result.getMethod().getMethodName(), driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		extentTestThread.get().addScreenCaptureFromPath(path, result.getMethod().getMethodName());

	}

	public void onFinish(ITestContext context) {
		extent.flush();
	}

}
