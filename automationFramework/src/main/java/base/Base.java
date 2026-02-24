package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import pages.LoginPage;

public class Base {
	
	protected WebDriver driver;
	protected LoginPage loginPG;
	
//	Public getter for driver
	
	public WebDriver getDriver() {
		return driver;
	}
	
	
//	Browser Step before each test
	@BeforeMethod
	@Parameters("browser")
	public void setUp(@Optional("chrome")String browser) {
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			
		}else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		
//		Initializing Page Object
		loginPG = new LoginPage(driver);
		
		
		
		
	}

//	Close browser after each test
	@AfterMethod
	public void tearDown() {
		if(driver != null) {
			driver.quit();
		}
	}
	
	
					
	
	
	
	

}
