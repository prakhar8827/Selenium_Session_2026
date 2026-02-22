package seleniumsession;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchBrowser {

	public static void main(String[] args) {
		//lanuch browser
		//ChromeDriver driver = new ChromeDriver();
		FirefoxDriver driver = new FirefoxDriver();
		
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
