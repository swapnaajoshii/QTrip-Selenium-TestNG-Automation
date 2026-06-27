package qtriptest.tests;

import java.net.MalformedURLException;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import qtriptest.DP;
import qtriptest.DriverFactory;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;

public class testCase_01 {
    private WebDriver driver;
    private HomePage homePage;
    private RegisterPage registerPage;
    private LoginPage loginPage;

    @BeforeTest(alwaysRun = true, enabled = true)
    public void setup() throws MalformedURLException {
        driver = DriverFactory.getDriver();
        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
    }

    @Test(description = "Verify registration, login and logout flow", dataProvider = "data-provider", dataProviderClass = DP.class, priority = 1, groups = {"Login Flow"}, enabled = true)
    public void TestCase01(String username, String password) throws InterruptedException {
        homePage.navigateToHomePage();

        registerPage.registerUser(username, password, password, true);
        Assert.assertTrue(registerPage.isRegistrationSuccessful(), "Registration failed");

        loginPage.loginUser(registerPage.lastGeneratedUsername, password);
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed");

        homePage.navigateToHomePage();
        Assert.assertTrue(homePage.isUserLoggedIn(), "User is not logged in");

        homePage.logoutUser();
        Assert.assertTrue(homePage.isUserLoggedOut(), "User is not logged out");
    }
}
