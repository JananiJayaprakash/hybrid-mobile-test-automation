package Raaonline_2.RaaonlineProject;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class SearchPage extends BaseAction {

	private By SearchIcon = AppiumBy.androidUIAutomator("new UiSelector().description(\"Search\")");

	public SearchPage(AppiumDriver driver) {
		super(driver);
	}

	public void SearchIcon() {
		System.out.println("Navigating to Search Page");
		click(SearchIcon);
	}

	public void enterSearchQuery(String query) {
		WebElement searchBox = driver.findElement(AppiumBy.androidUIAutomator(
				"new UiSelector().resourceId(\"search\").className(\"android.widget.EditText\")"));
		searchBox.clear();
		searchBox.sendKeys(query);
		hideKeyboard();
	}

	public boolean scrollToSearchText(String text) {
		try {
			return scrollToExactText(text) != null;
		} catch (Exception e) {
			return false;
		}
	}

	public List<String> getUiSearchResults() {
		List<String> names = new ArrayList<>();
		List<WebElement> searchResults = driver.findElements(
				AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\".*search_name$\")"));
		for (WebElement element : searchResults) {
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
}