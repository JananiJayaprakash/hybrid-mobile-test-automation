package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class MycoursePage extends BaseAction {
	private By NavigateToMycourse = AppiumBy.accessibilityId("My Courses, Learning Hub");

	public MycoursePage(AppiumDriver driver) {
		super(driver);
	}

	public void NavigateToMycoursePage() {
		System.out.println("Navigating to My Course Page");
		click(NavigateToMycourse);
	}

	public boolean issubcategorynameDisplayed(String subcategoryname) {
		return findExactTextOrDescription(subcategoryname) != null;
	}

	public String getUIExpiryDate() {
		try {
			List<WebElement> elements = driver.findElements(
					AppiumBy.androidUIAutomator("new UiSelector().textStartsWith(\"Valid until\")"));
			if (!elements.isEmpty()) {
				return elements.get(0).getText().replace("Valid until", "").trim();
			}
		} catch (Exception ignored) {
		}
		return "";
	}
}