package testCases;

import org.testng.annotations.Test;

import pageObjects.CartPage;
import testBase.BaseClass;

public class CartPageTest extends BaseClass {

	@Test
	public void testCart() {
		
		CartPage cp = new CartPage(driver);
		cp.getCartProductName();
		cp.getCartProductPrice();
		cp.getQuantity();
		cp.isDiscountDisplayed();
		
	}
	
}
