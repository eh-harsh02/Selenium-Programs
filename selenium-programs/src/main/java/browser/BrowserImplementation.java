package browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserImplementation {
	
	public WebDriver launchBrowser() {
		WebDriver driver = new ChromeDriver();
		driver.get("http://uitestingplayground.com/");
		driver.manage().window().maximize();
		return driver;
	}
}
