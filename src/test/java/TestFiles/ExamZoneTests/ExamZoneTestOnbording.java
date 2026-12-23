package TestFiles.ExamZoneTests;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;
import Api_Files.ExamZoneOnbording_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.ExamZonePageOnbording;
import UtilsClasses.ConfigManager;
import io.restassured.response.Response;

public class ExamZoneTestOnbording extends baseclassnew {

    @Test
    public void verifyRandomStudyPlanCreation() throws Exception {

        ExamZonePageOnbording examZone = new ExamZonePageOnbording(driver);
        examZone.openExamZoneFromHome();

        int categoryId = ConfigManager.loadCategoryId();
        Response response =
                ExamZoneOnbording_Api.getExamZoneOnboarding(categoryId);

        List<List<String>> allOptions = extractOptions(response);

        if (allOptions.isEmpty()) {
            System.out.println("Exam Zone API returned no data");
            Assert.assertTrue(examZone.isNoSchedulesYetVisible(),
                    "No Exam Zone data returned, but UI did not display 'No Schedules Yet'");
            System.out.println("Verified UI: No Schedules Yet");
            return;
        }

        List<String> selectedAnswers =
                examZone.selectRandomAnswers(allOptions);

        Assert.assertEquals(selectedAnswers.size(), allOptions.size(),
                "One answer should be selected for each exam-zone question");
        Assert.assertTrue(examZone.isCreateMyPlanVisible(),
                "Create My Plan button did not appear after answering all questions");

        examZone.clickCreateMyPlan();
    }

    private List<List<String>> extractOptions(Response response) {
        List<Map<String, Object>> rows = response.jsonPath().getList("data.rows");

        if (rows == null || rows.isEmpty()) {
            return new ArrayList<>();
        }

        List<List<String>> allOptions = new ArrayList<>();

        for (Map<String, Object> row : rows) {
            Object questionValue = row == null ? null : row.get("question");
            if (!(questionValue instanceof List<?>)) {
                continue;
            }

            for (Object questionItem : (List<?>) questionValue) {
                if (!(questionItem instanceof Map<?, ?>)) {
                    continue;
                }

                Object optionsValue = ((Map<?, ?>) questionItem).get("options");
                if (!(optionsValue instanceof List<?>)) {
                    continue;
                }

                List<String> options = new ArrayList<>();
                for (Object optionValue : (List<?>) optionsValue) {
                    String optionText;

                    if (optionValue instanceof String) {
                        optionText = (String) optionValue;
                    } else if (optionValue instanceof Map<?, ?>) {
                        Map<?, ?> option = (Map<?, ?>) optionValue;
                        Object textValue = option.containsKey("option_text")
                                ? option.get("option_text") : option.get("text");
                        optionText = textValue instanceof String ? (String) textValue : null;
                    } else {
                        optionText = null;
                    }

                    if (optionText == null || optionText.trim().isEmpty()) {
                        continue;
                    }
                    options.add(optionText);
                }

                if (!options.isEmpty()) {
                    allOptions.add(options);
                }
            }
        }

        return allOptions;
    }
}