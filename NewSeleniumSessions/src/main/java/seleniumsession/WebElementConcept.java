package seleniumsession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {

	static WebDriver driver;
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		//1. 
		//driver.findElement(By.id("input-email")).sendKeys("tom@gmail.com");
		//driver.findElement(By.id("input-password")).sendKeys("tom@123");
		
		//2.
		//WebElement email = driver.findElement(By.id("input-email"));
		//WebElement password = driver.findElement(By.id("input-password"));
		//email.sendKeys("tom@gmail.com");
		//password.sendKeys("tom@123");
		
		//3.By locator - Object Repository
		//By emailField = By.id("input-email");
		//By passwordField = By.id("input-password");
		
		//WebElement email = driver.findElement(emailField);
		//WebElement password = driver.findElement(passwordField);
		//email.sendKeys("tom@gmail.com");
		//password.sendKeys("tom@123");
		
		//4. By locator + generic function to get the element
		By emailField = By.id("input-email");
		By passwordField = By.id("input-password");
		
		getElement(emailField).sendKeys("tom@gmail.com");
		getElement(passwordField).sendKeys("tom@123");
		
		//5.By locator + generic function to get the element and perform the action
		By emailfield = By.id("input-email");
		By password = By.id("input-password");
		
		//doSendKeys(emailfield, "input-email");
		//doSendKeys(password, "input-password");
		
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
}
