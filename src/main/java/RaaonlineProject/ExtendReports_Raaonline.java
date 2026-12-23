package RaaonlineProject;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.annotations.BeforeTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendReports_Raaonline {
    static ExtentReports extent;

    @BeforeTest
    public static ExtentReports getReporterObject() {

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String reportPath = System.getProperty("user.dir") + "\\reports\\index_" + timestamp + ".html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);

        String latestPath = System.getProperty("user.dir") + "\\reports\\latest.html";
        ExtentSparkReporter latestReporter = new ExtentSparkReporter(latestPath);

        reporter.config().setReportName("Web Automation Results");
        reporter.config().setDocumentTitle("Test Result");

        latestReporter.config().setReportName("Web Automation Results");
        latestReporter.config().setDocumentTitle("Latest Test Result");

        extent = new ExtentReports();
        extent.attachReporter(reporter, latestReporter);
        extent.setSystemInfo("Tester", "Janani");

        return extent;
    }
}

	