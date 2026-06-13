package tests;

import utils.ExtentReport;
import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

public class extentionForErJunit implements 
										     BeforeAllCallback, BeforeEachCallback, TestWatcher, AfterAllCallback
{

	@Override
	public void beforeAll(ExtensionContext context) {
		ExtentReport.getInstance();
	}

	@Override
	public void afterAll(ExtensionContext context) throws Exception {
		
		ExtentReport.flushReport();
	}

	@Override
	public void beforeEach(ExtensionContext context) throws Exception {
		String testName = context.getDisplayName();
		ExtentReport.createTest(testName);
	}
	
	@Override
	public void testSuccessful(ExtensionContext context) {
		ExtentReport.testPassed("Test passed " + context.getDisplayName());
	}
	@Override
	public void testFailed(ExtensionContext context, Throwable cause) {
		ExtentReport.testFailure(cause);
	}
	
}
