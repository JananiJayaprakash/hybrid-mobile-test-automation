package Api_Files;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

import java.util.*;
import org.testng.Assert;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;

public class FreeVideos_Api extends Set_up {

	public String GetFreeVideosForUser(int categoryId) throws Exception {
		String timestamp = Signature.getTimestamp();
		String payload = "filter_key=category_id&filter_value=" + categoryId;
		
		accesstoken = AuthManager_Api.getUserToken();

		String signature = Signature.generateSignature("GET", "/free-videos/user", payload, timestamp);
		
		System.out.println("JAVA SIGNATURE = " + signature);
		System.out.println("API KEY = " + Signature.getApiKey());

		Response response = given().header("Content-Type", "application/json")
				.header("Authorization", "Bearer " + accesstoken)
				.header("x-api-key", Signature.getApiKey())
				.header("x-timestamp", timestamp)
				.header("x-signature", signature)
				.header("User-Agent", "PostmanRuntime/7.44.1")
				.queryParam("filter_key", "category_id")
				.queryParam("filter_value", categoryId)
				.when().get("/free-videos/user");
		
		System.out.println("API Response:");
		System.out.println(response.asPrettyString());

		System.out.println("🔹 API Response:\n" + response.asPrettyString());
		
		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		Assert.assertEquals(statusCode, 200, "❌ Free Videos API failed!");

		JsonPath jsonPath = response.jsonPath();

		Map<String, Object> subCategory = jsonPath.getMap("data[0].sub_category");
		System.out.println("\n🔹 Extracted SubCategory:");
		if (subCategory != null) {
			System.out.println("Name: " + subCategory.get("name"));
		} else {
			System.out.println("⚠️ No subcategory found in response");
		}

		List<Map<String, Object>> videos = jsonPath.getList("data[0].videos");
		System.out.println("\n🔹 Extracted Videos:");
		if (videos != null) {
			for (Map<String, Object> video : videos) {
				System.out.println("Name: " + video.get("name"));
				System.out.println("Duration: " + video.get("duration"));
			}
		} else {
			System.out.println("⚠️ No videos found in response");
		}
		return response.getBody().asString();
	}
}
