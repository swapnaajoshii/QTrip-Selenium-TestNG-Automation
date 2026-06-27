package qtriptest.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import qtriptest.SeleniumWrapper;

public class AdventurePage {
    private WebDriver driver;

    public AdventurePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectDurationFilter(String duration) throws InterruptedException {
        WebElement durationSelect = SeleniumWrapper.findElementWithRetry(driver, By.id("duration-select"), 3);
        Select select = new Select(durationSelect);
        select.selectByVisibleText(duration);
        Thread.sleep(3000);
    }

    public void selectCategoryFilter(String category) throws InterruptedException {
        WebElement categorySelect = SeleniumWrapper.findElementWithRetry(driver, By.id("category-select"), 3);
        Select select = new Select(categorySelect);
        select.selectByVisibleText(category);
        Thread.sleep(3000);
    }

    public void clearDurationFilter() throws InterruptedException {
        WebElement clearBtn = SeleniumWrapper.findElementWithRetry(driver, By.xpath("//div[contains(@onclick,'clearDuration')]"), 3);
        SeleniumWrapper.click(clearBtn, driver);
        Thread.sleep(3000);
    }

    public void clearCategoryFilter() throws InterruptedException {
        WebElement clearBtn = SeleniumWrapper.findElementWithRetry(driver, By.xpath("//div[contains(@onclick,'clearCategory')]"), 3);
        SeleniumWrapper.click(clearBtn, driver);
        Thread.sleep(3000);
    }

    public int getAdventureCount() {
        List<WebElement> cards = driver.findElements(By.xpath("//div[@id='data']/div"));
        return cards.size();
    }
}
