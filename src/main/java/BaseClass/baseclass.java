package BaseClass;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.OutputType;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.apache.commons.io.FileUtils;

public class baseclass {
	public static AppiumDriver driver;
	public AppiumDriverLocalService service;

	@BeforeClass
	public void configureAppium() throws MalformedURLException {
		service = new AppiumServiceBuilder()
				.withAppiumJS(new File("C:\\nvm4w\\nodejs\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1")
				.usingPort(4723)
				.build();
		service.start();

		UiAutomator2Options options = new UiAutomator2Options();

		options.setDeviceName("samsung Testing");
		options.setApp(
				"C:\\Users\\janan\\eclipse-workspace-new\\appium_raaonline_2.0\\RaaonlineProject\\src\\main\\java\\Resourses\\Janbuild.apk");

		driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		System.out.println("App launched successfully!");
	}

	public String getScreenshotPath(String testCaseName, AppiumDriver driver) throws IOException {
		File source = driver.getScreenshotAs(OutputType.FILE);
		String destinationFilePath = System.getProperty("user.dir") + "\\reports\\" + testCaseName + ".png";
		// FileUtils.copyFile(source, new File(destinationFile));
		try {
			FileUtils.copyFile(source, new File(destinationFilePath));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return destinationFilePath;
	}

	@AfterClass
	public void tearDown() throws InterruptedException {

		try {
			Thread.sleep(2000); // pause 2 seconds before closing session
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		if (driver != null) {
			driver.quit();
		}
		if (service != null && service.isRunning()) {
			service.stop();
		}
		System.out.println("\n⏳ Waiting 10 seconds before next test starts...\n");
		Thread.sleep(7000);
	}
}
