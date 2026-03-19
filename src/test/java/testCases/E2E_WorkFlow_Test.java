package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.ProductDetailsPage;
import pageObjects.SearchResultsPage;
import testBase.BaseClass;
import utilities.PriceUtils;

public class E2E_WorkFlow_Test extends BaseClass {

    @Test
    public void testSearchAndAddProductToCart() {
        logger.info("Starting E2E Workflow Test: Search, Add to Cart, and Validate");

        try {
            // Step 1: Open e-commerce website
            logger.info("Step 1: Open the e-commerce website");
            driver.get("https://www.example-ecommerce-store.com"); // Placeholder URL as requested per scenario
            
            HomePage homePage = new HomePage(driver);
            Assert.assertTrue(homePage.isSearchBoxDisplayed(), "Search box is not displayed!");

            // Step 2: Search for a product
            logger.info("Step 2: Search for a product");
            String searchKeyword = "Shoes";
            homePage.searchProduct(searchKeyword);

            // Step 3: Verify search results are displayed
            logger.info("Step 3: Verify search results are displayed");
            SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
            boolean isResultsDisplayed = searchResultsPage.isSearchResultsDisplayed() || searchResultsPage.getProductsCount() > 0;
            Assert.assertTrue(isResultsDisplayed, "Search results were not displayed or empty.");

            // Step 4: Select the first product
            logger.info("Step 4: Select the first product from results");
            searchResultsPage.selectFirstProduct();

            // Step 5: Add product to cart
            logger.info("Step 5: View details and add product to cart");
            ProductDetailsPage detailsPage = new ProductDetailsPage(driver);
            
            String expectedProductName = detailsPage.getProductName();
            String expectedProductPriceStr = detailsPage.getProductPrice();
            double expectedUnitPrice = PriceUtils.extractPrice(expectedProductPriceStr);
            logger.info("Selected Product: " + expectedProductName + " | Price: " + expectedUnitPrice);

            detailsPage.clickAddToCart();

            // Step 6: Navigate to Cart
            logger.info("Step 6: Navigate to cart page");
            detailsPage.navigateToCart();

            // Step 7: Validate product details in cart
            logger.info("Step 7: Validate product details in cart");
            CartPage cartPage = new CartPage(driver);

            // Validation 1: Product Name Matches
            String actualProductName = cartPage.getProductName();
            Assert.assertTrue(actualProductName.contains(expectedProductName) || expectedProductName.contains(actualProductName), 
                "Product name mismatch! Expected: " + expectedProductName + ", Actual: " + actualProductName);
            logger.info("Validation Passed: Product Name");

            // Validation 2: Product Price is correct
            double actualUnitPrice = PriceUtils.extractPrice(cartPage.getProductPrice());
            Assert.assertEquals(actualUnitPrice, expectedUnitPrice, "Product price mismatch in cart!");
            logger.info("Validation Passed: Product Price");

            // Validation 3: Quantity is correct
            int quantity = Integer.parseInt(cartPage.getProductQuantity());
            Assert.assertTrue(quantity >= 1, "Quantity should be at least 1");
            logger.info("Validation Passed: Quantity is " + quantity);

            // Validation 4: Discount applied (Optional soft check or explicit based on actual site)
            if (cartPage.isDiscountDisplayed()) {
                logger.info("Validation Passed: Discount is applied correctly (Element displayed)");
            } else {
                logger.info("Note: No discount displayed for this item.");
            }

            // Validation 5: Total amount calculation
            double actualTotalAmount = PriceUtils.extractPrice(cartPage.getTotalAmount());
            boolean isTotalCorrect = PriceUtils.validateTotalCalculation(actualUnitPrice, quantity, actualTotalAmount);
            Assert.assertTrue(isTotalCorrect, "Total amount calculation is incorrect!");
            logger.info("Validation Passed: Total amount calculation (" + actualTotalAmount + ")");

            logger.info("E2E Workflow Test Completed Successfully!");

        } catch (Exception e) {
            logger.error("Test failed due to an exception: " + e.getMessage());
            Assert.fail("Test execution failed: " + e.getMessage());
        }
    }
}
