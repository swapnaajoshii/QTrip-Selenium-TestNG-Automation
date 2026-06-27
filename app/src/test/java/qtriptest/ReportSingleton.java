package qtriptest;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

public class ReportSingleton {
    private static ExtentReports extent;

    public static ExtentReports getExtentReports() {
        if (extent == null) {
            extent = new ExtentReports(System.getProperty("user.dir") + "/extent-report.html", true);
            extent.loadConfig(new File(System.getProperty("user.dir") + "/src/test/resources/extent-config.xml"));
        }
        return extent;
    }

    public static ExtentTest createTest(String testName, String description) {
        return getExtentReports().startTest(testName, description);
    }

    public static void endTest(ExtentTest test) {
        getExtentReports().endTest(test);
    }

    public static void flush() {
        if (extent != null) {
            extent.flush();
        }
    }

    public static void close() {
        if (extent != null) {
            extent.close();
        }
    }

    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            String destination = System.getProperty("user.dir") + "/screenshots/" + screenshotName + ".png";
            File destFile = new File(destination);
            destFile.getParentFile().mkdirs();
            FileUtils.copyFile(source, destFile);
            return destination;
        } catch (Exception e) {
            return null;
        }
    }
}
