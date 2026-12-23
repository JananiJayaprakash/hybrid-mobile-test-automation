package Api_Files;

import static io.restassured.RestAssured.given;
import org.testng.Assert;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;

public class Course_Api extends Set_up {

	public static String Get_CourseforUser(int categoryId) {

		try {
			String timestamp = Signature.getTimestamp();
			String payload = "sort_with=updated_at&sort_by=1";
			String signature = Signature.generateSignature("GET", "/sub-categories/" + categoryId + "/user", payload,
					timestamp);

			System.out.println("JAVA SIGNATURE = " + signature);
			System.out.println("API KEY = " + Signature.getApiKey());

			Response response = given().header("Content-Type", "application/json")
					.header("Authorization", "Bearer " + accesstoken).header("x-api-key", Signature.getApiKey())
					.header("x-timestamp", timestamp).header("x-signature", signature)
					.queryParam("sort_with", "updated_at").queryParam("sort_by", 1)
					.header("User-Agent", "PostmanRuntime/7.44.1").when()
					.get("/sub-categories/" + categoryId + "/user");
			System.out.println("API Response:");
			System.out.println(response.asPrettyString());

			int statusCode = response.getStatusCode();

			Assert.assertEquals(statusCode, 200, "❌ Course API failed!");

			return response.asString();

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}
