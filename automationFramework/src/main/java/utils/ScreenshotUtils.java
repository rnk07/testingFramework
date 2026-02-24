package utils;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {
	public static void takeScreenshot(WebDriver driver, String testName) {
		
		try {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File srcFile =	 ts.getScreenshotAs(OutputType.FILE);
		
		String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
		String targetPath = System.getProperty("user.dir")+"/screenshots/"+testName+"_"+timestamp+".png";
		
		System.out.println(targetPath);
			FileUtils.copyFile(srcFile, new File(targetPath));
			System.out.println("Screenshot Saved: "+targetPath);
		} catch (IOException e) {
			// TODO: handle exception
			e.printStackTrace();
			System.out.println("Failed to capture screenshot for test: " + testName);
		}
		
	}
}
