package utils;
//include reusable, generic methods which can be used across the project

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

/**
 * Contains reusable Selenium helper functionality.
 * It currently waits for and switches from the parent browser window
 * to a newly opened child window.
 */
public class GenericUtils {
    public WebDriver driver;

    public GenericUtils(WebDriver driver) {
        this.driver = driver;
    }


    public void switchToChildWindow() {
        String parentWindow = driver.getWindowHandle();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Set<String> windowHandles = wait.until(webDriver -> {
            Set<String> handles = webDriver.getWindowHandles();
            return handles.size() > 1 ? handles : null;
        });

        for (String windowHandle : windowHandles) {
            if (!windowHandle.equals(parentWindow)) {
                driver.switchTo().window(windowHandle);
                return;
            }
        }

        throw new IllegalStateException("A child window opened, but no child window handle was found.");
    }

}
