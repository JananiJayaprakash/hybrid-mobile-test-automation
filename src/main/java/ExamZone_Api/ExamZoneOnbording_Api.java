
package ExamZone_Api;

import static io.restassured.RestAssured.given;

import BaseApi.AuthManager_Api;
import BaseApi.Set_up;
import UtilsClasses.Signature;
import io.restassured.response.Response;

public class ExamZoneOnbording_Api extends Set_up {

    public static Response getExamZoneOnboarding(int categoryId)
            throws Exception {

        String timestamp = Signature.getTimestamp();

        String payload = "filter_key=category_id"
                + "&filter_value=" + categoryId;

        accesstoken = AuthManager_Api.getUserToken();

        String signature = Signature.generateSignature(
                "GET",
                "/study-plan/user/onboard",
                payload,
                timestamp
        );

        Response response = given()
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + accesstoken)
                .header("x-api-key", Signature.getApiKey())
                .header("x-timestamp", timestamp)
                .header("x-signature", signature)
                .header("User-Agent", "PostmanRuntime/7.44.1")
                .queryParam("filter_key", "category_id")
                .queryParam("filter_value", categoryId)
                .when()
                .get("/study-plan/user/onboard");

        System.out.println("Exam Zone API Response:");
        System.out.println(response.asPrettyString());

        System.out.println("Status Code: " + response.getStatusCode());

        org.testng.Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Exam Zone onboarding API failed"
        );

        org.testng.Assert.assertEquals(
                response.jsonPath().getString("status"),
                "success"
        );

        return response;
    }
}
