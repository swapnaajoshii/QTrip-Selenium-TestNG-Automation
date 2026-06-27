package qtriptest;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

public class ReportSingleton {
    private static ExtentReports extent;

    public static ExtentReports getExtentReports() {
        if (extent == null) {
            extent = new ExtentReports(System.getProperty("user.dir") + "/extent-report.html", true);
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
}
