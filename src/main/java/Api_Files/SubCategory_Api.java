package Api_Files;

import static io.restassured.RestAssured.given;
import org.testng.Assert;
import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;

public class SubCategory_Api extends Set_up {
	public static int categoryId;

	public static String Get_subcategoryforUser(int categoryId) throws Exception {
		accesstoken = AuthManager_Api.getUserToken();
		if (categoryId <= 0) {
			throw new IllegalArgumentException("A valid category ID is required to retrieve subcategories");
		}

		String timestamp = Signature.getTimestamp();
		String payload = "filter_key=status&filter_value=true";
		String signature = Signature.generateSignature("GET", "/sub-categories/" + categoryId + "/user", payload,
				timestamp);

		System.out.println("JAVA SIGNATURE = " + signature);
		System.out.println("API KEY = " + Signature.getApiKey());

		Response response = given().header("Content-Type", "application/json")
				.header("Authorization", "Bearer " + accesstoken).header("x-api-key", Signature.getApiKey())
				.header("x-timestamp", timestamp).header("x-signature", signature)
				.queryParam("filter_key", "status").queryParam("filter_value", true)
				.header("User-Agent", "PostmanRuntime/7.44.1").when()
				.get("/sub-categories/" + categoryId + "/user");
		System.out.println("API Response:");
		System.out.println(response.asPrettyString());

		int statusCode = response.getStatusCode();

		Assert.assertEquals(statusCode, 200,
				"❌ Subcategory API failed! Response: " + response.asString());

		return response.asString();
	}
}
