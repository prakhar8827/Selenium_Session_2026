package seleniumsession;

public class TopCastingOptions {

	public static void main(String[] args) {
		
		
		
		//1. Only Chrome Driver
		//ChromeDriver cd = new ChromeDriver();
		
		//WD d = new CD
	    //Valid and recommended
		//Only for local Execution
		//WebDriver driver = new ChromeDriver();
		
		//3. SC d = new CD
		//Valid but not recommended
		//SearchContext driver = new ChromeDriver();
		
		//4. WD d = new RWD()
		//Valid and recommended: remote execution
		//Used when we have to execute testcase in remote machine, cloud, aws, grid
		//WebDriver driver = new RemoteWebDriver(remoteAddress, capabilities);
		
		//5. SC d = new RWD()
		//Valid but not recommended
		//SearchContext driver = new RemoteWebDriver(remoteAddress, capabilities);
		
		//6. RWD d = new CD()
		//local
		//valid and recommended
		//RemoteWebDriver driver = new ChromeDriver();
		
		//7. Chromium d = new CD()
		//local
		//valid and not recommended : Works only for Chrome based browsers : Chrome/edge
		//ChromiumDriver driver = new ChromeDriver();
		//driver = new EdgeDriver();
		
		
	}
}
