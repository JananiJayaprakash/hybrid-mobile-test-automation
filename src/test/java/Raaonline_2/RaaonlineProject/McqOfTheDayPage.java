package Raaonline_2.RaaonlineProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class McqOfTheDayPage {

	private final WebDriverWait wait;

	public McqOfTheDayPage(AppiumDriver driver) {
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	public void openMcqOfTheDayFromHome() {
		String uiSelector = "new UiScrollable(new UiSelector().scrollable(true)).setMaxSearchSwipes(10)"
				+ ".scrollIntoView(new UiSelector().text(\"MCQ of the Day\"))";
		WebElement mcqOfTheDay = wait.until(ExpectedConditions.elementToBeClickable(
				AppiumBy.androidUIAutomator(uiSelector)));
		mcqOfTheDay.click();
	}

	private By getTextLocator(String text) {
		String safeText = text.replace("\\", "\\\\").replace("\"", "\\\"");
		return AppiumBy.androidUIAutomator("new UiSelector().text(\"" + safeText + "\")");
	}

	public boolean verifyQuestion(String apiQuestion) {
		WebElement question = wait.until(ExpectedConditions.visibilityOfElementLocated(getTextLocator(apiQuestion)));
		return question.isDisplayed();
	}

	public void verifyOptions(List<String> apiOptions) {
		for (String option : apiOptions) {
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(getTextLocator(option)));
			if (!element.isDisplayed()) {
				throw new AssertionError("Option not displayed: " + option);
			}
			System.out.println("Verified UI option: " + option);
		}
	}

	public void clickCorrectAnswer(String correctAnswer) {
		WebElement answer = wait.until(ExpectedConditions.elementToBeClickable(getTextLocator(correctAnswer)));
		answer.click();
		System.out.println("Clicked correct answer: " + correctAnswer);
	}

	public void clickCheckAnswer() {
		By locator = AppiumBy.androidUIAutomator("new UiSelector().text(\"Check Answer\")");
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

	public void clickViewExplanation() {
		By locator = AppiumBy.androidUIAutomator("new UiSelector().text(\"View Explanation\")");
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

	public boolean verifyAnswerPage(String correctAnswer) {
		WebElement answer = wait.until(ExpectedConditions.visibilityOfElementLocated(getTextLocator(correctAnswer)));
		return answer.isDisplayed();
	}
}