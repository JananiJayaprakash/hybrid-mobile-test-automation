package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class HistoryPage extends BaseAction {

	private By NavigateToHistory = AppiumBy.accessibilityId("History");

	public HistoryPage(AppiumDriver driver) {
		super(driver);
	}

	public void NavigateToHistoryPage() {
		click(NavigateToHistory);
	}

	public WebElement scrollToVideoByName(String videoName) {
		try {
			return scrollToExactText(videoName);
		} catch (Exception e) {
			return null;
		}
	}
}