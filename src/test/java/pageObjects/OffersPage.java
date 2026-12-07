package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Represents the GreenCart offers page.
 * Provides actions for searching on the offers table and extracting
 * the product name displayed in the first table column.
 */
public class OffersPage {
    public WebDriver driver;
    private By search = By.xpath("//input[@type='search']");
    private By  productName = By.cssSelector("tr td:nth-child(1)");


    public OffersPage(WebDriver driver) {
        this.driver = driver;
    }


    public  void searchItem(String name){
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(search))
                .sendKeys(name);
    }

    public String getProductName(){
        return driver.findElement(productName).getText();
    }

}
