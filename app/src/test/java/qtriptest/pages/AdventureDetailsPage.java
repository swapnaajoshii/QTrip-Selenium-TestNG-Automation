package qtriptest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdventureDetailsPage {
    private WebDriver driver;

    @FindBy(name = "name")
    private WebElement guestNameInput;

    @FindBy(name = "date")
    private WebElement dateInput;

    @FindBy(name = "person")
    private WebElement personCountInput;

    @FindBy(xpath = "//button[text()='Reserve']")
    private WebElement reserveButton;

    @FindBy(id = "reserved-banner")
    private WebElement reservedBanner;

    public AdventureDetailsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void bookAdventure(String guestName, String date, String count) throws InterruptedException {
        WebElement nameField = driver.findElement(By.name("name"));
        nameField.clear();
        nameField.sendKeys(guestName);

        WebElement dateField = driver.findElement(By.name("date"));
        dateField.clear();
        dateField.sendKeys(date);

        WebElement personField = driver.findElement(By.name("person"));
        personField.clear();
        personField.sendKeys(count);

        driver.findElement(By.xpath("//button[text()='Reserve']")).click();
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
            WebElement banner = driver.findElement(By.id("reserved-banner"));
            String display = banner.getCssValue("display");
            return !display.equals("none");
        } catch (Exception e) {
            return false;
        }
    }
}
