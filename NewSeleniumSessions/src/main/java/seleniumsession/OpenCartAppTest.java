package seleniumsession;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;

public class OpenCartAppTest {

	public static void main(String[] args) {

		BrowserUtil brUtil = new BrowserUtil();
		WebDriver driver = brUtil.initDriver("firefox");
		
		//brUtil.launchURL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		URL url;
		try {
			url = new URL("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
			brUtil.launchURL(url);
		} catch (MalformedURLException e) {
			System.out.println("http is missing");
			e.printStackTrace();
			throw new RuntimeException("https is missing"); 
		}
		
		
		
		String accTitle = brUtil.getPageTitle();
		if(accTitle.equals("Account Login")) {
			System.out.println("title is correct---Pass");
		}else {
			System.out.println("title is not correct---fail");
		}
		
		String accUrl = brUtil.getPageUrl();
		if(accUrl.contains("route=account/login")) {
			System.out.println("login page url is correct---Pass");
		}else {
			System.out.println("login page url is not correct---Fail");
		}
		
		brUtil.quitBrowser();
	}

}
