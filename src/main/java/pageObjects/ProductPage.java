package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

public class ProductPage {

    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // all size buttons
    @FindBy(xpath="//div[@class='size-buttons-size-buttons']//button")
    List<WebElement> sizes;

    @FindBy(xpath="//div[contains(text(),'ADD TO BAG')]")
    WebElement addToBag;

    @FindBy(xpath="//span[contains(text(),'Bag')]")
    WebElement bag;

    // ✅ select size + add to cart
    public void selectSizeAndAddToCart() {

        for(WebElement size : sizes) {
            if(size.isEnabled()) {
                size.click();
                break;
            }
        }

        addToBag.click();
    }

    // 🛒 open cart
    public void openCartPage() {
        bag.click();
    }
}