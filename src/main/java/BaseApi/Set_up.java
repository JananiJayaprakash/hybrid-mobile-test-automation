package BaseApi;

import java.util.Map;

import org.testng.annotations.BeforeClass;

import UtilsClasses.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class Set_up {
	public static String accesstoken;

	@BeforeClass
	public void setup() {

		RestAssured.baseURI = "https://prodapi.raaonline.in/api/v1";
		accesstoken = AuthManager_Api.getUserToken();
		System.out.println("🔹 New token generated for test: " + accesstoken);

		Login_Api.categoryId = ConfigManager.loadCategoryId();
		System.out.println("🔄 Loaded Category ID: " + Login_Api.categoryId);
	}

	public static Response sendRequest(Method method, String endpoint, Object bodyOrFormData, boolean isMultipart,
			Map<String, String> queryParams) {
		Response response = makeRequest(method, endpoint, bodyOrFormData, isMultipart, queryParams);
		if (response.getStatusCode() == 401 || response.asString().contains("Token expired")
				|| response.asString().contains("invalid")) {

			System.out.println("⚠️ Token expired → fetching a new token...");
			AuthManager_Api.invalidateUserToken();
			accesstoken = AuthManager_Api.getUserToken();

			response = makeRequest(method, endpoint, bodyOrFormData, isMultipart, queryParams);
		}
		return response;
	}

	private static Response makeRequest(Method method, String endpoint, Object bodyOrFormData, boolean isMultipart,
			Map<String, String> queryParams) {
		io.restassured.specification.RequestSpecification request = given()
				.header("Authorization", "Bearer " + accesstoken).log().all();

		if (queryParams != null && !queryParams.isEmpty()) {
			request.queryParams(queryParams);
		}

		if (isMultipart && bodyOrFormData instanceof Map) {
			request.contentType("multipart/form-data");
			@SuppressWarnings("unchecked")
			Map<String, String> formData = (Map<String, String>) bodyOrFormData;
			for (Map.Entry<String, String> entry : formData.entrySet()) {
				request.multiPart(entry.getKey(), entry.getValue());
			}
		} else if (bodyOrFormData != null) {
			request.contentType("application/json");
			request.body(bodyOrFormData);
		}

		return request.when().request(method, endpoint).then().log().all().extract().response();

	}

}