package seleniumsession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowser {
	
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String browser = "chrome";
		
		switch(browser.trim().toLowerCase()) {
		case "chrome":
		    driver = new ChromeDriver();
		    break;
		case "firefox":
		     driver = new FirefoxDriver();
		     break;
		default:
		     System.out.println("please pass correct browser..."+browser);
		     throw new RuntimeException("Invalid Browser");
		}
		
		driver.get("https://www.google.com/");
		String title = driver.getTitle();
		System.out.println(title);
		
		//Checkpoint
		if(title.equals("Google")) {
			System.out.println("Script Pass");
		}
		else {
			System.out.println("Script Failed");
		}
		
		//Close Browser
		driver.quit();


	}

}
