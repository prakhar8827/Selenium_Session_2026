package seleniumsession;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class BrowserUtil {
	
	private WebDriver driver;
	
	/**
	 * This is used to initialize the driver on the basis of given browser name : chrome, firefox, edge, safari
	 * @param browserName
	 * @return it returns the driver
	 */
	public WebDriver initDriver(String browserName) {
		
		switch(browserName.trim().toLowerCase()) {
		
		case "chrome":
			driver = new ChromeDriver();
			break;
			
		case "firefox":
			driver = new FirefoxDriver();
			break;
			
		case "edge":
			driver = new EdgeDriver();
			break;
			
		default:
			System.out.println("please pass the right browser name...");
			throw new BrowserException("===INVALID BROWSER===");
		}
		return driver;
	}
	
	public String getPageTitle() {
		String title = driver.getTitle();
		System.out.println("Page title is :"+title);
		return title;
	}
	
	public String getPageUrl() {
		String pageUrl = driver.getCurrentUrl();
		System.out.println("Page Url is :"+pageUrl);
		return pageUrl;
	}
	
	public void closeBrowser() {
		if(driver!=null) {
			driver.close();
		}
	}
	
	public void quitBrowser() {
		if(driver!=null) {
			driver.quit();
		}
	}
	
	public void launchURL(String url) {
		nullCheck(url);
		lengthCheck(url);
		httpCheck(url);
		driver.get(url);
	}

    public void launchURL(URL url) {
		
	  String appUrl = String.valueOf(url);
	    nullCheck(appUrl);
	    lengthCheck(appUrl);
	    httpCheck(appUrl);
		driver.navigate().to(url);
	}

    
    private void lengthCheck(String value) {
		if(value.length()==0) {
			System.out.println("Value cannot be blank.."+value);
			throw new BrowserException("===Empty Value===");	
		}
	}
    
    private void nullCheck(String value) {
		if(value == null) {
			System.out.println("Value cannot be null.."+value);
			throw new BrowserException("===Value is null===");	
		}
	}
	
	private void httpCheck(String urlValue) {
		if(urlValue.indexOf("http")!=0) {
			System.out.println("http is missing in the url..."+urlValue);
			throw new BrowserException("===http is missing===");
		}
	}
    
}
