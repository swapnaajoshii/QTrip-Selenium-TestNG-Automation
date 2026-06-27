package qtriptest.tests;

import java.net.MalformedURLException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import qtriptest.DP;
import qtriptest.DriverFactory;
import qtriptest.ReportSingleton;
import qtriptest.pages.AdventurePage;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;

public class testCase_02 {
    private WebDriver driver;
    private HomePage homePage;
    private RegisterPage registerPage;
    private LoginPage loginPage;
    private AdventurePage adventurePage;

    @BeforeTest(alwaysRun = true, enabled = true)
    public void setup() throws MalformedURLException {
        driver = DriverFactory.getDriver();
        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        adventurePage = new AdventurePage(driver);
    }

    @Test(description = "Verify city search and adventure filtering", dataProvider = "data-provider", dataProviderClass = DP.class, priority = 1, enabled = true)
    public void TestCase02(String cityName, String categoryFilter, String durationFilter,
            String expectedFilteredResults, String expectedUnFilteredResults) throws InterruptedException {
        ExtentTest test = ReportSingleton.createTest("TestCase02 - " + cityName, "Verify city search and adventure filtering");
        try {
            homePage.navigateToHomePage();
            registerPage.registerUser("testuser@gmail.com", "abc@123", "abc@123", true);
            loginPage.loginUser(registerPage.lastGeneratedUsername, "abc@123");
            test.log(LogStatus.INFO, "Registered and logged in");

            driver.get("https://qtrip-qa-web.labs.crio.do");
            Thread.sleep(3000);
            homePage.searchCity(cityName);
            Assert.assertTrue(homePage.isCityInSearchResults(cityName),
                    "City " + cityName + " not found in search results");
            test.log(LogStatus.PASS, "City found in search results: " + cityName);

            homePage.selectCity(cityName);
            Thread.sleep(5000);

            ((JavascriptExecutor) driver).executeScript("window.localStorage.removeItem('filters');");
            driver.navigate().refresh();
            Thread.sleep(5000);

            int unfilteredCount = adventurePage.getAdventureCount();
            Assert.assertEquals(unfilteredCount, (int) Double.parseDouble(expectedUnFilteredResults),
                    "Unfiltered adventure count mismatch");
            test.log(LogStatus.PASS, "Unfiltered count verified: " + unfilteredCount);

            adventurePage.selectDurationFilter(durationFilter);
            adventurePage.selectCategoryFilter(categoryFilter);

            int filteredCount = adventurePage.getAdventureCount();
            Assert.assertEquals(filteredCount, (int) Double.parseDouble(expectedFilteredResults),
                    "Filtered adventure count mismatch");
            test.log(LogStatus.PASS, "Filtered count verified: " + filteredCount);

            adventurePage.clearCategoryFilter();
            adventurePage.clearDurationFilter();
            int clearedCount = adventurePage.getAdventureCount();
            Assert.assertEquals(clearedCount, (int) Double.parseDouble(expectedUnFilteredResults),
                    "Count after clearing filters mismatch");
            test.log(LogStatus.PASS, "Filters cleared, count restored");

            homePage.navigateToHomePage();
            homePage.logoutUser();
            test.log(LogStatus.PASS, "Logged out successfully");

            String screenshot = ReportSingleton.captureScreenshot(driver, "TestCase02_" + System.currentTimeMillis());
            test.log(LogStatus.INFO, test.addScreenCapture(screenshot));
        } catch (Exception e) {
            String screenshot = ReportSingleton.captureScreenshot(driver, "TestCase02_FAIL_" + System.currentTimeMillis());
            test.log(LogStatus.FAIL, e.getMessage() + test.addScreenCapture(screenshot));
            throw e;
        } finally {
            ReportSingleton.endTest(test);
            ReportSingleton.flush();
        }
    }

    @AfterSuite(alwaysRun = true, enabled = true)
    public void teardown() {
        ReportSingleton.close();
        DriverFactory.quitDriver();
    }
}
