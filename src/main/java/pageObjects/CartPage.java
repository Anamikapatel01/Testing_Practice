package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[contains(@class,'cart')]//h1 | //div[contains(@class,'cart')]//a")
    WebElement cartProductName;

    @FindBy(xpath = "//span[contains(@class,'price')]")
    WebElement cartProductPrice;

    @FindBy(xpath = "//input[@value='1'] | //span[contains(@class,'qty')]")
    WebElement quantity;

    @FindBy(xpath = "//span[contains(text(),'discount') or contains(@class,'discount')]")
    WebElement discount;

    @FindBy(xpath = "//span[contains(text(),'total') or contains(@class,'total')]")
    WebElement totalAmount;

    public String getCartProductName() {
        return cartProductName.getText();
    }

    public String getCartProductPrice() {
        return cartProductPrice.getText();
    }

    public String getQuantity() {
        return quantity.getText();
    }

    public boolean isDiscountDisplayed() {
        try {
            return discount.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getTotalAmount() {
        return totalAmount.getText();
    }
}