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
import qtriptest.pages.HistoryPage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;

public class testCase_04 {
    private WebDriver driver;
    private HomePage homePage;
    private RegisterPage registerPage;
    private LoginPage loginPage;
    private AdventureDetailsPage adventureDetailsPage;
    private HistoryPage historyPage;

    @BeforeTest(alwaysRun = true, enabled = true)
    public void setup() throws MalformedURLException {
        driver = DriverFactory.getDriver();
        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        adventureDetailsPage = new AdventureDetailsPage(driver);
        historyPage = new HistoryPage(driver);
    }

    @Test(description = "Verify booking history and cancellation", dataProvider = "data-provider", dataProviderClass = DP.class, priority = 1, enabled = true)
    public void TestCase04(String username, String password, String dataset1, String dataset2,
            String dataset3) throws InterruptedException {
        ExtentTest test = ReportSingleton.createTest("TestCase04 - " + username, "Verify booking history and cancellation");
        try {
            homePage.navigateToHomePage();
            registerPage.registerUser(username, password, password, true);
            loginPage.loginUser(registerPage.lastGeneratedUsername, password);
            test.log(LogStatus.INFO, "Registered and logged in");

            String[] datasets = {dataset1, dataset2, dataset3};
            String[] guestNames = new String[3];

            for (int i = 0; i < datasets.length; i++) {
                String[] parts = datasets[i].split(";");
                String city = parts[0];
                String adventureName = parts[1];
                String guestName = parts[2];
                String date = parts[3];
                String count = parts[4];
                guestNames[i] = guestName;

                driver.get("https://qtrip-qa-web.labs.crio.do");
                Thread.sleep(3000);
                homePage.searchCity(city);
                homePage.selectCity(city);
                Thread.sleep(5000);

                WebElement adventure = SeleniumWrapper.findElementWithRetry(driver,
                        By.xpath("//h5[text()='" + adventureName + "']/ancestor::a"), 3);
                SeleniumWrapper.click(adventure, driver);
                Thread.sleep(5000);

                adventureDetailsPage.bookAdventure(guestName, date, count);
                Assert.assertTrue(adventureDetailsPage.isBookingSuccessful(),
                        "Booking failed for " + adventureName);
                test.log(LogStatus.PASS, "Booked: " + adventureName + " for " + guestName);
            }

            historyPage.navigateToHistoryPage();
            Thread.sleep(3000);

            for (String guestName : guestNames) {
                Assert.assertTrue(historyPage.isBookingPresent(guestName),
                        "Booking not found for " + guestName);
            }
            test.log(LogStatus.PASS, "All bookings verified in history");

            String screenshot = ReportSingleton.captureScreenshot(driver, "TestCase04_history_" + System.currentTimeMillis());
            test.log(LogStatus.INFO, test.addScreenCapture(screenshot));

            for (int i = 0; i < guestNames.length; i++) {
                historyPage.cancelBooking(guestNames[i]);
                historyPage.navigateToHistoryPage();
            }

            Assert.assertTrue(historyPage.isHistoryEmpty(),
                    "Not all bookings were cancelled");
            test.log(LogStatus.PASS, "All bookings cancelled successfully");

            homePage.navigateToHomePage();
            homePage.logoutUser();
            test.log(LogStatus.PASS, "Logged out successfully");

            String finalScreenshot = ReportSingleton.captureScreenshot(driver, "TestCase04_final_" + System.currentTimeMillis());
            test.log(LogStatus.INFO, test.addScreenCapture(finalScreenshot));
        } catch (Exception e) {
            String screenshot = ReportSingleton.captureScreenshot(driver, "TestCase04_FAIL_" + System.currentTimeMillis());
            test.log(LogStatus.FAIL, e.getMessage() + test.addScreenCapture(screenshot));
            throw e;
        } finally {
            ReportSingleton.endTest(test);
            ReportSingleton.flush();
        }
    }
}
