package pageObjects;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@type='text' or @placeholder='Search']")
    WebElement searchBox;

    @FindBy(xpath = "(//div[contains(@class,'product') or contains(@class,'item')])[1]")
    WebElement firstProduct;

    public void searchProduct(String productName) {
        searchBox.sendKeys(productName);
        searchBox.sendKeys(Keys.ENTER);
    }

    public boolean isSearchBoxDisplayed() {
        return searchBox.isDisplayed();
    }

    public void clickFirstProduct() {
        firstProduct.click();
    }
}