package utils;

import org.openqa.selenium.WebDriver;
import pageObjects.PageObjectManager;

import java.io.IOException;

/**
 * Shares test-wide Selenium resources between Cucumber step definitions.
 * Initializes the WebDriver, page-object factory, and reusable utilities,
 * and stores extracted product names for cross-page assertions.
 */
public class TestContextSetup {
    public WebDriver driver;
    public String landingPageProductName;
    public PageObjectManager pageObjectManager;
    public TestBase testBase;
    public GenericUtils genericUtils;

    public TestContextSetup() throws IOException {
        testBase = new TestBase();
        driver = testBase.WebManagerDriver();
        genericUtils = new GenericUtils(driver);
        pageObjectManager = new PageObjectManager(driver);
    }
}
