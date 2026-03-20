package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    //Product (just check presence)
    @FindBy(xpath = "//div[contains(@class,'itemContainer')]")
    WebElement product;

    //Price
    @FindBy(xpath = "(//span[contains(text(),'₹')])[1]")
    WebElement price;

    //Place Order button
    @FindBy(xpath = "//div[contains(text(),'PLACE ORDER')]")
    WebElement placeOrder;
    
    @FindBy(xpath="//div[@class='welcome-header']")
    WebElement headerWelcome;

    //Check product displayed
    public boolean isProductDisplayed() {
        try {
            waitUtils.waitForVisibility(product);
            return product.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    //Get price
    public String getPrice() {
        waitUtils.waitForVisibility(price);
        return price.getText();
    }

    //Click Place Order
    public void clickPlaceOrder() {
        waitUtils.waitForClick(placeOrder);
        placeOrder.click();
        System.out.println("Clicked Place Order");
    }
    
    public void validateMsg() {
    	boolean msg = headerWelcome.isDisplayed();
    	System.out.println(msg);
    }
}