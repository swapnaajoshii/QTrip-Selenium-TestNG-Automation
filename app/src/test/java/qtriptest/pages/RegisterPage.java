package qtriptest.pages;

import java.util.UUID;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
    private WebDriver driver;
    private String url = "https://qtripdynamic-qa-frontend.crio.do/pages/register/";

    @FindBy(name = "email")
    private WebElement usernameInput;

    @FindBy(name = "passwd")
    private WebElement passwordInput;

    @FindBy(name = "confirmpasswd")
    private WebElement confirmPasswordInput;

    @FindBy(xpath = "//button[text()='Register Now']")
    private WebElement registerButton;

    public String lastGeneratedUsername;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToRegisterPage() {
        if (!driver.getCurrentUrl().equals(url)) {
            driver.get(url);
        }
    }

    public void registerUser(String username, String password, String confirmPassword,
            boolean generateRandomUsername) throws InterruptedException {
        navigateToRegisterPage();
        if (generateRandomUsername) {
            String[] parts = username.split("@");
            username = parts[0] + UUID.randomUUID().toString() + "@" + parts[1];
        }
        lastGeneratedUsername = username;
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        confirmPasswordInput.sendKeys(confirmPassword);
        registerButton.click();
        Thread.sleep(2000);
    }

    public boolean isRegistrationSuccessful() {
        return driver.getCurrentUrl().contains("/pages/login");
    }
}
