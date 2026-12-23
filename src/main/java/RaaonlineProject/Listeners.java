package RaaonlineProject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import BaseClass.baseclassnew;

public class Listeners implements ITestListener {
	private final ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	private final ExtentReports extent = ExtendReports_Raaonline.getReporterObject();

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest node = extent.createTest(result.getMethod().getMethodName());
		test.set(node);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.get().log(Status.PASS, "Test passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		ExtentTest node = test.get();
		if (node == null) {
			node = extent.createTest(result.getMethod().getMethodName());
			test.set(node);
		}

		node.log(Status.FAIL, result.getThrowable());
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String artifactDir = System.getProperty("user.dir") + "\\test-output\\artifacts\\"
				+ result.getMethod().getMethodName() + "_" + timestamp;
		new File(artifactDir).mkdirs();

		captureScreenshot(artifactDir, node);
		captureLogcat(artifactDir, node);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		if (test.get() == null) {
			test.set(extent.createTest(result.getMethod().getMethodName()));
		}
		test.get().log(Status.SKIP, "Test skipped");
	}

	private void captureScreenshot(String artifactDir, ExtentTest node) {
		try {
			if (baseclassnew.driver == null)
				return;
			File source = baseclassnew.driver.getScreenshotAs(OutputType.FILE);
			File destination = new File(artifactDir + "\\screenshot.png");
			FileUtils.copyFile(source, destination);
			node.addScreenCaptureFromPath(destination.getAbsolutePath(), "Failure screenshot");
		} catch (Exception e) {
			node.log(Status.WARNING, "Screenshot capture failed: " + e.getMessage());
		}
	}

	private void captureLogcat(String artifactDir, ExtentTest node) {
		try {
			Process process = Runtime.getRuntime().exec("adb logcat -d -v threadtime");
			File logFile = new File(artifactDir + "\\logcat.txt");
			try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
					FileWriter writer = new FileWriter(logFile)) {
				String line;
				while ((line = reader.readLine()) != null) {
					writer.write(line);
					writer.write(System.lineSeparator());
				}
			}
			process.waitFor();
			node.info("Logcat artifact: " + logFile.getAbsolutePath());
		} catch (Exception e) {
			node.log(Status.WARNING, "Logcat capture failed: " + e.getMessage());
		}
	}

	@Override
	public void onStart(ITestContext context) {}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}