package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.WaitHelper;

public class CartPage {
    private WebDriver driver;
    private WaitHelper waitHelper;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[contains(@class,'sc-product-title')] | //div[contains(@class,'cart-item')]//h3")
    private WebElement cartProductName;

    @FindBy(xpath = "//span[contains(@class,'sc-product-price')] | //div[contains(@class,'cart-item-price')]")
    private WebElement cartProductPrice;

    @FindBy(xpath = "//span[contains(@class,'sc-action-quantity')]//span[@class='a-dropdown-prompt'] | //input[contains(@class,'quantity')]")
    private WebElement cartProductQuantity;

    @FindBy(xpath = "//span[@id='sc-subtotal-amount-activecart'] | //div[contains(@class,'cart-subtotal')]//span[contains(@class,'amount')] | //span[contains(text(),'total') or contains(@class,'total')]")
    private WebElement cartTotalAmount;

    @FindBy(xpath = "//span[contains(text(),'discount') or contains(@class,'discount')]")
    private WebElement discount;

    public String getProductName() {
        waitHelper.waitForElementToBeVisible(cartProductName);
        return cartProductName.getText().trim();
    }

    public String getProductPrice() {
        waitHelper.waitForElementToBeVisible(cartProductPrice);
        return cartProductPrice.getText().trim();
    }

    public String getProductQuantity() {
        try {
            waitHelper.waitForElementToBeVisible(cartProductQuantity);
            String qty = cartProductQuantity.getText().trim();
            if (qty.isEmpty()) {
                qty = cartProductQuantity.getAttribute("value");
            }
            return qty;
        } catch (Exception e) {
            return "1"; // default if missing
        }
    }

    public boolean isDiscountDisplayed() {
        try {
            return discount.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getTotalAmount() {
        waitHelper.waitForElementToBeVisible(cartTotalAmount);
        return cartTotalAmount.getText().trim();
    }
}