package petstore.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/reports/API_ExtentReport.html";

            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
            reporter.config().setReportName("PetStore API Automation Report");
            reporter.config().setDocumentTitle("API Test Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("Tester", "Aravindh");
            extent.setSystemInfo("Framework", "Rest Assured + TestNG");
            extent.setSystemInfo("Environment", "PetStore Swagger API");
        }
        return extent;
    }
}
