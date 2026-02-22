package seleniumsession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationMethod {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		System.out.println(driver.getTitle());
		
		driver.navigate().to("https://www.amazon.com");
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		//this will navigate back to google
		System.out.println(driver.getTitle());
		
		driver.navigate().forward();
		//this will navigate forward to amazon
		System.out.println(driver.getTitle());
		
		/*
		 * difference between navigate().to() and get() method in selenium get() method
		 * is a synonym of to() method to() method is internally calling get() method
		 * to() method is overloaded
		 */
		// Session Id is generated when we launch the browser first time
	}

}
