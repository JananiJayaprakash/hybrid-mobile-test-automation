package Api_Files;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class RegisterApi {

	public static String apiErrorMessage;
	public static int apiStatusCode;

	static {
		RestAssured.baseURI = "https://devapi.raaonline.in/api/v1";
	}

	// Register user
	public static Response registerUser(String email, String phone, String password) {

		String requestBody = ("{\n" 
		        + "  \"email\": \"" + email + "\",\n" 
				+ "  \"phone_number\": " + phone + ",\n"
				+ "  \"first_name\": \"Janani\",\n" 
				+ "  \"last_name\": \"Jayaprakash\",\n" 
				+ "  \"password\": \""+ password + "\",\n" 
				+ "  \"role\": \"user\",\n" 
				+ "  \"country_code\": \"+91\",\n"
				+ "  \"device_limit\": 2,\n" 
				+ "  \"is_whatsapp\":false,\n"
				+ "  \"status\": true\n" 
				+ "}");
		Response response = given().header("Content-Type", "application/json").body(requestBody).post("/auth/register");

		System.out.println("Status Code: " + response.getStatusCode());
		System.out.println("Response Body:\n" + response.asPrettyString());
		
		apiStatusCode = response.getStatusCode(); // ⚠️ ADD THIS LINE
	    System.out.println("Status Code: " + apiStatusCode);
	    System.out.println("Response Body:\n" + response.asPrettyString());
	    
	    if (apiStatusCode != 200) {
	        apiErrorMessage = response.jsonPath().getString("message");
	        System.out.println("❌ Registration Failed: " + apiErrorMessage);
	        return null;
	    }
		return response;
	}

	public static String getUserStatus(String email) {
		Response response = given().queryParam("email", email).get("/auth/status");

		response.then().statusCode(200);
		return response.jsonPath().getString("status");
	}
	
	
}
