package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtils;

public class BasePage {
	
	WebDriver driver;
	WaitUtils waitUtils;
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		waitUtils = new WaitUtils(driver);
	}
	
	public void switchToNewTab() {

	    String parent = driver.getWindowHandle();

	    for (String win : driver.getWindowHandles()) {
	        if (!win.equals(parent)) {
	            driver.switchTo().window(win);
	            break;
	        }
	    }
	}
	
}
