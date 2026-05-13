package RamojiRaoYendluri.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class Listners extends BaseTest implements ITestListener {
	
	ExtentReports extent =ExtentReporting.getReportObject();
	//ExtentTest test;
	ThreadLocal<ExtentTest> extentTest= new ThreadLocal<ExtentTest>();
	@Override
	 public void onTestStart(ITestResult result) 
	 {
		   ExtentTest test=extent.createTest(result.getMethod().getMethodName());
		    extentTest.set(test);
	 }
	@Override
    public void onTestSuccess(ITestResult result) 
	{
		    extentTest.get().log(Status.PASS, "TestPassed");
		
		  }

	@Override
		  public void onTestFailure(ITestResult result)
	{
		extentTest.get().fail(result.getThrowable());
		try {
			driver=(WebDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		String filepath = null;
		try {
			filepath = getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			e.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());
		
		
	}
	@Override
		  public void onTestSkipped(ITestResult result) 
	{
		  extentTest.get().skip(result.getThrowable());
	}
		
		  public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
		  }
		  @Override
		  public void onTestFailedWithTimeout(ITestResult result) 
		  {
		    onTestFailure(result);
		  }

		  @Override
		  public void onStart(ITestContext context)
		  {
			  
		  }
		  @Override
		  public void onFinish(ITestContext context) {
		    extent.flush();
		  }
		}



