package Raaonline_2.RaaonlineProject;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.TimeoutException;

import UtilsClasses.BaseAction;
import java.util.List;

public class Loginpage extends BaseAction {

	private By usernameField = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter your email or phone no\")");
	private By passwordField = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter your password\")");
	private By loginButton = AppiumBy.accessibilityId("Login");
	private By homeElement = AppiumBy.accessibilityId("Home");

	public Loginpage(AppiumDriver driver) {
		super(driver);
	}

	public void enterUsername(String username) {
		WebElement element = waitForVisible(usernameField);
		element.clear();
		element.sendKeys(username);
	}

	public void enterPassword(String password) {
		WebElement element = waitForVisible(passwordField);
		element.clear();
		element.sendKeys(password);
		hideKeyboard();
	}

	public void clickLogin() {
		click(loginButton);
	}

	public boolean isLoginSuccessful() {
		try {
			return waitForVisible(homeElement).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public String waitForLoginError(List<String> apiErrorMessages) {
		if (apiErrorMessages == null || apiErrorMessages.isEmpty()) {
			throw new IllegalArgumentException("No API login error messages were provided");
		}

		By[] errorLocators = apiErrorMessages.stream()
				.map(String::trim)
				.filter(text -> !text.isEmpty())
				.map(text -> AppiumBy.androidUIAutomator(
						"new UiSelector().text(\"" + escapeUiAutomatorText(text) + "\")"))
				.toArray(By[]::new);

		if (errorLocators.length == 0) {
			throw new IllegalArgumentException("API login error messages contain no text");
		}

		try {
			for (By locator : errorLocators) {
				try {
					WebElement element = wait.until(
							ExpectedConditions.visibilityOfElementLocated(locator));
					String appText = element.getText();
					if (appText == null || appText.trim().isEmpty()) {
						appText = element.getAttribute("content-desc");
					}
					if (appText != null) {
						return appText.trim();
					}
				} catch (TimeoutException ignored) {
				}
			}
		} catch (Exception ignored) {
		}

		return null;
	}

	private String escapeUiAutomatorText(String text) {
		return text.replace("\\", "\\\\").replace("\"", "\\\"");
	}
}