package Raaonline_2.RaaonlineProject;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class InstructorsPage extends BaseAction {

	private AppiumDriver driver;
	private By navigateToInstructors = AppiumBy.accessibilityId("Instructors");

	public InstructorsPage(AppiumDriver driver) {
		super(driver);
		this.driver = driver;
	}

	public void openInstructorPage() {
		System.out.println("Navigating to Instructor Page...");
		click(navigateToInstructors);
	}

	// Scroll until text is visible
	public boolean scrollToInstructorText(String text) {
		try {
			return scrollToExactText(text) != null;
		} catch (Exception e) {
			return false;
		}
	}

	// Fetch **all visible instructors** on the screen
	public List<String> getVisibleInstructorNames() {
		List<String> names = new ArrayList<>();
		List<WebElement> elements = driver.findElements(
				AppiumBy.androidUIAutomator("new UiSelector().textMatches(\".*\")"));
		for (WebElement element : elements) {
			String text = element.getText();
			if ((text == null || text.trim().isEmpty()) && element.getAttribute("content-desc") != null) {
				text = element.getAttribute("content-desc");
			}
			if (text != null && !text.trim().isEmpty()) {
				names.add(text.trim());
			}
		}
		return names;
	}

	// Validate instructors from API
	public List<String> validateInstructorList(List<String> apiList) {
		List<String> missing = new ArrayList<>();
		for (String instructor : apiList) {
			System.out.println("Checking: " + instructor);
			boolean found = scrollToInstructorText(instructor);
			if (!found) {
				missing.add(instructor);
				System.out.println("❌ Not Found: " + instructor);
			} else {
				System.out.println("✅ Found: " + instructor);
			}
		}
		return missing;
	}
}