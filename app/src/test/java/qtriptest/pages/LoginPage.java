package qtriptest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import qtriptest.SeleniumWrapper;

public class LoginPage {
    private WebDriver driver;
    private String url = "https://qtrip-qa-web.labs.crio.do/pages/login/";

    @FindBy(name = "email")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[text()='Login to QTrip']")
    private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToLoginPage() {
        SeleniumWrapper.navigate(driver, url);
    }

    public void loginUser(String username, String password) throws InterruptedException {
        navigateToLoginPage();

        WebElement emailField = SeleniumWrapper.findElementWithRetry(driver, By.name("email"), 3);
        SeleniumWrapper.sendKeys(emailField, username);

        WebElement passField = SeleniumWrapper.findElementWithRetry(driver, By.name("password"), 3);
        SeleniumWrapper.sendKeys(passField, password);

        SeleniumWrapper.click(loginButton, driver);
        Thread.sleep(2000);
    }

    public boolean isLoginSuccessful() {
        String currentUrl = driver.getCurrentUrl();
        return currentUrl.equals("https://qtrip-qa-web.labs.crio.do/")
            || currentUrl.equals("https://qtrip-qa-web.labs.crio.do");
    }
}
