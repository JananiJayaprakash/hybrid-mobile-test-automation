package Api_Files;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;

public class MyCourse_Api extends Set_up {
	public static String Get_MycourseforUser() throws Exception {
		
		String timestamp = Signature.getTimestamp();
		accesstoken = AuthManager_Api.getUserToken();

		String signature = Signature.generateSignature("GET", "/courses/user/my-courses", null, timestamp);
		
		System.out.println("JAVA SIGNATURE = " + signature);
		System.out.println("API KEY = " + Signature.getApiKey());

		Response response = given().header("Content-Type", "application/json")
				.header("Authorization", "Bearer " + accesstoken)
				.header("x-api-key", Signature.getApiKey())
				.header("x-timestamp", timestamp)
				.header("x-signature", signature)
				.header("User-Agent", "PostmanRuntime/7.44.1")
				.when().get("/courses/user/my-courses");
		accesstoken = AuthManager_Api.getUserToken();

		System.out.println("🔹 Response Body:");
		System.out.println(response.asPrettyString());

		int statusCode = response.getStatusCode();
		System.out.println("🔹 Status Code: " + statusCode);
		org.testng.Assert.assertEquals(statusCode, 200, "❌ Mycourse API failed!");
		return response.getBody().asString();
	}

	public static List<Integer> getPurchasedMcqIds() throws Exception {

	    String apiResponse = Get_MycourseforUser();
	    JSONObject responseJson = new JSONObject(apiResponse);
	    JSONObject data = responseJson.getJSONObject("data");

	    List<Integer> purchasedMcqIds = new ArrayList<>();

	    if (!data.has("mcq_categories")) {
	        System.out.println("❌ No mcq_categories found!");
	        return purchasedMcqIds;
	    }

	    JSONArray mcqCategories = data.getJSONArray("mcq_categories");

	    System.out.println("MCQ Categories Count: " + mcqCategories.length());

	    for (int i = 0; i < mcqCategories.length(); i++) {

	        JSONObject category = mcqCategories.getJSONObject(i);

	        if (!category.has("mcq_category_infos")) continue;

	        JSONArray mcqInfos = category.getJSONArray("mcq_category_infos");

	        for (int j = 0; j < mcqInfos.length(); j++) {

	            JSONObject mcqInfo = mcqInfos.getJSONObject(j);

	            if (mcqInfo.has("mcq_id") && !mcqInfo.isNull("mcq_id")) {

	                int mcqId = mcqInfo.getInt("mcq_id");
	                purchasedMcqIds.add(mcqId);

	                System.out.println("✅ Found Purchased MCQ ID: " + mcqId);
	            }
	        }
	    }

	    System.out.println("Final Purchased MCQ List: " + purchasedMcqIds);

	    return purchasedMcqIds;
	}
}