package qtriptest.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    private WebDriver driver;
    private String url = "https://qtripdynamic-qa-frontend.crio.do";

    @FindBy(xpath = "//a[text()='Register']")
    private WebElement registerButton;

    @FindBy(xpath = "//div[text()='Logout']")
    private WebElement logoutButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToHomePage() {
        if (!driver.getCurrentUrl().equals(url) && !driver.getCurrentUrl().equals(url + "/")) {
            driver.get(url);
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
        logoutButton.click();
        Thread.sleep(2000);
    }
}
