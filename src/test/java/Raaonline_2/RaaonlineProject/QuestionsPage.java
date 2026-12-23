package Raaonline_2.RaaonlineProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import UtilsClasses.BaseAction;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class QuestionsPage extends BaseAction {

    // 🔹 Next Button Locator (your existing locator)
    private By NextQuestion =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().className(\"com.horcrux.svg.J\").instance(7)"
            );

    public QuestionsPage(AppiumDriver driver) {
        super(driver);
    }

    // 🔹 Click Next Question
    public void clickNextQuestion() {
        click(NextQuestion);
        System.out.println("➡ Clicked Next Question");
    }

    // 🔹 Verify Question Text from UI
    public String getUIQuestions(String question) {

        WebElement el = driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"" + question + "\")"
                )
        );

        return el.getText();
    }

    // 🔹 Convert Index → A, B, C, D, E
    public String getOptionLetter(int index) {
        return String.valueOf((char) ('A' + index));
    }

    // 🔥 Click Correct Answer Dynamically
    public void clickCorrectAnswer(String optionText, int index) {

        String optionLetter = getOptionLetter(index);

        String accessibilityId = optionLetter + ", " + optionText;

        System.out.println("🔹 Clicking Correct Answer: " + accessibilityId);

        WebElement optionElement = driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().description(\""
                                + accessibilityId + "\")"
                )
        );

        optionElement.click();
    }
}