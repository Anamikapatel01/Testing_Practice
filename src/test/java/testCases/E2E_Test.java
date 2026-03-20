package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.ProductPage;
import testBase.BaseClass;

public class E2E_Test extends BaseClass{

	@Test(groups= {"Sanity"})
	public void allTest() throws InterruptedException {
		
		logger.info("*****End to end testing started*****");
		
		try {
			HomePage hp = new HomePage(driver);
			hp.isSearchBoxDisplayed();
			logger.info("*****Entering product name inside the search box*****");
			hp.searchProduct("shirt");
			hp.clickFirstProduct();
			logger.info("*****Clicked Enter button to get the searched product*****");
			
			hp.switchToNewTab();
			
			ProductPage pp = new ProductPage(driver);
			pp.selectSize();
			logger.info("*****First available size selected*****");
			pp.clickAddToBag();
			logger.info("*****Product is added to cart*****");
			pp.openCartPage();
			logger.info("*****Cart page opened*****");
			
			CartPage cp = new CartPage(driver);
			cp.isProductDisplayed();
			logger.info("*****Product is successfully added to cart validation passed*****");
			cp.getPrice();
			cp.clickPlaceOrder();
			logger.info("*****Place order button clicked*****");
			cp.validateMsg();
		} catch(Exception e) {
			Assert.fail();
		}
		
		logger.info("*****End to end testing completed*****");
	}
	
}
