package BaseApi;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class Admin_login {
	public static String Admin_accessToken;
	@Test
	public void Post_AdminLogin() {
		RestAssured.baseURI = "https://prodapi.raaonline.in/api/v1";
		String AdminLogin_response = given().header("Content-Type", "application/json").body("{\r\n"
				+ "    \"user_name\": \"admin@raaonline.in\",\r\n"
				+ "    \"password\": \"RaaAdmin*#2030\"}")
				.when().log().all().post("/auth/login").then().log().all().assertThat().statusCode(200).extract().response()
				.asString();
		System.out.println(AdminLogin_response);
		JsonPath js = new JsonPath(AdminLogin_response);
		Admin_accessToken = js.getString("data.access_token");
		System.out.println("Access Token saved: " + Admin_accessToken);
	}

}
