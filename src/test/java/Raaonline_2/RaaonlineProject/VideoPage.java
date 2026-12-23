package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class VideoPage extends Loginpage {

	private By ClkVideosBtn = AppiumBy.accessibilityId("Videos");
	private By SltCourse = AppiumBy.androidUIAutomator("new UiSelector().text(\"Demo Lectures & Notes - Anesthesia\")");
	private By SltVideoLecture = AppiumBy.androidUIAutomator("new UiSelector().text(\"Local anesthetic systemic toxicity (LAST) - Dr. Ranjith Karthekeya\")");

	public VideoPage(AppiumDriver driver) {
		super(driver);
	}

	public void NavigateToVideosPage() {
		click(ClkVideosBtn);
	}

	public void SelectcourseInList() {
		click(SltCourse);
	}
	
	public void SelectVideoLecturesInList() {
		click(SltVideoLecture);
	}
	
	
}
