package Raaonline_2.RaaonlineProject.ExamZonePages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class ExamZonePageOnbording {

	private final WebDriverWait wait;
	private final Random random = new Random();
	private final By examZoneTile = AppiumBy.accessibilityId("Exam Zone, Practice for your exams");
	private final By createMyPlan = AppiumBy.accessibilityId("Create My Plan");

	public ExamZonePageOnbording(AppiumDriver driver) {
		Objects.requireNonNull(driver, "Appium driver must not be null");
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	}

	public void openExamZoneFromHome() {
		wait.until(ExpectedConditions.elementToBeClickable(examZoneTile)).click();
	}

	public List<String> selectRandomAnswers(List<List<String>> allOptions) {

		if (allOptions == null || allOptions.isEmpty()) {
			throw new IllegalArgumentException("No exam-zone questions or options were provided");
		}

		List<String> selectedAnswers = new ArrayList<>();

		for (List<String> options : allOptions) {

			if (options == null || options.isEmpty()) {
				throw new IllegalArgumentException("No options available for question");
			}

			if (options.stream().anyMatch(option -> option == null || option.trim().isEmpty())) {
				throw new IllegalArgumentException("Question options must contain non-empty text");
			}

			int optionIndex = random.nextInt(options.size());
			String answer = options.get(optionIndex);
			String optionLetter = String.valueOf((char) ('A' + optionIndex));

			WebElement option = waitForClickable(answer, answerTextLocator(answer), AppiumBy.accessibilityId(answer),
					AppiumBy.accessibilityId(optionLetter + ", " + answer),
					By.xpath("//*[@text=" + xpathLiteral(answer) + "]"));

			option.click();

			selectedAnswers.add(answer);
			System.out.println("Question " + selectedAnswers.size() + " selected answer: " + answer);
		}

		return selectedAnswers;
	}

	private String xpathLiteral(String value) {

		if (!value.contains("'")) {
			return "'" + value + "'";
		}

		if (!value.contains("\"")) {
			return "\"" + value + "\"";
		}

		String[] parts = value.split("'", -1);

		return "concat('" + String.join("', \"'\", '", parts) + "')";
	}

	private By answerTextLocator(String answer) {
		String escapedAnswer = answer.replace("\\", "\\\\").replace("\"", "\\\"");
		return AppiumBy.androidUIAutomator("new UiSelector().text(\"" + escapedAnswer + "\")");
	}

	private WebElement waitForClickable(String answer, By... locators) {
		try {
			return wait.until(driver -> {
				for (By locator : locators) {
					for (WebElement element : driver.findElements(locator)) {
						if (element.isDisplayed() && element.isEnabled()) {
							return element;
						}
					}
				}
				return null;
			});
		} catch (TimeoutException e) {
			throw new IllegalStateException(
					"Could not find a clickable onboarding answer by accessibility label or visible text. "
							+ "Answer accessibility ID: " + answer,
					e);
		}
	}

	public boolean isCreateMyPlanVisible() {
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(createMyPlan)).isDisplayed();
		} catch (TimeoutException e) {
			return false;
		}
	}

	public void clickCreateMyPlan() {
		wait.until(ExpectedConditions.elementToBeClickable(createMyPlan)).click();
	}

	public boolean isNoSchedulesYetVisible() {
		try {
			By noSchedules = AppiumBy.androidUIAutomator(
					"new UiSelector().text(\"No Schedules Yet\")");
			return wait.until(ExpectedConditions.visibilityOfElementLocated(noSchedules)).isDisplayed();
		} catch (TimeoutException e) {
			return false;
		}
	}
}