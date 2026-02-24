package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

	
//	wait for visibility
	
	public static WebElement waitForVisibility(WebDriver driver, WebElement ele, int timeOutSeconds) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutSeconds));
		
		return wait.until(ExpectedConditions.visibilityOf(ele));
		
	}
	
	
//	wait for Clickable
	
	public static WebElement waitForClickable(WebDriver driver, WebElement ele, int timeOutSeconds) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutSeconds));
		
		return wait.until(ExpectedConditions.elementToBeClickable(ele));
		
	}
	
	
	
}
