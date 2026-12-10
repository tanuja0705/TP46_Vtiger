package crm.tp.Vtiger.objRepo;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Organizations")
	private WebElement org;
	
	@FindBy(linkText = "Contacts")
	private WebElement contact;
	
	@FindBy(linkText = "Opportunities")
	private WebElement opp;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement logoutIcon;
	
	@FindBy(linkText = "Sign Out")
	private WebElement logout;

	public WebElement getOrg() {
		return org;
	}

	public WebElement getContact() {
		return contact;
	}

	public WebElement getOpp() {
		return opp;
	}

	public WebElement getLogoutIcon() {
		return logoutIcon;
	}

	public WebElement getLogout() {
		return logout;
	}
	
	public void logoutUser(WebDriver driver) throws Exception {
		Actions act = new Actions(driver);
		act.moveToElement(logoutIcon).perform();
		Thread.sleep(2000);
		logout.click();
	}
}
