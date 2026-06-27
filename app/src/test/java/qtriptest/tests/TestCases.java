package qtriptest.tests;

import java.net.MalformedURLException;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import qtriptest.DriverSingleton;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;

public class TestCases {
    private WebDriver driver;
    private HomePage homePage;
    private RegisterPage registerPage;
    private LoginPage loginPage;

    @BeforeSuite(enabled = false)
    public void setup() throws MalformedURLException {
        driver = DriverSingleton.getDriver();
        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
    }

    @Test(description = "Verify user registration", priority = 1, enabled = false)
    public void TestCase01_RegisterUser() throws InterruptedException {
        registerPage.registerUser("testuser", "abc@123", "abc@123", true);
        Assert.assertTrue(registerPage.isRegistrationSuccessful(),
                "Registration failed");
    }

    @Test(description = "Verify user login", priority = 2, enabled = false)
    public void TestCase01_LoginUser() throws InterruptedException {
        loginPage.loginUser(registerPage.lastGeneratedUsername, "abc@123");
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed");
    }

    @Test(description = "Verify user is logged in", priority = 3, enabled = false)
    public void TestCase01_VerifyUserLoggedIn() {
        homePage.navigateToHomePage();
        Assert.assertTrue(homePage.isUserLoggedIn(),
                "User is not logged in");
    }

    @Test(description = "Verify user logout", priority = 4, enabled = false)
    public void TestCase01_LogoutUser() throws InterruptedException {
        homePage.logoutUser();
        Assert.assertTrue(homePage.isUserLoggedOut(),
                "User is not logged out");
    }

    @AfterSuite(enabled = false)
    public void teardown() {
        DriverSingleton.quitDriver();
    }
}
