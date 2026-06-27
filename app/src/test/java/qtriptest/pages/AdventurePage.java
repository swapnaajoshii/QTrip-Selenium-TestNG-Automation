package qtriptest.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AdventurePage {
    private WebDriver driver;

    public AdventurePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectDurationFilter(String duration) throws InterruptedException {
        Select select = new Select(driver.findElement(By.id("duration-select")));
        select.selectByVisibleText(duration);
        Thread.sleep(3000);
    }

    public void selectCategoryFilter(String category) throws InterruptedException {
        Select select = new Select(driver.findElement(By.id("category-select")));
        select.selectByVisibleText(category);
        Thread.sleep(3000);
    }

    public void clearDurationFilter() throws InterruptedException {
        driver.findElement(By.xpath("//div[contains(@onclick,'clearDuration')]")).click();
        Thread.sleep(3000);
    }

    public void clearCategoryFilter() throws InterruptedException {
        driver.findElement(By.xpath("//div[contains(@onclick,'clearCategory')]")).click();
        Thread.sleep(3000);
    }

    public int getAdventureCount() {
        List<WebElement> cards = driver.findElements(By.xpath("//div[@id='data']/div"));
        return cards.size();
    }
}
