package eionix_Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PleaseWait {
	WebDriver driver;

	WebDriverWait wait;

	public PleaseWait(WebDriver driver) {

		this.driver = driver;

		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 

	}  

	public void waitForElement(By username){  
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(username));

	} 
	public void waitForAllElement(By element){  

		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(element));

	}

}
