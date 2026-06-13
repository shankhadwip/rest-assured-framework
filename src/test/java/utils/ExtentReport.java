package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {

	private static ExtentReports extent;
	private static  ExtentTest extentTest;
	
	public static ExtentReports getInstance() {
		
		if(extent == null) {
			
			String reportPath = "reports/ApiTestReport.html";
			ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
			extent = new ExtentReports();
			extent.attachReporter(reporter);
			 extent.setSystemInfo("Environment", "QA");
	            extent.setSystemInfo("Tester",      "Shankhadwip");
	            extent.setSystemInfo("API",          "reqres.in");
	        
			
		}
		return extent;
	}
	
	public static void createTest(String testName) {
		
	   extentTest = extent.createTest(testName);
	}
	public static void testPassed(String message) {
		extentTest.pass(message);
	}
	public static void testFailure(Throwable throwable) {
		extentTest.fail(throwable);
	}
	 public static void flushReport() {
         {
            extent.flush();
        }
  }
	
}
