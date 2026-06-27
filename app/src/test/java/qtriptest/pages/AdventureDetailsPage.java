package qtriptest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import qtriptest.SeleniumWrapper;

public class AdventureDetailsPage {
    private WebDriver driver;

    public AdventureDetailsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void bookAdventure(String guestName, String date, String count) throws InterruptedException {
        WebElement nameField = SeleniumWrapper.findElementWithRetry(driver, By.name("name"), 3);
        SeleniumWrapper.sendKeys(nameField, guestName);

        WebElement dateField = SeleniumWrapper.findElementWithRetry(driver, By.name("date"), 3);
        SeleniumWrapper.sendKeys(dateField, date);

        WebElement personField = SeleniumWrapper.findElementWithRetry(driver, By.name("person"), 3);
        SeleniumWrapper.sendKeys(personField, count);

        WebElement reserveBtn = SeleniumWrapper.findElementWithRetry(driver, By.xpath("//button[text()='Reserve']"), 3);
        SeleniumWrapper.click(reserveBtn, driver);
        Thread.sleep(3000);

        // Handle the success alert if present
        try {
            driver.switchTo().alert().accept();
        } catch (Exception e) {
            // No alert present
        }
        Thread.sleep(3000);
    }

    public boolean isBookingSuccessful() {
        try {
            Thread.sleep(3000);
            WebElement banner = SeleniumWrapper.findElementWithRetry(driver, By.id("reserved-banner"), 3);
            String display = banner.getCssValue("display");
            return !display.equals("none");
        } catch (Exception e) {
            return false;
        }
    }
}
