package Api_Files;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Questions_Api extends Set_up {

    public static List<Integer> QuestionIds = new ArrayList<>();
    public static List<String> QuestionsList = new ArrayList<>();
    public static List<Integer> CorrectOptionIds = new ArrayList<>();
    public static List<String> CorrectOptions = new ArrayList<>();
    public static List<Integer> CorrectOptionIndexes = new ArrayList<>();

    public static String Get_QuestionsforUser() {

        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("sort_with", "display_order_id");
        queryParams.put("sort_by", "1");

        accesstoken = AuthManager_Api.getUserToken();

        Response response = Set_up.sendRequest(
                Method.GET,
                "/questions/" + McqCategory_Api.McqId + "/user",
                null,
                false,
                queryParams
        );
        System.out.println("Mcq ID:"+McqCategory_Api.McqId);

        System.out.println("🔹 Status Code: " + response.getStatusCode());
        Assert.assertEquals(response.getStatusCode(), 200,
                "❌ Questions API failed!");

        JsonPath js = response.jsonPath();

        List<Map<String, Object>> questions =
                js.getList("data.questions");

        System.out.println("✅ Total Questions from API: "
                + questions.size());

        // 🔥 LOOP ALL QUESTIONS
        for (int i = 0; i < questions.size(); i++) {

            int questionId =
                    js.getInt("data.questions[" + i + "].id");

            String questionText =
                    js.getString("data.questions[" + i + "].question_text");

            List<Map<String, Object>> options =
                    js.getList("data.questions[" + i + "].question_options");

            for (int j = 0; j < options.size(); j++) {

                Boolean isCorrect =
                        (Boolean) options.get(j).get("is_correct");

                if (isCorrect != null && isCorrect) {

                    int optionId =
                            js.getInt("data.questions[" + i + "].question_options[" + j + "].id");

                    String optionText =
                            js.getString("data.questions[" + i + "].question_options[" + j + "].option_text");

                    QuestionIds.add(questionId);
                    QuestionsList.add(questionText);
                    CorrectOptionIds.add(optionId);
                    CorrectOptions.add(optionText);
                    CorrectOptionIndexes.add(j);

                    break;
                }
            }
        }

        return response.getBody().asString();
    }
}