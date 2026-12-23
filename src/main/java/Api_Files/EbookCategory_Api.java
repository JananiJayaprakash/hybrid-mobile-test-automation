package Api_Files;

import static io.restassured.RestAssured.given;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;

public class EbookCategory_Api extends Set_up {
	public static int categoryId;

	public static String Get_EbookcategoryforUser(int categoryId) throws Exception {
		
		String timestamp = Signature.getTimestamp();
		String payload = "filter_key=status"
		        + "&filter_value=true"
		        + "&sort_with=updated_at"
		        + "&sort_by=1";
		
		accesstoken = AuthManager_Api.getUserToken();

		String signature = Signature.generateSignature("GET", "/ebook-categories/" + categoryId + "/user", payload, timestamp);
		
		System.out.println("JAVA SIGNATURE = " + signature);
		System.out.println("API KEY = " + Signature.getApiKey());

		Response response = given().header("Content-Type", "application/json")
				.header("Authorization", "Bearer " + accesstoken)
				.header("x-api-key", Signature.getApiKey())
				.header("x-timestamp", timestamp)
				.header("x-signature", signature)
				.header("User-Agent", "PostmanRuntime/7.44.1")
				.queryParams("filter_key", "status")
				.queryParams("filter_value", "true")
				.queryParams("sort_with", "updated_at")
				.queryParams("sort_by", "1")
				.when().get("/ebook-categories/" + categoryId + "/user");

		System.out.println("API Response: " + response.getBody().asString());

		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		org.testng.Assert.assertEquals(statusCode, 200, "❌ ebook-categories API failed!");
		return response.getBody().asString();
	}

}
