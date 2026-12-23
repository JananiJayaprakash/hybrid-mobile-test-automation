package Api_Files;
import static io.restassured.RestAssured.given;
import org.testng.Assert;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;

public class History_Api extends Set_up {
	public static String Get_HistoryforUser() {

		accesstoken = AuthManager_Api.getUserToken();
			try {	
		
				String timestamp = Signature.getTimestamp();
				String payload = "sort_with=updated_at&sort_by=1";

				String signature = Signature.generateSignature("GET", "/videos/history", payload, timestamp);

				System.out.println("JAVA SIGNATURE = " + signature);
				System.out.println("API KEY = " + Signature.getApiKey());

				Response response = given().header("Content-Type", "application/json")
						.header("Authorization", "Bearer " + accesstoken)
						.header("x-api-key", Signature.getApiKey())
						.header("x-timestamp", timestamp)
						.header("x-signature", signature)
						.header("User-Agent", "PostmanRuntime/7.44.1")
						.queryParam("sort_with", "updated_at")
				        .queryParam("sort_by", 1)
						.when().get("/videos/history");

				System.out.println("API Response:");
				System.out.println(response.asPrettyString());

				int statusCode = response.getStatusCode();

				Assert.assertEquals(statusCode, 200, "❌ History API failed!");

				return response.asString();

			} catch (Exception e) {
				e.printStackTrace();
				return null;
			}

	}

}
