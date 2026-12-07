package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import utils.TestContextSetup;

/**
 * Implements Cucumber steps for the GreenCart offers page.
 * Opens Top Deals in a child window, searches for a product,
 * reads the offer result, and compares it with the landing-page result.
 */
public class OfferPageStepDefinitions {

    public String  offerPageProductName;
    public TestContextSetup testContextSetup;
    //Single Responsibility principle
    //loosely coupled
    //Factory Design Pattern

    public OfferPageStepDefinitions(TestContextSetup testContextSetup) {
        this.testContextSetup = testContextSetup;
    }

    @Then("^user searched for (.+) shortname in offers page$")
    public void userSearchedForShortnameInOffersPage(String string) {
        // Write code here that turns the phrase above into concrete actions
        switchToOffersPage();
        OffersPage offersPage = testContextSetup.pageObjectManager.getOffersPage();
        offersPage.searchItem(string);


        //pause to allow tings to settle
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        offerPageProductName = offersPage.getProductName();

//        getProductNameofferPageProductName = testContextSetup.driver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
        System.out.println("Offer page extracted text: " + offerPageProductName);
    }

//reusable code
public void switchToOffersPage() {
    //if already switched to offers page -> skip below part

    LandingPage landingPage = testContextSetup.pageObjectManager.getLandingPage();

    landingPage.selectTopDealsPage();
    testContextSetup.genericUtils.switchToChildWindow();


    }


    @And("validate product matches with Landing page")
    public void validateProductMatchesWithLandingPage() {
        Assert.assertEquals(
                "Product mismatch between Landing page and Offers page",
                testContextSetup.landingPageProductName.trim().toLowerCase(),
                offerPageProductName.trim().toLowerCase()
        );
    }
}
