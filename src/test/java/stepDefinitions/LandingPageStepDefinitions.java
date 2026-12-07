package stepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pageObjects.LandingPage;
import utils.TestContextSetup;

import java.time.Duration;

/**
 * Implements Cucumber steps for the GreenCart landing page.
 * Opens the application, searches for a short product name,
 * waits for the matching result, and stores its extracted name.
 */
public class LandingPageStepDefinitions {
    private final TestContextSetup testContextSetup;
    public LandingPage landingPage;

    public LandingPageStepDefinitions(TestContextSetup testContextSetup) {

        this.testContextSetup = testContextSetup;
        this.landingPage = testContextSetup.pageObjectManager.getLandingPage();
    }

    @Given("User is on GreenCart Landing page")
    public void user_is_on_green_cart_landing_page() {
        landingPage.getTitleLandingPage();
        Assert.assertTrue(landingPage.getTitleLandingPage().contains("GreenKart"));
    }

    @When("^user searched with short name called (.+) and extracted actual name of product$")
    public void user_searched_with_short_name_called_and_extracted_actual_name_of_product(String shortName) {

        landingPage.searchItem(shortName);

        //Wait for the Landing Page Product Card to Match the Search Term
        landingPage.waitForProductNameToContain(shortName, Duration.ofSeconds(10));


        testContextSetup.landingPageProductName = landingPage.getProductName().split("-")[0].trim();

        System.out.println("Extracted product name: " + testContextSetup.landingPageProductName);
    }



    @When("Added {string} items to cart")
    public void addedItemsToCart(String quantity) {

        landingPage.incrementQuantity(Integer.parseInt(quantity));
        landingPage.addToCart();

    }
}