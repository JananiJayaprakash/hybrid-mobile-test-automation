package TestFiles;
import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.Questions_Api;
import Raaonline_2.RaaonlineProject.QuestionsPage;
@Test(priority = 2)
public class QuestionsTest extends McqCategoryTest {

    @Test(priority = 2)
    public void verifyAndAttemptAllQuestions() throws InterruptedException {

        System.out.println("🚀 Starting Questions Test");

        // 🔹 Step 1: Call API
        Questions_Api.Get_QuestionsforUser();

        // 🔹 Step 2: Create Page Object
        QuestionsPage questionsPage = new QuestionsPage(driver);

        int totalQuestions = Questions_Api.QuestionsList.size();

        Assert.assertTrue(totalQuestions > 0,
                "❌ API returned NO questions!");

        System.out.println("✅ Found " + totalQuestions + " questions");

        // 🔥 Step 3: Loop Through All Questions
        for (int i = 0; i < totalQuestions; i++) {

            System.out.println("📌 Attempting Question: " + (i + 1));

            // 🔹 Verify Question Text in UI
            String uiQuestion =
                    questionsPage.getUIQuestions(
                            Questions_Api.QuestionsList.get(i)
                    );

            Assert.assertEquals(
                    uiQuestion,
                    Questions_Api.QuestionsList.get(i),
                    "❌ UI Question mismatch at Question " + (i + 1)
            );

            System.out.println("✅ Question Verified");

            // 🔹 Click Correct Answer
            questionsPage.clickCorrectAnswer(
                    Questions_Api.CorrectOptions.get(i),
                    Questions_Api.CorrectOptionIndexes.get(i)
            );

            Thread.sleep(1000);

            // 🔹 Click Next (Except Last Question)
            if (i < totalQuestions - 1) {
                questionsPage.clickNextQuestion();
                Thread.sleep(1000);
            }
        }

        System.out.println("🎉 All Questions Attempted Successfully");
    }
}
