package tests;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.Base;
import utils.GetExcelUitils;

@Listeners(listeners.TestListener.class)
public class loginTest extends Base {

	
	String excelPath ="src/test/resources/userData.xlsx";
	
	
	@Test(dataProvider = "loginUserData", retryAnalyzer = utils.RetryMechanism.class)
	public void loginMethodTest(String username, String password) throws InterruptedException {
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		System.out.println("Login attempted for: "+username);
		loginPG.login(username, password);
		
		
		
	}
	
	
	@DataProvider(name= "loginUserData")
	public Object[][] getLoginUserData() throws IOException {
		return GetExcelUitils.getExcelData(excelPath,"Sheet1");
		
		
	}
	
	

}
