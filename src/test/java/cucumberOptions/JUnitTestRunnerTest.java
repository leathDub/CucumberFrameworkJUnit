package cucumberOptions;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/features",
        glue = "stepDefinitions",
        monochrome = true,
        tags = "@PLaceOrder or @OffersPage",
        plugin = {
                "pretty",
                "html:target/cucumber-junit.html",
                "json:target/cucumber-junit.json"
        }
)

public class JUnitTestRunnerTest {
}
