package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.WaitHelper;

import java.util.List;

public class SearchResultsPage {
    private WebDriver driver;
    private WaitHelper waitHelper;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[contains(text(), 'results for')] | //span[contains(text(), 'results for')]")
    private WebElement searchResultsHeader;

    @FindBy(css = ".product-item, .item-list, div[data-component-type='s-search-result']")
    private List<WebElement> productList;

    @FindBy(xpath = "(//div[contains(@class,'product-item') or contains(@class,'item-list') or @data-component-type='s-search-result']//a)[1]")
    private WebElement firstProductLink;

    public boolean isSearchResultsDisplayed() {
        try {
            waitHelper.waitForElementToBeVisible(searchResultsHeader);
            return searchResultsHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getProductsCount() {
        return productList.size();
    }

    public void selectFirstProduct() {
        waitHelper.waitForElementToBeClickable(firstProductLink);
        firstProductLink.click();
    }
}
