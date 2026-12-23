package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class BookmarksPage extends BaseAction {

	private By NavigateToBookmarks = AppiumBy.accessibilityId("Bookmarks");

	public BookmarksPage(AppiumDriver driver) {
		super(driver);
	}

	public void NavigateToBookmarksPage() {
		System.out.println("Navigating to Bookmarks Page");
		click(NavigateToBookmarks);
	}

	public void navigateToTab(String tabName) {
		switch (tabName.toLowerCase()) {
		case "videos":
			click(AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Videos\")"));
			break;
		case "ebooks":
			click(AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Ebooks\")"));
			break;
		case "slides":
			click(AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Slides\")"));
			break;
		default:
			throw new IllegalArgumentException("Unknown tab: " + tabName);
		}
	}

	// Dynamically get all Bookmarks names from the page
	public WebElement getBookmarksElementByName(String bookmarksName) {
		try {
			return scrollToExactText(bookmarksName);
		} catch (Exception e) {
			return null;
		}
	}
}