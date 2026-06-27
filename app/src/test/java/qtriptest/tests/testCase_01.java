package qtriptest.tests;

import java.net.MalformedURLException;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import qtriptest.DP;
import qtriptest.DriverFactory;
import qtriptest.ReportSingleton;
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

    @Test(description = "Verify registration, login and logout flow", dataProvider = "data-provider", dataProviderClass = DP.class, enabled = true)
    public void TestCase01(String username, String password) throws InterruptedException {
        ExtentTest test = ReportSingleton.createTest("TestCase01 - " + username, "Verify registration, login and logout");
        try {
            homePage.navigateToHomePage();
            test.log(LogStatus.INFO, "Navigated to home page");

            registerPage.registerUser(username, password, password, true);
            Assert.assertTrue(registerPage.isRegistrationSuccessful(), "Registration failed");
            test.log(LogStatus.PASS, "User registered successfully");

            loginPage.loginUser(registerPage.lastGeneratedUsername, password);
            Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed");
            test.log(LogStatus.PASS, "User logged in successfully");

            homePage.navigateToHomePage();
            Assert.assertTrue(homePage.isUserLoggedIn(), "User is not logged in");
            test.log(LogStatus.PASS, "User is logged in");

            homePage.logoutUser();
            Assert.assertTrue(homePage.isUserLoggedOut(), "User is not logged out");
            test.log(LogStatus.PASS, "User logged out successfully");

            String screenshot = ReportSingleton.captureScreenshot(driver, "TestCase01_" + System.currentTimeMillis());
            test.log(LogStatus.INFO, test.addScreenCapture(screenshot));
        } catch (Exception e) {
            String screenshot = ReportSingleton.captureScreenshot(driver, "TestCase01_FAIL_" + System.currentTimeMillis());
            test.log(LogStatus.FAIL, e.getMessage() + test.addScreenCapture(screenshot));
            throw e;
        } finally {
            ReportSingleton.endTest(test);
            ReportSingleton.flush();
        }
    }
}
