package tests;
import org.testng.ITestResult;
import org.testng.ITestContext;
import org.testng.ITestListener;
import utils.ExtentReport;
import java.util.*;

public class TestListener implements ITestListener {

	
	@Override
	public void onStart(ITestContext context) {
		
	   ExtentReport.getInstance();
	   System.out.println("Listerner is initiated");
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		Object[] params = result.getParameters(); 
		
		testName = (params != null && params.length>0)?
					testName + " " + Arrays.deepToString(params) :
					testName;
			
		ExtentReport.createTest(testName);
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		ExtentReport.testPassed("Test Passed " + result.getMethod().getMethodName());
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		ExtentReport.testFailure(result.getThrowable());
	}
	
	@Override
	public void onFinish(ITestContext context) {
		ExtentReport.flushReport();
		System.out.println("Test Report Generated");
	}
	
}
