package qtriptest.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import qtriptest.SeleniumWrapper;

public class HomePage {
    private WebDriver driver;
    private String url = "https://qtrip-qa-web.labs.crio.do";

    @FindBy(xpath = "//a[text()='Register']")
    private WebElement registerButton;

    @FindBy(xpath = "//div[text()='Logout']")
    private WebElement logoutButton;

    @FindBy(id = "autocomplete")
    private WebElement searchInput;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToHomePage() {
        SeleniumWrapper.navigate(driver, url);
    }

    public void searchCity(String city) throws InterruptedException {
        WebElement input = SeleniumWrapper.findElementWithRetry(driver, By.id("autocomplete"), 3);
        SeleniumWrapper.sendKeys(input, city);
        Thread.sleep(3000);
    }

    public boolean isCityInSearchResults(String city) {
        try {
            List<WebElement> results = driver.findElements(By.xpath("//ul[@id='results']//li"));
            for (WebElement result : results) {
                if (result.getText().trim().toLowerCase().contains(city.toLowerCase())) {
                    return true;
                }
            }
        } catch (Exception e) {
            return false;
        }
        return false;
    }

    public void selectCity(String city) throws InterruptedException {
        List<WebElement> results = driver.findElements(By.xpath("//ul[@id='results']//a"));
        for (WebElement result : results) {
            if (result.getText().trim().toLowerCase().contains(city.toLowerCase())) {
                SeleniumWrapper.click(result, driver);
                Thread.sleep(3000);
                return;
            }
        }
    }

    public Boolean isUserLoggedIn() {
        try {
            return logoutButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public Boolean isUserLoggedOut() {
        try {
            return registerButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void logoutUser() throws InterruptedException {
        SeleniumWrapper.click(logoutButton, driver);
        Thread.sleep(2000);
    }
}
