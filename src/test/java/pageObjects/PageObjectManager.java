package pageObjects;
//This class is responsible for managing the objects
//i.e this is THe factory class which will create the objects of the page classes and return it to the test class

import org.openqa.selenium.WebDriver;
import utils.TestContextSetup;

/**
 * Factory for creating and returning project page-object instances.
 * Centralizes LandingPage and OffersPage construction using the shared
 * Selenium WebDriver.
 */
public class PageObjectManager {
    public TestContextSetup testContextSetup;
    public LandingPage landingPage;
    public OffersPage offersPage;
    public CheckoutPage checkoutPage;
    public WebDriver driver;

    public PageObjectManager(WebDriver driver) {
        this.driver = driver;
    }

    public LandingPage  getLandingPage(){
        landingPage = new LandingPage(driver);
        return landingPage;
    }

    public OffersPage  getOffersPage(){
        offersPage = new OffersPage(driver);
        return offersPage;
    }

    public CheckoutPage getCheckoutPage() {
        checkoutPage = new CheckoutPage(driver);
        return checkoutPage;
    }

}
