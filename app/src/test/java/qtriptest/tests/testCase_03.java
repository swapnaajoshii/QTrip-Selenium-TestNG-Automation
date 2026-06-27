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
import qtriptest.pages.AdventurePage;
import qtriptest.pages.HomePage;
import qtriptest.pages.LoginPage;
import qtriptest.pages.RegisterPage;

public class testCase_03 {
    private WebDriver driver;
    private HomePage homePage;
    private RegisterPage registerPage;
    private LoginPage loginPage;
    private AdventurePage adventurePage;
    private AdventureDetailsPage adventureDetailsPage;

    @BeforeTest(alwaysRun = true, enabled = true)
    public void setup() throws MalformedURLException {
        driver = DriverFactory.getDriver();
        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        adventurePage = new AdventurePage(driver);
        adventureDetailsPage = new AdventureDetailsPage(driver);
    }

    @Test(description = "Verify booking an adventure", dataProvider = "data-provider", dataProviderClass = DP.class, priority = 3, groups = {"Booking and Cancellation Flow"}, enabled = true)
    public void TestCase03(String username, String password, String cityName, String adventureName,
            String guestName, String date, String count) throws InterruptedException {
        // Register and login
        homePage.navigateToHomePage();
        registerPage.registerUser(username, password, password, true);
        loginPage.loginUser(registerPage.lastGeneratedUsername, password);

        // Search and select city
        driver.get("https://qtrip-qa-web.labs.crio.do");
        Thread.sleep(3000);
        homePage.searchCity(cityName);
        homePage.selectCity(cityName);
        Thread.sleep(5000);

        // Click on the adventure
        WebElement adventure = driver.findElement(
                By.xpath("//h5[text()='" + adventureName + "']/ancestor::a"));
        adventure.click();
        Thread.sleep(5000);

        // Book the adventure
        adventureDetailsPage.bookAdventure(guestName, date, count);

        // Verify booking is successful
        Assert.assertTrue(adventureDetailsPage.isBookingSuccessful(),
                "Booking was not successful");

        // Logout
        homePage.navigateToHomePage();
        homePage.logoutUser();
    }
}
