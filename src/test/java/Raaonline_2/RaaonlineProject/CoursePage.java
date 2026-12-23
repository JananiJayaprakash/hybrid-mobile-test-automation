package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class CoursePage extends BaseAction {
	private By NavigateToVideos = AppiumBy.accessibilityId("Videos");

	public CoursePage(AppiumDriver driver) {
		super(driver);
	}

	public void NavigateToVideosPage() {
		System.out.println("Navigating to Videos Page");
		click(NavigateToVideos);
	}

	// Scroll to subcategory and verify it with exact text or content description
	public boolean scrollAndVerifySubCategoryByText(String subCatName) {
		try {
			WebElement subCat = scrollToExactText(subCatName);
			return subCat != null && subCat.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void scrollAndClickSubCategoryByText(String subCatName) {
		try {
			WebElement subCat = scrollToExactText(subCatName);
			subCat.click();
		} catch (Exception e) {
			throw new RuntimeException("Subcategory not found: " + subCatName, e);
		}
	}

	// Verify the API course name using exact text before clicking
	public boolean scrollAndVerifyCourseByText(String courseName) {
		try {
			WebElement course = scrollToExactText(courseName);
			return course != null && course.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void scrollAndClickCourseByText(String courseName) {
		try {
			WebElement course = scrollToExactText(courseName);
			course.click();
		} catch (Exception e) {
			throw new RuntimeException("Course not found: " + courseName, e);
		}
	}

	// Verify the course name after opening the course details screen
	public boolean verifyCourseNameOnDetailsScreen(String courseName) {
		String escaped = escapeUiText(courseName);
		By[] locators = {
				AppiumBy.androidUIAutomator("new UiSelector().text(\"" + escaped + "\")"),
				AppiumBy.androidUIAutomator("new UiSelector().description(\"" + escaped + "\")"),
				AppiumBy.accessibilityId(courseName),
				By.xpath("//*[@text='" + courseName.replace("'", "&apos;") + "' or @content-desc='" + courseName.replace("'", "&apos;") + "']")
		};

		for (By locator : locators) {
			try {
				return waitForVisible(locator) != null;
			} catch (Exception ignored) {
			}
		}
		return false;
	}

	// Verify the course-details section used in the UI, e.g. "Free Lectures & Curriculum...."
	public boolean verifyFreeLecturesAndCurriculumVisible() {
		By[] locators = {
				AppiumBy.androidUIAutomator("new UiSelector().text(\"Free Lectures & Curriculum....\")"),
				AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Free Lectures\")"),
				AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Curriculum\")"),
				AppiumBy.accessibilityId("Free Lectures & Curriculum...."),
				By.xpath("//*[contains(@text,'Free Lectures') or contains(@content-desc,'Free Lectures') or contains(@text,'Curriculum') or contains(@content-desc,'Curriculum')]")
		};

		for (By locator : locators) {
			try {
				return waitForVisible(locator) != null;
			} catch (Exception ignored) {
			}
		}
		return false;
	}
}