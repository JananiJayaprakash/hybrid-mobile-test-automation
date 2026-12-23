package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class RegisterPage extends BaseAction {

	private By createAccountBtn = AppiumBy.accessibilityId("Create account");
	private By ChooseAccount = AppiumBy
			.androidUIAutomator("new UiSelector().resourceId(\"com.google.android.gms:id/container\").instance(1)");
	private By Continue = AppiumBy.androidUIAutomator("new UiSelector().text(\"Continue\")");
	private By firstName = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter your first name\")");
	private By lastName = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter your last name\")");
	private By email = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter your email\")");
	private By phone = AppiumBy.accessibilityId("Phone Number input");
	private By password = AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter your password\")");
	private By CreateBtn = AppiumBy.androidUIAutomator("new UiSelector().text(\"Create Account\").instance(1)");
	private By ContinueBtn = AppiumBy.accessibilityId("Continue");
	private By selectSpeciality = AppiumBy.accessibilityId("Select your speciality");
	private By selectCountry = AppiumBy.accessibilityId("Select your country");
	private By selectState = AppiumBy.accessibilityId("Select your state");
	private By selectCollege = AppiumBy.accessibilityId("Select your college");
	private By SubmitBtn = AppiumBy.accessibilityId("Submit");

	public RegisterPage(AppiumDriver driver) {
		super(driver);
	}

	public void createAccount() {
		click(createAccountBtn);
	}

	public void ChooseYourAccount() {
		System.out.println("Choose Your Account");
		click(ChooseAccount);
	}

	public void ClickContinue() {
		System.out.println("Clicking Login");
		click(Continue);
	}

	public void enterFirstName(String fname) {
		type(firstName, fname);
	}

	public void enterLastName(String lname) {
		type(lastName, lname);
	}

	public void enterEmail(String mail) {
		type(email, mail);
	}

	public void enterPhone(String phoneNo) {
		type(phone, phoneNo);
	}

	public void enterPassword(String pass) {
		type(password, pass);
		hideKeyboard();
	}

	public void clickNext() {
		click(CreateBtn);
	}

	public void clickContinue() {
		click(ContinueBtn);
	}

	public void chooseSpeciality() {
		click(selectSpeciality);
	}

	public void SelectCountry() {
		click(selectCountry);
	}

	public void selectState() {
		click(selectState);
	}

	public void SelectCollege() {
		click(selectCollege);
	}

	public void clickSubmit() {
		click(SubmitBtn);
	}
}
