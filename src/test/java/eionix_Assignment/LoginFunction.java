package eionix_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginFunction extends PleaseWait {

	WebDriver driver;

	public LoginFunction(WebDriver driver) {
		super(driver);
		this.driver = driver;

	}

	By username = By.cssSelector("[name=\"username\"]");
	By password = By.cssSelector("[name=\"password\"]");
	By login = By.cssSelector("[type=\"submit\"]");
	By errorMsg = By.xpath("//p[text()='Invalid credentials']");

	public void isLoginFieldDisplay() {

		driver.findElement(username).isDisplayed();
		driver.findElement(password).isDisplayed();

	}

	public boolean isErrorDisplayForInvalidLogin(String user,String pass) {
		waitForElement(username);
		driver.findElement(username).sendKeys(user);
		driver.findElement(password).sendKeys(pass);
		driver.findElement(login).click();

		return driver.findElement(errorMsg).isDisplayed(); 
		
	}

	public boolean isLoginSuccess(String user,String pass) {
		waitForElement(username);
		driver.findElement(username).clear();
		driver.findElement(password).clear();
		driver.findElement(username).sendKeys(user);
		driver.findElement(password).sendKeys(pass);
		driver.findElement(login).click();

		return driver.getCurrentUrl()
				.contains("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
	}
}
