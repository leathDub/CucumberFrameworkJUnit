package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Represents the GreenCart landing page.
 * Provides search, product-name retrieval, Top Deals navigation,
 * and an explicit wait for matching product text.
 */
public class LandingPage {

    public WebDriver driver;


    private By search = By.xpath("//input[@type='search']");
    private By productName = By.cssSelector("h4.product-name");
    private By topDeals = By.linkText("Top Deals");
    private By incrementButton = By.cssSelector("a.increment");
    private By addToCartButton = By.cssSelector(".product-action button");

    public LandingPage(WebDriver driver) {
         this.driver = driver;
    }


    public  void searchItem(String name){
        driver.findElement(search).sendKeys(name);
    }

    public  void searchText(String name){
        driver.findElement(search).getText();
    }
    public String getProductName(){
        return driver.findElement(productName).getText();
    }

    public void selectTopDealsPage(){
         driver.findElement(topDeals).click();
    }


    public void waitForProductNameToContain(String expectedText, Duration timeout) {
        WebDriverWait wait = new WebDriverWait(driver, timeout);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(productName, expectedText));
    }

    public void incrementQuantity(int quantity) {
        int i = quantity -1;
        while (i > 0) {
            driver.findElement(incrementButton).click();
            i--;
        }

    }

    public void addToCart(){
        driver.findElement(addToCartButton).click();
    }

    public String getTitleLandingPage() {
        return driver.getTitle();
    }
}
