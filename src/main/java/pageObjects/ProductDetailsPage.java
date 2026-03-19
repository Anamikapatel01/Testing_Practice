package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.WaitHelper;

public class ProductDetailsPage {
    private WebDriver driver;
    private WaitHelper waitHelper;

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[@id='title'] | //h1[contains(@class,'product-title')]")
    private WebElement productName;

    @FindBy(xpath = "//span[contains(@class,'price') and contains(text(), '₹')] | //span[contains(@class,'a-price-whole')]")
    private WebElement productPrice;

    @FindBy(xpath = "//button[@id='add-to-cart-button'] | //button[contains(text(), 'Add to Cart')]")
    private WebElement addToCartButton;

    @FindBy(xpath = "//a[@id='nav-cart'] | //a[contains(@class,'cart')]")
    private WebElement cartIcon;

    public String getProductName() {
        waitHelper.waitForElementToBeVisible(productName);
        return productName.getText().trim();
    }

    public String getProductPrice() {
        waitHelper.waitForElementToBeVisible(productPrice);
        return productPrice.getText().trim();
    }

    public void clickAddToCart() {
        waitHelper.waitForElementToBeClickable(addToCartButton);
        addToCartButton.click();
    }

    public void navigateToCart() {
        waitHelper.waitForElementToBeClickable(cartIcon);
        cartIcon.click();
    }
}
