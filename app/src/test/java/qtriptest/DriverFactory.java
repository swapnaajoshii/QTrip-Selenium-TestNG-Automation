package qtriptest;

import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class DriverFactory {
    private static WebDriver driver;

    public static WebDriver getDriver() throws MalformedURLException {
        if (driver == null) {
            createNewDriver();
        } else {
            // Check if session is still alive
            try {
                driver.getCurrentUrl();
            } catch (Exception e) {
                driver = null;
                createNewDriver();
            }
        }
        return driver;
    }

    private static void createNewDriver() throws MalformedURLException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), options);
        driver.manage().window().maximize();
    }

    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                // Session already dead
            }
            driver = null;
        }
    }
}
