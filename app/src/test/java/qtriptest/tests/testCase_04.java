package qtriptest.tests;

import java.net.MalformedURLException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import qtriptest.DP;
import qtriptest.DriverFactory;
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

    @Test(description = "Verify booking history and cancellation", dataProvider = "data-provider", dataProviderClass = DP.class, priority = 4, groups = {"Reliability Flow"}, enabled = true)
    public void TestCase04(String username, String password, String dataset1, String dataset2,
            String dataset3) throws InterruptedException {
        // Register and login
        homePage.navigateToHomePage();
        registerPage.registerUser(username, password, password, true);
        loginPage.loginUser(registerPage.lastGeneratedUsername, password);

        // Parse and book all datasets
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

            // Search and select city
            driver.get("https://qtrip-qa-web.labs.crio.do");
            Thread.sleep(3000);
            homePage.searchCity(city);
            homePage.selectCity(city);
            Thread.sleep(5000);

            // Click on the adventure
            WebElement adventure = driver.findElement(
                    By.xpath("//h5[text()='" + adventureName + "']/ancestor::a"));
            adventure.click();
            Thread.sleep(5000);

            // Book the adventure
            adventureDetailsPage.bookAdventure(guestName, date, count);
            Assert.assertTrue(adventureDetailsPage.isBookingSuccessful(),
                    "Booking failed for " + adventureName);
        }

        // Navigate to history page
        historyPage.navigateToHistoryPage();
        Thread.sleep(3000);

        // Verify all bookings are present (by guest name)
        for (String guestName : guestNames) {
            Assert.assertTrue(historyPage.isBookingPresent(guestName),
                    "Booking not found for " + guestName);
        }

        // Cancel all bookings one by one
        for (int i = 0; i < guestNames.length; i++) {
            historyPage.cancelBooking(guestNames[i]);
            historyPage.navigateToHistoryPage();
        }

        // Verify no bookings remain
        Assert.assertTrue(historyPage.isHistoryEmpty(),
                "Not all bookings were cancelled");

        // Logout
        homePage.navigateToHomePage();
        homePage.logoutUser();
    }
}
