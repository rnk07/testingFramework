package listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import base.Base;
import utils.ScreenshotUtils;

public class TestListener implements ITestListener {

	

	@Override
	public void onTestFailure(ITestResult result) {
		
//		Get the instance of the class which failed
		Object testClassInstance = result.getInstance();
		
//		Cast the above instance to Base class driver
		Base baseTestClass =(Base)testClassInstance;
		
//		Get the webdriver from base class- here we get it by getter since it is protected in Base
		WebDriver driver = baseTestClass.getDriver();
	
//		Get the name of the test method that failed
		String failedTestName =result.getName();
	
//		Call screenshot method
		ScreenshotUtils.takeScreenshot(driver, failedTestName);
		
	
	}

	
	
	

}
