package eionix_Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIM_Page extends PleaseWait {

	WebDriver driver;

	public PIM_Page(WebDriver driver) {
		super(driver);
		this.driver = driver;

	}

	By clickPim = By.linkText("PIM");
	By clickAdd = By.xpath("//button[contains(.,'Add')]");

	By firstName = By.cssSelector("[name=\"firstName\"]");
	By middleName = By.cssSelector("[name=\"middleName\"]");
	By lastName = By.cssSelector("[name=\"lastName\"]");
	By empID = By.xpath("//label[contains(text(),'Employee Id')]/following::input[1]");
	By checkB = By.xpath("//p[contains(.,'Create Login Details')]/following :: span[1]");
	By username = By.xpath("//label[contains(text(),'Username')]/following::input[1]");
	By password = By.xpath("//input[@type=\"password\"]");
	By cPassword = By.xpath("//input[@type=\"password\"]/following::input");
	By save = By.cssSelector("[type=\"submit\"]");
	By succesMsg = By.xpath("//p[contains(.,'Successfully Saved')]"); 

	public void clickPIM() {
		waitForElement(clickPim);
		driver.findElement(clickPim).click();
	}

	public void addEmployee(String firstN, String middleN, String lastN, String empId) {
		waitForElement(clickAdd);
		driver.findElement(clickAdd).click();
		driver.findElement(firstName).sendKeys(firstN);
		driver.findElement(middleName).sendKeys(middleN); 
		driver.findElement(lastName).sendKeys(lastN);
	//	driver.findElement(empID).clear();
		driver.findElement(empID).sendKeys(empId);
	}

	public void createLogindetails(String userN,String pass,String cPass) {
//waitForElement(checkB);
		driver.findElement(checkB).click();
		driver.findElement(username).sendKeys(userN);
		driver.findElement(password).sendKeys(pass);
		driver.findElement(cPassword).sendKeys(cPass);
		driver.findElement(save).click();

	}
public String isUserAdded() {
	
 String msg=driver.findElement(succesMsg).getText();
return msg;
}
}
