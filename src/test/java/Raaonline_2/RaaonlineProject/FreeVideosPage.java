package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class FreeVideosPage extends BaseAction {

    private By navigateToFreeVideos = AppiumBy.accessibilityId("Free Videos, Explore all");

    public FreeVideosPage(AppiumDriver driver) {
        super(driver);
    }

    public void navigateToFreeVideos() {
        System.out.println("Navigating to FreeVideos Page");
        click(navigateToFreeVideos);
    }

    public WebElement getVideoElementByName(String videoName) {
        try {
            return scrollToExactText(videoName);
        } catch (Exception e) {
            return null;
        }
    }
}