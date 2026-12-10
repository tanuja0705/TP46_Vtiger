package crm.tp.Vtiger.org;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import crm.tp.Vtiger.genericUtility.FileUtility;
import crm.tp.Vtiger.genericUtility.WebDriverUtility;
import crm.tp.Vtiger.objRepo.HomePage;
import crm.tp.Vtiger.objRepo.LoginPage;

public class CreateOrg_Test {
	public WebDriver driver;
	@Test
	public void createOrg_Name() throws Exception {	
		WebDriverUtility wu = new WebDriverUtility();
		FileUtility fu = new FileUtility();
		// Navigate
		driver = wu.launchBrowser(fu.readDatFromPropertyFile("browser"));
		driver.get(fu.readDatFromPropertyFile("url"));

		// login
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(fu.readDatFromPropertyFile("username"), fu.readDatFromPropertyFile("password"));

		// create product with mandetory
		HomePage hp = new HomePage(driver);
		hp.getOrg().click();

		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();

		driver.findElement(By.name("accountname")).clear();

		Random r = new Random();
		int num = r.nextInt();

		driver.findElement(By.name("accountname")).sendKeys("sdfa" + num);
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();

		// logout
		hp.logoutUser(driver);
		
		// close browser
		Thread.sleep(5000);
		wu.closeBrowser(driver);
	}

	@Test
	public void createOrg_NameWebsite_Test() throws Exception {
		WebDriverUtility wu = new WebDriverUtility();
		FileUtility fu = new FileUtility();
		// Navigate
		driver = wu.launchBrowser(fu.readDatFromPropertyFile("browser"));
		driver.get(fu.readDatFromPropertyFile("url"));

		// login
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(fu.readDatFromPropertyFile("username"), fu.readDatFromPropertyFile("password"));
		
		// create product with mandetory
		driver.findElement(By.linkText("Organizations")).click();

		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();

		driver.findElement(By.name("accountname")).clear();

		Random r = new Random();
		int num = r.nextInt();

		driver.findElement(By.name("accountname")).sendKeys("sdfa" + num);
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();

		// non-mandetory
		driver.findElement(By.name("website")).clear();
		driver.findElement(By.name("website")).sendKeys("https://mvnrepository.com/");

		// logout
		Thread.sleep(3000);
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
		driver.findElement(By.linkText("Sign Out")).click();

		// close browser
		Thread.sleep(5000);
		driver.quit();

	}
}