package pageObjects;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtils;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@placeholder='Search for products, brands and more']")
    WebElement searchBox;

    @FindBy(xpath = "//li[contains(@class,'product-base')]")
    List<WebElement> firstProduct;

    public void searchProduct(String productName) {
        searchBox.sendKeys(productName);
        searchBox.sendKeys(Keys.ENTER);
    }

    public boolean isSearchBoxDisplayed() {
        return searchBox.isDisplayed();
    }

    public void clickFirstProduct() {
        firstProduct.get(0).click();
    }
}