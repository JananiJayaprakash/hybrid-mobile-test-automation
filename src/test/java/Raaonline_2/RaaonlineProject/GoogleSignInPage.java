package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class GoogleSignInPage extends BaseAction {

	// Locators
	private By SignInButton = AppiumBy.androidUIAutomator("new UiSelector().description(\" Sign in with Google\")");
	private By ChooseAccount = AppiumBy
			.androidUIAutomator("new UiSelector().resourceId(\"com.google.android.gms:id/container\").instance(1)");
	private By Continue = AppiumBy.androidUIAutomator("new UiSelector().text(\"Continue\")");

	// Constructor
	public GoogleSignInPage(AppiumDriver driver) {
		super(driver);
	}

	// Actions
	public void ClickSignIn() {
		System.out.println("Clicking Signin button");
		click(SignInButton);
	}

	public void ChooseYourAccount() {
		System.out.println("Choose Your Account");
		click(ChooseAccount);
	}

	public void ClickContinue() {
		System.out.println("Clicking Login");
		click(Continue);
	}

}
