package sessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser {
	
	static WebDriver driver;
	public static void main(String[] args) {
	
	driver = new ChromeDriver();
	driver.get("https://www.facebook.com/");
	System.out.println(driver.getTitle());
	
	driver.findElement(By.id("email")).sendKeys("Kareman");
	}
}
