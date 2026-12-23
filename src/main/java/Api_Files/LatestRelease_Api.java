package Api_Files;

import static io.restassured.RestAssured.given;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;

public class LatestRelease_Api extends Set_up {

    public static String Get_LatestReleasesforUser(int categoryId) throws Exception {
    	String timestamp = Signature.getTimestamp();
		String payload = "filter_key=category_id&filter_value=" + categoryId;
		
		accesstoken = AuthManager_Api.getUserToken();

		String signature = Signature.generateSignature("GET", "/latest-releases/user", payload, timestamp);
		
		System.out.println("JAVA SIGNATURE = " + signature);
		System.out.println("API KEY = " + Signature.getApiKey());
		System.out.println("API KEY =====> " + Signature.getApiKey());

		Response response = given().header("Content-Type", "application/json")
				.header("Authorization", "Bearer " + accesstoken)
				.header("x-api-key", Signature.getApiKey())
				.header("x-timestamp", timestamp)
				.header("x-signature", signature)
				.header("User-Agent", "PostmanRuntime/7.44.1")
				.queryParam("filter_key", "category_id")
				.queryParam("filter_value", categoryId)
				.when().get("/latest-releases/user");
		
        System.out.println("🔹 Response Body:");
        System.out.println(response.asPrettyString());

        int statusCode = response.getStatusCode();
        System.out.println("🔹 Status Code: " + statusCode);
        org.testng.Assert.assertEquals(statusCode, 200, "❌ LatestReleases API failed!");

        return response.getBody().asString();
    }
}