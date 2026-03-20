package testCases;

import pageObjects.ProductPage;
import org.testng.annotations.Test;
import testBase.BaseClass;

public class ProductPageTest extends BaseClass{

	@Test
	public void testProduct() {
		ProductPage pp = new ProductPage(driver);
		pp.selectSize();
		pp.clickAddToBag();
		pp.openCartPage();
	}
	
}
