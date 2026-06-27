package qtriptest.tests;

import java.net.MalformedURLException;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import qtriptest.DP;
import qtriptest.DriverSingleton;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;

public class testCase_01 {
    private WebDriver driver;
    private HomePage homePage;
    private RegisterPage registerPage;
    private LoginPage loginPage;

    @BeforeSuite(enabled = true)
    public void setup() throws MalformedURLException {
        driver = DriverSingleton.getDriver();
        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
    }

    @Test(description = "Verify registration, login and logout flow", dataProvider = "data-provider", dataProviderClass = DP.class, enabled = false)
    public void TestCase01(String username, String password) throws InterruptedException {
        // Navigate to home page
        homePage.navigateToHomePage();

        // Register a new user
        registerPage.registerUser(username, password, password, true);
        Assert.assertTrue(registerPage.isRegistrationSuccessful(), "Registration failed");

        // Login with registered user
        loginPage.loginUser(registerPage.lastGeneratedUsername, password);
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed");

        // Verify user is logged in
        homePage.navigateToHomePage();
        Assert.assertTrue(homePage.isUserLoggedIn(), "User is not logged in");

        // Logout and verify
        homePage.logoutUser();
        Assert.assertTrue(homePage.isUserLoggedOut(), "User is not logged out");
    }

    @AfterSuite(enabled = true)
    public void teardown() {
        DriverSingleton.quitDriver();
    }
}
