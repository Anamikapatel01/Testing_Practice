package pageObjects;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class ProductPage extends BasePage {

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//div[@class='size-buttons-buttonContainer']//button")
    List<WebElement> sizes;

    @FindBy(xpath = "//div[contains(@class,'pdp-add-to-bag')]")
    WebElement addToBag;

    @FindBy(xpath = "//span[@class='myntraweb-sprite desktop-iconBag sprites-headerBag']")
    WebElement bag;

 // select first available size
    public void selectSize() {
    	
    	waitUtils.waitForElements(By.xpath("//div[@class='size-buttons-buttonContainer']//button"));

        for (WebElement size : sizes) {

            if (size.isDisplayed() && size.isEnabled()) {

                size.click();
                System.out.println("Selected size: " + size.getText());
                break;
            }
        }
    }

    public void clickAddToBag() {

        waitUtils.waitForClick(addToBag);
        addToBag.click();
    }

    public void openCartPage() {
        bag.click();
    }
}