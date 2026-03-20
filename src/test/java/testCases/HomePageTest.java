package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import testBase.BaseClass;

public class HomePageTest extends BaseClass{

	@Test
	public void testHome() {
		HomePage hp = new HomePage(driver);
		hp.isSearchBoxDisplayed();
		hp.searchProduct("shirt");
		hp.clickFirstProduct();
	}
	
}
