package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class McqCategoryPage extends BaseAction {

	private By NavigateToMcqs = AppiumBy.androidUIAutomator("new UiSelector().description(\"MCQs\")");
	private By ViewPlansPopUp = AppiumBy.androidUIAutomator("new UiSelector().text(\"Upgrade to Premium\")");
	private By StartTest = AppiumBy.androidUIAutomator("new UiSelector().text(\"Start Test\")");

	public McqCategoryPage(AppiumDriver driver) {
		super(driver);
	}

	public void NavigateToMcqspage() {
		click(NavigateToMcqs);
	}

	public WebElement getMcqByName(String mcqCategoryName, String mcqName) {
		try {
			WebElement exact = scrollToExactText(mcqName);
			if (exact != null) {
				return exact;
			}
		} catch (Exception ignored) {
		}
		return findExactTextOrDescription(mcqName);
	}

	public WebElement getMcqElementByName(String mcqName) {
		try {
			return scrollToExactText(mcqName);
		} catch (Exception e) {
			return null;
		}
	}

	public boolean isMcqPurchased() {
		try {
			WebElement upgradePopup = driver.findElement(ViewPlansPopUp);
			if (upgradePopup.isDisplayed()) {
				System.out.println("   ❌ MCQ NOT Purchased - Upgrade popup displayed");
//				// driver.navigate().back();
				return false;
			}
		} catch (Exception e) {
		}
		try {
			WebElement startTestBtn = driver.findElement(StartTest);
			if (startTestBtn.isDisplayed()) {
				System.out.println("   ✅ MCQ Purchased - Start Test button displayed");
				return true;
			}
		} catch (Exception e) {
		}
		return false;
	}

	public void StartTest() {
		click(StartTest);
	}
}