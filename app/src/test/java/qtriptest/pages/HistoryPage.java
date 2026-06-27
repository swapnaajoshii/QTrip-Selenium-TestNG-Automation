package qtriptest.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import qtriptest.SeleniumWrapper;

public class HistoryPage {
    private WebDriver driver;
    private String url = "https://qtrip-qa-web.labs.crio.do/pages/adventures/reservations/";

    public HistoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToHistoryPage() throws InterruptedException {
        SeleniumWrapper.navigate(driver, url);
        Thread.sleep(5000);
    }

    public boolean isBookingPresent(String searchText) {
        try {
            List<WebElement> rows = driver.findElements(By.xpath("//table//tbody[@id='reservation-table']//tr"));
            for (WebElement row : rows) {
                List<WebElement> cells = row.findElements(By.tagName("td"));
                for (WebElement cell : cells) {
                    if (cell.getText().trim().contains(searchText.trim())) {
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            return false;
        }
        return false;
    }

    public void cancelBooking(String searchText) throws InterruptedException {
        List<WebElement> rows = driver.findElements(By.xpath("//table//tbody[@id='reservation-table']//tr"));
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            for (WebElement cell : cells) {
                if (cell.getText().trim().contains(searchText.trim())) {
                    WebElement cancelButton = row.findElement(By.xpath(".//button[contains(@class,'cancel-button')]"));
                    SeleniumWrapper.click(cancelButton, driver);
                    Thread.sleep(5000);
                    return;
                }
            }
        }
    }

    public boolean isBookingCancelled(String searchText) {
        try {
            List<WebElement> rows = driver.findElements(By.xpath("//table//tbody[@id='reservation-table']//tr"));
            for (WebElement row : rows) {
                if (row.getText().contains(searchText)) {
                    return false;
                }
            }
        } catch (Exception e) {
            return true;
        }
        return true;
    }

    public boolean isHistoryEmpty() {
        try {
            List<WebElement> rows = driver.findElements(By.xpath("//table//tbody[@id='reservation-table']//tr"));
            return rows.size() == 0;
        } catch (Exception e) {
            return true;
        }
    }
}
