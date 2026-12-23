package Api_Files;

import static io.restassured.RestAssured.given;

import BaseApi.AuthManager_Api;
import BaseApi.Login_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;

public class Plans_Api extends Set_up {

	public static String Get_PlansforUser(int categoryId) throws Exception {
		accesstoken = AuthManager_Api.getUserToken();
		int userId = Login_Api.userId;
		if (userId <= 0 || categoryId <= 0) {
			throw new IllegalStateException("Valid user and category IDs are required to retrieve plans");
		}

		String timestamp = Signature.getTimestamp();
		String payload = "filter_key=category_id"
		        + "&filter_value=" + categoryId
		        + "&sort_with=display_order_id"
		        + "&sort_by=1";
		
		String signature = Signature.generateSignature("GET", "/plans/" + userId+ "/user", payload, timestamp);
		
		System.out.println("JAVA SIGNATURE = " + signature);
		System.out.println("API KEY = " + Signature.getApiKey());
		
		Response response = given().header("Content-Type", "application/json")
				.header("Authorization", "Bearer " + accesstoken)
				.header("x-api-key", Signature.getApiKey())
				.header("x-timestamp", timestamp)
				.header("x-signature", signature)
				.header("User-Agent", "PostmanRuntime/7.44.1")
				.queryParams("filter_key", "category_id")
				.queryParams("filter_value", categoryId)
				.queryParams("sort_with", "display_order_id")
				.queryParams("sort_by", "1")
				.when().get("/plans/" + userId + "/user");

		System.out.println("API Response: " + response.getBody().asString());

		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		org.testng.Assert.assertEquals(statusCode, 200, "❌ Plans API failed!");
		return response.getBody().asString();
	}

}

		
