package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Provides and initializes the shared Selenium WebDriver.
 * Opens the GreenCart application once and reuses the same driver
 * instance when requested by the test context.
 */
public class TestBase {
    public  WebDriver driver;

    public WebDriver WebManagerDriver() throws IOException {
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//test//resources//global.properties");
        Properties prop = new Properties();
        prop.load(fis);
        String browser_properties = prop.getProperty("browser");
        String browser_maven = System.getProperty("browser");
        String url = prop.getProperty("QAUrl");
        boolean headless = Boolean.parseBoolean(prop.getProperty("headless", "false"));

        String browser = (browser_maven != null && !browser_maven.isEmpty()) ? browser_maven : browser_properties;

        if(driver==null){

            if (browser.equalsIgnoreCase("chrome")) {
                ChromeOptions options = new ChromeOptions();
                if (headless) {
                    options.addArguments("--headless=new", "--window-size=1920,1080");
                }
                driver = new ChromeDriver(options);
            } else if (browser.equalsIgnoreCase("firefox")) {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) {
                    options.addArguments("-headless", "--width=1920", "--height=1080");
                }
                driver = new FirefoxDriver(options);
            } else if (browser.equalsIgnoreCase("edge")) {
                EdgeOptions options = new EdgeOptions();
                if (headless) {
                    options.addArguments("--headless=new", "--window-size=1920,1080");
                }
                driver = new EdgeDriver(options);
            } else {
                throw new IllegalArgumentException("Unsupported browser: " + prop.getProperty("browser"));
            }
            driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));
            driver.get(url);
        }
        return driver;
    }
}
