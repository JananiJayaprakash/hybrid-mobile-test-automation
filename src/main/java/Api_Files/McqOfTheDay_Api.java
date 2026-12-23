package Api_Files;

import static io.restassured.RestAssured.given;

import org.testng.Assert;

import BaseApi.AuthManager_Api;
import BaseApi.Login_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;

public class McqOfTheDay_Api extends Set_up {
	public static String Get_McqOfTheDayforUser(int categoryId) throws Exception {
		accesstoken = AuthManager_Api.getUserToken();
		int userId = Login_Api.userId;

		if (userId <= 0 || categoryId <= 0) {
			throw new IllegalStateException("Valid user and category IDs are required to retrieve MCQ of the Day");
		}

		String timestamp = Signature.getTimestamp();
		String payload = "category_id=" + categoryId;
		String endpoint = "/mcq-of-the-day/user/" + userId;
		String signature = Signature.generateSignature("GET", endpoint, payload, timestamp);

		Response response = given().header("Content-Type", "application/json")
				.header("Authorization", "Bearer " + accesstoken)
				.header("x-api-key", Signature.getApiKey())
				.header("x-timestamp", timestamp)
				.header("x-signature", signature)
				.header("User-Agent", "PostmanRuntime/7.44.1")
				.queryParam("category_id", categoryId)
				.when().get(endpoint);

		System.out.println("MCQ of the Day API status: " + response.getStatusCode());
		System.out.println(response.asPrettyString());

		Assert.assertEquals(response.getStatusCode(), 200,
				"MCQ of the Day API failed: " + response.asString());
		Assert.assertNotNull(response.jsonPath().get("data.question.question_text"),
				"Question is missing in the API response");
		Assert.assertNotNull(response.jsonPath().get("data.question.question_options"),
				"Options are missing in the API response");

		return response.asString();
	}
}
