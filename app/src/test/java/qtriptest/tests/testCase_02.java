package qtriptest.tests;

import java.net.MalformedURLException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import qtriptest.DP;
import qtriptest.DriverSingleton;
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

    @BeforeSuite(enabled = true)
    public void setup() throws MalformedURLException {
        driver = DriverSingleton.getDriver();
        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        adventurePage = new AdventurePage(driver);
    }

    @Test(description = "Verify city search and adventure filtering", dataProvider = "data-provider", dataProviderClass = DP.class, priority = 1, enabled = true)
    public void TestCase02(String cityName, String categoryFilter, String durationFilter,
            String expectedFilteredResults, String expectedUnFilteredResults) throws InterruptedException {
        // Register and login
        homePage.navigateToHomePage();
        registerPage.registerUser("testuser@gmail.com", "abc@123", "abc@123", true);
        loginPage.loginUser(registerPage.lastGeneratedUsername, "abc@123");

        // Navigate to home page and search for city
        driver.get("https://qtrip-qa-web.labs.crio.do");
        Thread.sleep(3000);
        homePage.searchCity(cityName);

        // Verify city is in search results
        Assert.assertTrue(homePage.isCityInSearchResults(cityName),
                "City " + cityName + " not found in search results");

        // Select the city to go to adventures page
        homePage.selectCity(cityName);
        Thread.sleep(5000);

        // Clear any stored filters from localStorage
        ((JavascriptExecutor) driver).executeScript("window.localStorage.removeItem('filters');");
        driver.navigate().refresh();
        Thread.sleep(5000);

        // Verify unfiltered adventure count
        int unfilteredCount = adventurePage.getAdventureCount();
        Assert.assertEquals(unfilteredCount, (int) Double.parseDouble(expectedUnFilteredResults),
                "Unfiltered adventure count mismatch");

        // Apply duration filter
        adventurePage.selectDurationFilter(durationFilter);

        // Apply category filter
        adventurePage.selectCategoryFilter(categoryFilter);

        // Verify filtered adventure count
        int filteredCount = adventurePage.getAdventureCount();
        Assert.assertEquals(filteredCount, (int) Double.parseDouble(expectedFilteredResults),
                "Filtered adventure count mismatch");

        // Clear filters and verify count goes back
        adventurePage.clearCategoryFilter();
        adventurePage.clearDurationFilter();
        int clearedCount = adventurePage.getAdventureCount();
        Assert.assertEquals(clearedCount, (int) Double.parseDouble(expectedUnFilteredResults),
                "Count after clearing filters mismatch");

        // Logout
        homePage.navigateToHomePage();
        homePage.logoutUser();
    }

    @AfterSuite(enabled = true)
    public void teardown() {
        DriverSingleton.quitDriver();
    }
}
