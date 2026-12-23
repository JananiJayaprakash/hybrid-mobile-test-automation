package BaseClass;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class baseclassnew {

	public static AppiumDriver driver;
	public static AppiumDriverLocalService service;

	@BeforeSuite
	public void configureAppium() throws MalformedURLException {

		service = new AppiumServiceBuilder()
				.withAppiumJS(new File("C:\\nvm4w\\nodejs\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).build();
		service.start();

		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("samsung Testing");

		options.setNoReset(true);
		options.setFullReset(false);

		// options.setApp("Janbuild.apk");
		options.setDeviceName("samsung Testing");
		options.setApp("C:\\Users\\janan\\MobileTestLabHybridstesting\\HybridTestingProject\\src\\main\\java\\Resourses\\Dec-17.apk");

		driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
		System.out.println("✅ App launched (session preserved)");
	}

	@AfterSuite
	public void tearDown() {

		if (driver != null) {
			driver.quit();
		}

		if (service != null && service.isRunning()) {
			service.stop();
		}
		System.out.println("🛑 Appium session closed");

	}
	
	@AfterMethod
	public void navigateBack() throws InterruptedException {
		Thread.sleep(3000);
		driver.navigate().back();
	}

}