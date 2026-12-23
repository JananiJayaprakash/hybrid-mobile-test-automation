package Api_Files;

import static io.restassured.RestAssured.given;

import org.testng.Assert;

import BaseApi.AuthManager_Api;
import BaseApi.Login_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;

public class Bookmarks_Api extends Set_up {
	public static String Get_bookmarksforUser() {
		accesstoken = AuthManager_Api.getUserToken();
		int userId = Login_Api.userId;

		try {

			String timestamp = Signature.getTimestamp();

			String signature = Signature.generateSignature("GET", "/bookmarks/" + userId + "/user", null, timestamp);

			System.out.println("JAVA SIGNATURE = " + signature);
			System.out.println("API KEY = " + Signature.getApiKey());

			Response response = given().header("Content-Type", "application/json")
					.header("Authorization", "Bearer " + accesstoken).header("x-api-key", Signature.getApiKey())
					.header("x-timestamp", timestamp).header("x-signature", signature)
					.header("User-Agent", "PostmanRuntime/7.44.1").when().get("/bookmarks/" + userId + "/user");
			System.out.println("API Response:");
			System.out.println(response.asPrettyString());

			int statusCode = response.getStatusCode();

			Assert.assertEquals(statusCode, 200, "❌ Bookmark API failed!");

			return response.asString();

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}