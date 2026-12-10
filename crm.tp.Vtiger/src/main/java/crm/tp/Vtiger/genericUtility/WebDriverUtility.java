package crm.tp.Vtiger.genericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverUtility {
	public WebDriver launchBrowser(String browser) {
		WebDriver driver=null;
		if(browser.equalsIgnoreCase("chrome"))
			driver = new ChromeDriver();
		else if(browser.equalsIgnoreCase("EDGE"))
			driver = new EdgeDriver();
		else if(browser.equalsIgnoreCase("FireFoX"))
			driver = new FirefoxDriver();
		return driver;
	}
	
	public void maxBrowser(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void implicitWait(WebDriver driver,int timeouts) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeouts));
	}
	
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
}
