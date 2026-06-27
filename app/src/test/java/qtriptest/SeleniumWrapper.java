package qtriptest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SeleniumWrapper {

    public static boolean click(WebElement elementToClick, WebDriver driver) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elementToClick);
            Thread.sleep(500);
            elementToClick.click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean sendKeys(WebElement inputBox, String keysToSend) {
        try {
            inputBox.clear();
            inputBox.sendKeys(keysToSend);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean navigate(WebDriver driver, String url) {
        try {
            if (!driver.getCurrentUrl().equals(url)) {
                driver.get(url);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static WebElement findElementWithRetry(WebDriver driver, By by, int retryCount) {
        WebElement element = null;
        for (int i = 0; i < retryCount; i++) {
            try {
                element = driver.findElement(by);
                if (element != null) {
                    return element;
                }
            } catch (Exception e) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ie) {
                    // ignore
                }
            }
        }
        return element;
    }
}
