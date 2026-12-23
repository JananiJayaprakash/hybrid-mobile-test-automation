package Api_Files;

import static io.restassured.RestAssured.given;
import org.testng.Assert;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;

public class Instructors_Api extends Set_up {

	public static String Get_InstructorsforUser(int categoryId) {
		accesstoken = AuthManager_Api.getUserToken();

		try {

			String timestamp = Signature.getTimestamp();
			String payload = "filter_key=category_id&filter_value=" + categoryId;

			String signature = Signature.generateSignature("GET", "instructors/user", payload, timestamp);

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
					.when().get("/instructors/user");
			System.out.println("API Response:");
			System.out.println(response.asPrettyString());

			int statusCode = response.getStatusCode();

			Assert.assertEquals(statusCode, 200, "❌ Instructor API failed!");

			return response.asString();

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}