package Raaonline_2.RaaonlineProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Api_Files.Category_Api;
import BaseApi.Login_Api;
import UtilsClasses.ConfigManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class CategoryPage extends Loginpage {
	AppiumDriver driver;
	WebDriverWait wait;

	private By ChangeCategory = AppiumBy.androidUIAutomator("new UiSelector().text(\"Emergency Medicine\")");

	public String ChangeCategoryToEM() {
		System.out.println("Changing category to EM");
		click(ChangeCategory);
		return "Emergency Medicine";
	}

	public CategoryPage(AppiumDriver driver) {
		super(driver);
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public void selectCategory(String categoryName) throws Exception {

		By category = AppiumBy.accessibilityId(categoryName);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(category)).click();

		System.out.println("✅ Category selected in UI: " + categoryName);

		int newCategoryId = Category_Api.getCategoryIdByName(categoryName);
		Login_Api.categoryId = newCategoryId;
		ConfigManager.saveCategoryId(newCategoryId);

	}
}
