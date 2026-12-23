package Api_Files;

import static io.restassured.RestAssured.given;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;

public class Category_Api extends Set_up {

	public static String getCategoryForUser(int categoryId) throws Exception {
//	public static Object getCategoryForUser(String categoryname, int categoryId) {

		accesstoken = AuthManager_Api.getUserToken();
		String timestamp = Signature.getTimestamp();
		String payload = "sort_by=1&sort_with=display_order_id&filter_key=status"
				+ "&filter_value=true&category_id=" + categoryId;
		String signature = Signature.generateSignature("GET", "/categories/user", payload, timestamp);

		Response response = given()
				.header("Authorization", "Bearer " + accesstoken)
				.header("x-api-key", Signature.getApiKey())
				.header("x-timestamp", timestamp)
				.header("x-signature", signature)
				.header("User-Agent", "PostmanRuntime/7.44.1")
				.queryParam("sort_by", "1")
				.queryParam("sort_with", "display_order_id")
				.queryParam("filter_key", "status")
				.queryParam("filter_value", "true")
				.queryParam("category_id", categoryId)
				.when().get("/categories/user");

		System.out.println("API Response: " + response.getBody().asString());

		System.out.println("🔹 Category API Response:");
		System.out.println(response.asPrettyString());

		Assert.assertEquals(response.getStatusCode(), 200, "❌ Category API failed");

		List<Map<String, Object>> categories = response.jsonPath().getList("data");

		for (Map<String, Object> category : categories) {
			int id = (int) category.get("id");
			if (id == categoryId) {
				String name = category.get("name").toString();
				System.out.println("✅ Matched Category: " + name);
				return name;
			}
		}

		throw new RuntimeException("❌ Category ID not found in API: " + categoryId);
	}

	public static int getCategoryIdByName(String categoryName) throws Exception {
		accesstoken = AuthManager_Api.getUserToken();
		String timestamp = Signature.getTimestamp();
		String payload = "sort_by=1&sort_with=display_order_id&filter_key=status&filter_value=true";
		String signature = Signature.generateSignature("GET", "/categories/user", payload, timestamp);

		Response response = given()
				.header("Authorization", "Bearer " + accesstoken)
				.header("x-api-key", Signature.getApiKey())
				.header("x-timestamp", timestamp)
				.header("x-signature", signature)
				.header("User-Agent", "PostmanRuntime/7.44.1")
				.queryParam("sort_by", "1")
				.queryParam("sort_with", "display_order_id")
				.queryParam("filter_key", "status")
				.queryParam("filter_value", "true")
				.when().get("/categories/user");
		Assert.assertEquals(response.getStatusCode(), 200, "❌ Category API failed");

		List<Map<String, Object>> categories = response.jsonPath().getList("data");

		for (Map<String, Object> category : categories) {
			String name = category.get("name").toString();
			if (name.equalsIgnoreCase(categoryName)) {
				return (int) category.get("id");
			}
		}

		throw new RuntimeException("❌ Category name not found: " + categoryName);
	}

}
