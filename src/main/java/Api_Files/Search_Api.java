package Api_Files;

import static io.restassured.RestAssured.given;

import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;


public class Search_Api extends Set_up {

	public static Map<String, String> GetSearch(int categoryId) throws Exception {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Please enter your search query: ");
		String queryValue = scanner.nextLine();
		scanner.close();
		
		accesstoken = AuthManager_Api.getUserToken();
		String timestamp = Signature.getTimestamp();
		String payload = "query=" + queryValue + "&filter_value=" + categoryId;
		        
		String signature = Signature.generateSignature("GET", "/search", payload, timestamp);
		
		System.out.println("JAVA SIGNATURE = " + signature);
		System.out.println("API KEY = " + Signature.getApiKey());
		
		Response response = given().header("Content-Type", "application/json")
				.header("Authorization", "Bearer " + accesstoken)
				.header("x-api-key", Signature.getApiKey())
				.header("x-timestamp", timestamp)
				.header("x-signature", signature)
				.header("User-Agent", "PostmanRuntime/7.44.1")
				.queryParam("query", queryValue)
				.queryParam("filter_value", categoryId)
				.when().get("/search");

		System.out.println("API Response: " + response.getBody().asString());

		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		org.testng.Assert.assertEquals(statusCode, 200, "❌ Search API failed!");

		Map<String, String> result = new HashMap<>();
		result.put("query", queryValue);
		result.put("response", response.getBody().asString());
		return result;
	}

}

		

		
	
