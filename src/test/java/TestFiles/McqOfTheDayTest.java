package TestFiles;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

import Api_Files.McqOfTheDay_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.McqOfTheDayPage;
import UtilsClasses.ConfigManager;

public class McqOfTheDayTest extends baseclassnew {

    @Test
    public void verifyMcqOfTheDay() throws Exception {
		McqOfTheDayPage mcqPage = new McqOfTheDayPage(driver);
		mcqPage.openMcqOfTheDayFromHome();

		int categoryId = ConfigManager.loadCategoryId();
        String response =
                McqOfTheDay_Api.Get_McqOfTheDayforUser(categoryId);

        Assert.assertNotNull(
                response,
                "API response is null");

        JsonPath json = new JsonPath(response);

        int questionId =
                json.getInt("data.question.id");

        String apiQuestion =
                json.getString("data.question.question_text");

        String imageUrl =
                json.getString(
                        "data.question.question_assets[0].image_url");

        List<Map<String, Object>> apiOptions =
                json.getList(
                        "data.question.question_options");

        String correctAnswer = null;

        List<String> optionTexts = new ArrayList<>();

        for (Map<String, Object> option : apiOptions) {

            String optionText =
                    (String) option.get("option_text");

            Boolean isCorrect =
                    (Boolean) option.get("is_correct");

            optionTexts.add(optionText);

            if (Boolean.TRUE.equals(isCorrect)) {

                correctAnswer = optionText;
            }
        }

        Assert.assertNotNull(
                correctAnswer,
                "Correct answer not found in API");

        Assert.assertEquals(
                apiOptions.size(),
                4,
                "Unexpected number of MCQ options");

        System.out.println("Question ID: " + questionId);
        System.out.println("Question: " + apiQuestion);
        System.out.println("Image: " + imageUrl);
        System.out.println("Correct Answer: " + correctAnswer);

        Assert.assertTrue(
                mcqPage.verifyQuestion(apiQuestion),
                "Question does not match API");

        System.out.println(
                "PASS: Question verified");

        mcqPage.verifyOptions(optionTexts);

        System.out.println(
                "PASS: All options verified");


        mcqPage.clickCorrectAnswer(correctAnswer);
		mcqPage.clickCheckAnswer();
		mcqPage.clickViewExplanation();

        Assert.assertTrue(
                mcqPage.verifyAnswerPage(correctAnswer),
                "Correct answer not displayed on answer page");

        System.out.println(
                "PASS: Answer page verified");

        System.out.println(
                "MCQ OF THE DAY TEST COMPLETED SUCCESSFULLY");
    }
}

