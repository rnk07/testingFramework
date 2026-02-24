package utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryMechanism implements IRetryAnalyzer {

	private int retryCount = 0;
	private static final int maxRetry = 0;
	
	@Override
	public boolean retry(ITestResult result) {
	
		if(retryCount <maxRetry) {
			retryCount++;
			 System.out.println("Retrying test " + result.getName() + " (" + retryCount + "/" + maxRetry + ")");
			return true; //retrying
		}
		return false; //stop Retrying
	}
	
	

}
