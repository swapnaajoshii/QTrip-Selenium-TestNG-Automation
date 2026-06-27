package qtriptest.pages;

import java.util.UUID;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import qtriptest.SeleniumWrapper;

public class RegisterPage {
    private WebDriver driver;
    private String url = "https://qtrip-qa-web.labs.crio.do/pages/register/";

    @FindBy(name = "email")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(name = "confirmpassword")
    private WebElement confirmPasswordInput;

    @FindBy(xpath = "//button[text()='Register Now']")
    private WebElement registerButton;

    public String lastGeneratedUsername;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToRegisterPage() {
        SeleniumWrapper.navigate(driver, url);
    }

    public void registerUser(String username, String password, String confirmPassword,
            boolean generateRandomUsername) throws InterruptedException {
        navigateToRegisterPage();
        if (generateRandomUsername) {
            String[] parts = username.split("@");
            username = parts[0] + UUID.randomUUID().toString() + "@" + parts[1];
        }
        lastGeneratedUsername = username;

        WebElement emailField = SeleniumWrapper.findElementWithRetry(driver, By.name("email"), 3);
        SeleniumWrapper.sendKeys(emailField, username);

        WebElement passField = SeleniumWrapper.findElementWithRetry(driver, By.name("password"), 3);
        SeleniumWrapper.sendKeys(passField, password);

        WebElement confirmField = SeleniumWrapper.findElementWithRetry(driver, By.name("confirmpassword"), 3);
        SeleniumWrapper.sendKeys(confirmField, confirmPassword);

        SeleniumWrapper.click(registerButton, driver);
        Thread.sleep(2000);
    }

    public boolean isRegistrationSuccessful() {
        return driver.getCurrentUrl().contains("/pages/login");
    }
}
