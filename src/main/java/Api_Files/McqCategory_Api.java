package Api_Files;

import static io.restassured.RestAssured.given;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class McqCategory_Api extends Set_up {
	public static int categoryId;
	public static int McqId;

	public static String Get_McqcategoryforUser(int categoryId) throws Exception {
		String timestamp = Signature.getTimestamp();

		String payload = "filter_key=category_id%2Cstatus"
		        + "&filter_value=" + categoryId + "%2Ctrue"
		        + "&sort_with=display_order_id"
		        + "&sort_by=1";

		accesstoken = AuthManager_Api.getUserToken();

		String signature = Signature.generateSignature(
				"GET",
				"/mcq-categories/" + categoryId + "/user",
				payload,
				timestamp);

		Response response = given()
				.log().uri()
				.header("Authorization", "Bearer " + accesstoken)
				.header("x-api-key", Signature.getApiKey())
				.header("x-timestamp", timestamp)
				.header("x-signature", signature)
				.header("User-Agent", "PostmanRuntime/7.44.1")
				.queryParam("filter_key", "category_id,status")
				.queryParam("filter_value", categoryId + ",true")
				.queryParam("sort_with", "display_order_id")
				.queryParam("sort_by", "1")
				.when()
				.get("/mcq-categories/" + categoryId + "/user");

		int statusCode = response.getStatusCode();

		System.out.println("Payload used for signature: " + payload);
		System.out.println("Timestamp: " + timestamp);
		System.out.println("🔹 Status Code: " + statusCode);
		System.out.println("🔹 Response Body:\n" + response.asPrettyString());

		org.testng.Assert.assertEquals(statusCode, 200, "❌ MCQ categories API failed!");

		JsonPath js = response.jsonPath();
		if (js.getList("data") != null && !js.getList("data").isEmpty()) {
			McqId = js.getInt("data[0].mcqs[0].id");
			System.out.println("Mcq Id:" + McqId);
		} else {
			McqId = 0;
			System.out.println("⚠ No MCQ data found for category ID: " + categoryId);
		}

		return response.getBody().asString();
	}
}