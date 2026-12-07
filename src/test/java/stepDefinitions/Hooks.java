package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.TestBase;
import utils.TestContextSetup;

import java.io.File;
import java.io.IOException;

public class Hooks {
    TestContextSetup testContextSetup;

    public Hooks(TestContextSetup testContextSetup) {
        this.testContextSetup = testContextSetup;
    }


    @Before
    public void setUp() {
        // Code to run before each scenario
    }

    @After
    public void teardown() throws IOException {

        testContextSetup.testBase.WebManagerDriver().quit();
    }


    //Take Screenshot on failed step and attach to report
    @AfterStep
    public void addScreenShot(Scenario scenario) throws IOException{

        if (scenario.isFailed()) {
            //take screenshot and attach to report
            WebDriver driver = testContextSetup.testBase.WebManagerDriver();
            File sourcePath = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);

            scenario.attach(fileContent, "image/png", "Screenshot on Failure");
            System.out.println("Screen Shot");
        }

    }
//    public void addScreenShot(io.cucumber.java.Scenario scenario) {
//        if (scenario.isFailed()) {
//            // CaAddScreepture screenshot or perform any other actions on failure
//            // For example, you can use the WebDriver instance to take a screenshot
//            // and attach it to the scenario report.
//            // Example:
//            // byte[] screenshot = ((TakesScreenshot) testContextSetup.driver).getScreenshotAs(OutputType.BYTES);
//            // scenario.attach(screenshot, "image/png", "Screenshot on Failure");
//        }
//    }

}
