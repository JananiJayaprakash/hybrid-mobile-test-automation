package Raaonline_2.RaaonlineProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class SubCategoryPage extends BaseAction {

    private By navigateToVideos = AppiumBy.accessibilityId("Videos");

    public SubCategoryPage(AppiumDriver driver) {
        super(driver);
    }

    public void navigateToVideosPage() {
        System.out.println("🔹 Navigating to Videos Page");
        click(navigateToVideos);
    }

    // 🔹 Scroll and click subcategory by visible text
    public void scrollAndClickSubCategory(String subCategoryName) throws Exception {
        System.out.println("🔹 Scrolling to find subcategory: " + subCategoryName);
        WebElement element = scrollToExactText(subCategoryName);
        element.click();
        System.out.println("✅ Clicked subcategory: " + subCategoryName);
    }

    public boolean scrollToCourse(String courseName) {
        try {
            return scrollToExactText(courseName) != null;
        } catch (Exception e) {
            return false;
        }
    }

    public void printVisibleText() {
        try {
            System.out.println("\n📋 === VISIBLE TEXT ON SCREEN ===");
            List<WebElement> textElements = driver.findElements(
                AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.TextView\")")
            );
            
            int count = 0;
            for (WebElement el : textElements) {
                String text = el.getText();
                if (text != null && !text.trim().isEmpty() && text.length() > 2) {
                    System.out.println("  📝 " + text);
                    count++;
                    if (count >= 30) break; // Limit output
                }
            }
            System.out.println("=".repeat(40) + "\n");
            
        } catch (Exception e) {
            System.out.println("⚠ Could not retrieve visible text");
        }
    }

    public void waitForSubcategoryHeader(String expectedHeader) {
        System.out.println("⏳ Waiting for subcategory header: " + expectedHeader);
        By header = AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"" + escapeUiText(expectedHeader) + "\")");
        wait.until(ExpectedConditions.visibilityOfElementLocated(header));
        System.out.println("✅ Subcategory loaded: " + expectedHeader);
    }

    public void waitForCourseToAppear(String courseName) {
        System.out.println("⏳ Waiting for course: " + courseName);
        By courseLocator = AppiumBy.androidUIAutomator(
                "new UiSelector().text(\"" + escapeUiText(courseName) + "\")");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(courseLocator));
        System.out.println("✅ Course visible: " + courseName);
    }
}