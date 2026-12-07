package stepDefinitions;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import pageObjects.CheckoutPage;
import utils.TestContextSetup;

import java.time.Duration;

public class CheckoutPageStepDefinitions {
    private final TestContextSetup testContextSetup;
    CheckoutPage checkoutPage;
    public String  checkoutPageProductName;

    public CheckoutPageStepDefinitions(TestContextSetup testContextSetup) {

        this.testContextSetup = testContextSetup;
        this.checkoutPage = testContextSetup.pageObjectManager.getCheckoutPage();

    }

    @Then("^User proceeds to Checkout page and validate the (.+) items in checkout page$")
    public void userProceedsToCheckoutPageAndValidateTheShortnameItemsInCheckoutPage(String shortname) {
        // Write code here that turns the phrase above into concrete actions
        checkoutPage.CheckoutItems();
        checkoutPage.waitForProductName(Duration.ofSeconds(2));

        String productNameStr = checkoutPage.getProductName().split("-")[0].trim();
        Assert.assertEquals(testContextSetup.landingPageProductName, productNameStr.trim());


    }

    @And("Verify user has ability to enter the promo code and place the order successfully")
    public void verifyUserHasAbilityToEnterThePromoCodeAndPlaceTheOrderSuccessfully() {
        checkoutPage.waitForPromoAndPlaceOrderButtons(Duration.ofSeconds(10));
        Assert.assertTrue(checkoutPage.VerifyPromoBtn());
        Assert.assertTrue(checkoutPage.VerifyPlaceOrderButton());
    }
}
