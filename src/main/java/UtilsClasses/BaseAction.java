package UtilsClasses;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.HidesKeyboard;

public class BaseAction {

    protected AppiumDriver driver;
    protected WebDriverWait wait;

    public BaseAction(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void click(By locator) {
        waitForClickable(locator).click();
    }

    public void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.click();
        element.clear();
        element.sendKeys(text);
    }

    public void clear(By locator) {
        WebElement element = waitForVisible(locator);
        element.click();
        element.clear();
    }

    public void hideKeyboard() {
        try {
            ((HidesKeyboard) driver).hideKeyboard();
        } catch (Exception ignored) {}
    }

    public String getAttribute(By locator, String attribute) {
        return waitForVisible(locator).getAttribute(attribute);
    }

	public void scrollAndClick(String visibleText) {
		String uiSelector = "new UiScrollable(new UiSelector().scrollable(true))"
				+ ".scrollIntoView(new UiSelector().text(\"" + visibleText + "\"))";

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		WebElement element = wait
				.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.androidUIAutomator(uiSelector)));

		element.click();
	}

    public boolean waitUntilVisible(By locator, int timeoutSeconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean waitUntilAbsent(By locator, int timeoutSeconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                    .until(ExpectedConditions.invisibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public WebElement scrollToText(String text) {
        String escaped = text.replace("\"", "\\\"");
        By locator = AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".scrollIntoView(new UiSelector().textContains(\"" + escaped + "\"))");
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public WebElement scrollToExactText(String text) {
        String escaped = text.replace("\\", "\\\\").replace("\"", "\\\"");

        // Do not start scrolling until exact text/content-description was checked.
        WebElement element = findExactTextOrDescriptionNow(text);
        if (element != null) {
            return element;
        }

        org.openqa.selenium.Dimension screen = driver.manage().window().getSize();
        int left = (int) (screen.getWidth() * 0.10);
        int width = (int) (screen.getWidth() * 0.80);
        int top = (int) (screen.getHeight() * 0.25);
        int height = (int) (screen.getHeight() * 0.50);

        for (int attempt = 1; attempt <= 18; attempt++) {
            Map<String, Object> args = new HashMap<>();
            args.put("left", left);
            args.put("top", top);
            args.put("width", width);
            args.put("height", height);
            args.put("direction", "down");
            args.put("percent", 0.55);

            try {
                driver.executeScript("mobile: scrollGesture", args);
            } catch (Exception e) {
                // Continue with UiAutomator fallback if mobile scrollGesture is unavailable.
                try {
                    String fallback = "new UiScrollable(new UiSelector().scrollable(true)).setMaxSearchSwipes(1).scrollForward()";
                    driver.findElement(AppiumBy.androidUIAutomator(fallback));
                } catch (Exception ignored) {
                }
            }

            element = findExactTextOrDescriptionNow(text);
            if (element != null) {
                return element;
            }
        }

        throw new org.openqa.selenium.NoSuchElementException(
                "Exact UI text or content-description not found after controlled scrolling: " + text);
    }

    public WebElement findExactTextOrDescriptionNow(String text) {
        String escaped = text.replace("\\", "\\\\").replace("\"", "\\\"");
        String normalized = text.trim();
        String whitespaceTolerantRegex = "^\\s*" + java.util.regex.Pattern.quote(normalized) + "\\s*$";
        String escapedRegex = whitespaceTolerantRegex.replace("\\", "\\\\").replace("\"", "\\\"");
        By[] locators = {
                AppiumBy.androidUIAutomator("new UiSelector().text(\"" + escaped + "\")"),
                AppiumBy.androidUIAutomator("new UiSelector().textMatches(\"" + escapedRegex + "\")"),
                AppiumBy.androidUIAutomator("new UiSelector().description(\"" + escaped + "\")")
        };

        for (By locator : locators) {
            try {
                for (WebElement element : driver.findElements(locator)) {
                    if (element.isDisplayed()) {
                        return element;
                    }
                }
            } catch (Exception ignored) {
            }
        }
        return null;
    }

    public WebElement findExactTextOrDescription(String text) {
        try {
            return scrollToExactText(text);
        } catch (Exception e) {
            return null;
        }
    }

    public String escapeUiText(String text) {
        return text == null ? "" : text.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}