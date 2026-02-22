package seleniumsession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class QuitVsClose {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		
		String title = driver.getTitle();
		System.out.println(title);
		
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		//driver.quit();
		//NoSuchSessionException: SessionId is null. Using WebDriver after calling quit()?
		driver.close();
		//driver will have same session id but it will be invalid or expired
		//System.out.println(driver.getTitle());
		// org.openqa.selenium.NoSuchSessionException: invalid session id
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		System.out.println(driver.getTitle());
		//A new sessionid will be provided to the browser and it will print title.
		
		

	}

}
