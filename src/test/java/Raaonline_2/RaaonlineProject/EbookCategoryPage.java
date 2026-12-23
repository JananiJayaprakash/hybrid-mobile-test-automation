package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class EbookCategoryPage extends BaseAction {

	private By NavigateToEbooks = AppiumBy.accessibilityId("eBooks");

	public EbookCategoryPage(AppiumDriver driver) {
		super(driver);
	}

	public void NavigateToEbookspage() {
		click(NavigateToEbooks);
	}

	// Get UI Category Title by text
	public String getUICategoryTitle(String categoryName) {
		WebElement el = driver
				.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + categoryName + "\")"));
		return el.getText().trim();
	}

	// Get UI Ebook Name by text
	public String getUIEbookName(String ebook) {
		WebElement el = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + ebook + "\")"));
		return el.getText().trim();
	}

	public WebElement getEbbokElementByName(String ebook) {
		try {
			return scrollToExactText(ebook);
		} catch (Exception e) {
			return null;
		}
	}
}