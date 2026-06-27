package qtriptest.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private WebDriver driver;
    private String url = "https://qtripdynamic-qa-frontend.crio.do/pages/login/";

    @FindBy(name = "email")
    private WebElement usernameInput;

    @FindBy(name = "passwd")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[text()='Login to QTrip']")
    private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToLoginPage() {
        if (!driver.getCurrentUrl().equals(url)) {
            driver.get(url);
        }
    }

    public void loginUser(String username, String password) throws InterruptedException {
        navigateToLoginPage();
        usernameInput.sendKeys(username);
        passwordInput.sendKeys(password);
        loginButton.click();
        Thread.sleep(2000);
    }

    public boolean isLoginSuccessful() {
        String currentUrl = driver.getCurrentUrl();
        return currentUrl.equals("https://qtripdynamic-qa-frontend.crio.do/") 
            || currentUrl.equals("https://qtripdynamic-qa-frontend.crio.do");
    }
}
