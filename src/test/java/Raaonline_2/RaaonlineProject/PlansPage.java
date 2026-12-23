package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.time.Duration;
import java.util.Arrays;

public class PlansPage extends BaseAction {

	private By selectProfile = AppiumBy.accessibilityId("JP");
	private By navigateToPlans = AppiumBy.androidUIAutomator("new UiSelector().text(\"View Plans\")");
	private By navigateToMycourse = AppiumBy.androidUIAutomator("new UiSelector().text(\"Go to My Courses\")");

	private AppiumDriver driver;

	public PlansPage(AppiumDriver driver) {
		super(driver);
		this.driver = driver;
	}

	// Navigate to Profile Page
	public void navigateToProfilePage() {
		System.out.println("Navigating to Profile page");
		click(selectProfile);
	}

	// Navigate to Plans Page
	public void navigateToPlansPage() {
		System.out.println("Navigating to Plans page");
		click(navigateToPlans);
	}

	public void NavigateToMycoursePage() {
		System.out.println("Navigating to My course page");
		click(navigateToMycourse);
	}

	// Check if a plan is visible on screen
	public boolean isPlanDisplayed(String planName) {
		return findExactTextOrDescription(planName) != null;
	}

	// Horizontal swipe until the plan is found (modern W3C Actions)
	public void horizontalSwipeToElement(String planName) {
		int maxSwipes = 3;
		int screenWidth = driver.manage().window().getSize().width;
		int screenHeight = driver.manage().window().getSize().height;
		int startX = (int) (screenWidth * 0.8);
		int endX = (int) (screenWidth * 0.2);
		int y = (int) (screenHeight * 0.5);
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		for (int i = 0; i < maxSwipes; i++) {
			WebElement element = findExactTextOrDescription(planName);
			if (element != null) {
				element.click();
				return;
			}
			Sequence swipe = new Sequence(finger, 1);
			swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), startX, y));
			swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
			swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), endX, y));
			swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
			driver.perform(Arrays.asList(swipe));
		}
		throw new RuntimeException("Plan not found: " + planName);
	}

	public void clickPayButtonByPrice(String offerPrice) {
		String priceText = offerPrice.contains(".") ? offerPrice.split("\\.")[0] : offerPrice;
		String exactPayText = "Pay ₹ " + priceText;
		click(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + escapeUiText(exactPayText) + "\")"));
	}

}