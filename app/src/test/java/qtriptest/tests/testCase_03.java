package qtriptest.tests;

import java.net.MalformedURLException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import qtriptest.DP;
import qtriptest.DriverFactory;
import qtriptest.ReportSingleton;
import qtriptest.SeleniumWrapper;
import qtriptest.pages.AdventureDetailsPage;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;

public class testCase_03 {
    private WebDriver driver;
    private HomePage homePage;
    private RegisterPage registerPage;
    private LoginPage loginPage;
    private AdventureDetailsPage adventureDetailsPage;

    @BeforeTest(alwaysRun = true, enabled = true)
    public void setup() throws MalformedURLException {
        driver = DriverFactory.getDriver();
        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        adventureDetailsPage = new AdventureDetailsPage(driver);
    }

    @Test(description = "Verify booking an adventure", dataProvider = "data-provider", dataProviderClass = DP.class, priority = 1, enabled = true)
    public void TestCase03(String username, String password, String cityName, String adventureName,
            String guestName, String date, String count) throws InterruptedException {
        ExtentTest test = ReportSingleton.createTest("TestCase03 - " + adventureName, "Verify booking an adventure");
        try {
            homePage.navigateToHomePage();
            registerPage.registerUser(username, password, password, true);
            loginPage.loginUser(registerPage.lastGeneratedUsername, password);
            test.log(LogStatus.INFO, "Registered and logged in");

            driver.get("https://qtrip-qa-web.labs.crio.do");
            Thread.sleep(3000);
            homePage.searchCity(cityName);
            homePage.selectCity(cityName);
            Thread.sleep(5000);
            test.log(LogStatus.INFO, "Selected city: " + cityName);

            WebElement adventure = SeleniumWrapper.findElementWithRetry(driver,
                    By.xpath("//h5[text()='" + adventureName + "']/ancestor::a"), 3);
            SeleniumWrapper.click(adventure, driver);
            Thread.sleep(5000);
            test.log(LogStatus.INFO, "Clicked on adventure: " + adventureName);

            adventureDetailsPage.bookAdventure(guestName, date, count);
            Assert.assertTrue(adventureDetailsPage.isBookingSuccessful(),
                    "Booking was not successful");
            test.log(LogStatus.PASS, "Adventure booked successfully");

            String screenshot = ReportSingleton.captureScreenshot(driver, "TestCase03_" + System.currentTimeMillis());
            test.log(LogStatus.INFO, test.addScreenCapture(screenshot));

            homePage.navigateToHomePage();
            homePage.logoutUser();
            test.log(LogStatus.PASS, "Logged out successfully");
        } catch (Exception e) {
            String screenshot = ReportSingleton.captureScreenshot(driver, "TestCase03_FAIL_" + System.currentTimeMillis());
            test.log(LogStatus.FAIL, e.getMessage() + test.addScreenCapture(screenshot));
            throw e;
        } finally {
            ReportSingleton.endTest(test);
            ReportSingleton.flush();
        }
    }
}
