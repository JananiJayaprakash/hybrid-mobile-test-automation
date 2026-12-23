package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LatestReleasesPage extends BaseAction {

    private By NavigateLatestReleases = AppiumBy.accessibilityId("View all");

    public LatestReleasesPage(AppiumDriver driver) {
        super(driver);
    }

    public void NavigateToLatestReleasespage() {
        System.out.println("Navigating to LatestReleases Page");
        click(NavigateLatestReleases);
    }

    public void navigateToTab(String tabName) {
        click(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + escapeUiText(tabName) + "\")"));
    }

    public boolean isTabPresent(String tabName) {
        return findExactTextOrDescription(tabName) != null;
    }

    // Dynamically get all LatestReleases names from the page
    public WebElement getLatestReleasesElementByName(String latestReleasesName) {
        try {
            return scrollToExactText(latestReleasesName);
        } catch (Exception e) {
            return null;
        }
    }
}