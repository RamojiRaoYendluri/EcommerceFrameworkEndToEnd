package RamojiRaoYendluri.TestComponents;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporting {
	
	    public static ExtentReports getReportObject()
	    {

	        String path = System.getProperty("user.dir")
	                + "//extentreport//index.html";

	        ExtentSparkReporter reporter =
	                new ExtentSparkReporter(path);

	        reporter.config().setReportName("WebAutomation Results");

	        reporter.config().setDocumentTitle("Test Results");

	        ExtentReports extent = new ExtentReports();

	        extent.attachReporter(reporter);

	        extent.setSystemInfo("Tester", "Ramoji Rao");

	        return extent;
	    }
	}

