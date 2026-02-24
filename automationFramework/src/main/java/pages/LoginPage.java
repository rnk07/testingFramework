package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

	public WebDriver driver;
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
//	Page objects
	
	private By userNameInput = By.cssSelector("input#.username");
	private By passwordInput = By.cssSelector("input#password");
	private By submitBtn = By.cssSelector("button#submit");
	

	
	
	public void login(String username, String password) {
		type(userNameInput, username);
		type(passwordInput,password);
		click(submitBtn);
	}
	
	
}
