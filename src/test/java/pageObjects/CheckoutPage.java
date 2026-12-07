package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {
    public WebDriver driver;

    public CheckoutPage(WebDriver driver) {

        this.driver = driver;
    }

    By cartBag = By.cssSelector("img[alt='Cart']");
    By checkoutButton = By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]");
    By placeOrderButton = By.xpath("//button[contains(text(),'Place Order')]");
    By promBtn = By.cssSelector(".promoBtn");
    By productName = By.cssSelector("p.product-name");

    public void CheckoutItems() {
        driver.findElement(cartBag).click();
        driver.findElement(checkoutButton).click();
    }

    public void waitForProductName(Duration timeout) {
        new WebDriverWait(driver, timeout)
                .until(ExpectedConditions.visibilityOfElementLocated(productName));
    }

    public void waitForPromoAndPlaceOrderButtons(Duration timeout) {
        WebDriverWait wait = new WebDriverWait(driver, timeout);
        wait.until(ExpectedConditions.visibilityOfElementLocated(promBtn));
        wait.until(ExpectedConditions.visibilityOfElementLocated(placeOrderButton));
    }

    public Boolean VerifyPromoBtn(){
        return driver.findElement(promBtn).isDisplayed();
    }

    public Boolean VerifyPlaceOrderButton(){
        return driver.findElement(placeOrderButton).isDisplayed();
    }

    public String getProductName(){
        return driver.findElement(productName).getText();
    }

}
