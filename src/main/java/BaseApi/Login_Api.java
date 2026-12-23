package BaseApi;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import UtilsClasses.ConfigManager;
import UtilsClasses.Signature;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Login_Api {

    public static String accessToken;
    public static int categoryId;
    public static int userId;
    public static String apiErrorMessage;
    public static int apiStatusCode;
    public static final List<String> apiErrorMessages = new ArrayList<>();

    static {
        RestAssured.baseURI = "https://prodapi.raaonline.in/api/v1";
    }

    public static String loginUser(String username, String password) {

        apiErrorMessages.clear();
        apiErrorMessage = null;

        String payload =
                "{\"user_name\":\"" + username + "\"," +
                "\"password\":\"" + password + "\"," +
                "\"request_from\":\"mobile\"," +
                "\"device_id\":\"UE1A.230829.A000.A\"," +
                "\"app_version\":\"8.2.7\"," +
                "\"device_token\":\"frOEELrQQf21o6mWhDpDLO:APA91bEZ5HaW17up5MAQPJlzSePzI_k8F1ClwgXTYGTrRCTNGEC_R4wn8QMVjrUykOzeCWX55dfzwcx1UrfkGyffVAjcJPEGlUKK6X1MMZGrJKe8sAw3abc\"," +
                "\"device_name\":\"motorola motorola edge 50 fusion\"," +
                "\"device_os\":\"android\"}";

        try {

            String timestamp = Signature.getTimestamp();

            String signature = Signature.generateSignature(
                    "POST",
                    "auth/login",
                    payload,
                    timestamp);

            Response loginResponse =
                    given()
                            .header("Content-Type", "application/json")
                            .header("x-api-key", Signature.getApiKey())
                            .header("x-timestamp", timestamp)
                            .header("x-signature", signature)
                            .header("User-Agent", "PostmanRuntime/7.44.1")
                            .body(payload)
                    .when()
                            .post("/auth/login");

            apiStatusCode = loginResponse.getStatusCode();

            System.out.println("Status Code : " + apiStatusCode);

            if (apiStatusCode != 200) {

                String responseBody = loginResponse.asString();
                apiErrorMessages.addAll(extractErrorMessages(responseBody));
                apiErrorMessage = apiErrorMessages.isEmpty()
                        ? responseBody
                        : String.join(" | ", apiErrorMessages);

                System.out.println("❌ Login Failed");
                System.out.println(apiErrorMessage);

                return null;
            }

            JsonPath js = loginResponse.jsonPath();

            accessToken = js.getString("data.access_token");
            categoryId = js.getInt("data.category_id");
            userId = js.getInt("data.id");

            ConfigManager.saveCategoryId(categoryId);
            ConfigManager.saveUserId(userId);
            ConfigManager.saveUsername(username);
            ConfigManager.saveCredentialFingerprint(username, password);
            ConfigManager.saveAccessToken(accessToken);
            AuthManager_Api.updateCachedUserToken(accessToken);

            return accessToken;

        } catch (Exception e) {
            apiErrorMessage = e.getMessage();
            e.printStackTrace();
            return null;
        }
    }

    private static List<String> extractErrorMessages(String responseBody) {
        List<String> errorMessages = new ArrayList<>();

        try {
            if (responseBody.trim().startsWith("{")) {
                collectErrorMessages(new JSONObject(responseBody), errorMessages);
            } else if (responseBody.trim().startsWith("[")) {
                collectErrorMessages(new JSONArray(responseBody), errorMessages);
            }
        } catch (Exception ignored) {
        }

        if (errorMessages.isEmpty()) {
            errorMessages.add(responseBody);
        }
        return errorMessages;
    }

    private static void collectErrorMessages(JSONObject object, List<String> messages) {
        for (String key : object.keySet()) {
            Object value = object.get(key);
            String normalizedKey = key.toLowerCase();

            if (value instanceof String) {
                String text = ((String) value).trim();
                if (!text.isEmpty() && (normalizedKey.contains("message")
                        || normalizedKey.contains("error")
                        || normalizedKey.contains("detail")
                        || normalizedKey.contains("description"))) {
                    addUnique(messages, text);
                }
            } else if (value instanceof JSONObject) {
                collectErrorMessages((JSONObject) value, messages);
            } else if (value instanceof JSONArray) {
                collectErrorMessages((JSONArray) value, messages);
            }
        }
    }

    private static void collectErrorMessages(JSONArray array, List<String> messages) {
        for (int i = 0; i < array.length(); i++) {
            Object value = array.opt(i);
            if (value instanceof String) {
                addUnique(messages, ((String) value).trim());
            } else if (value instanceof JSONObject) {
                collectErrorMessages((JSONObject) value, messages);
            } else if (value instanceof JSONArray) {
                collectErrorMessages((JSONArray) value, messages);
            }
        }
    }

    private static void addUnique(List<String> messages, String value) {
        if (value != null && !value.isEmpty() && !messages.contains(value)) {
            messages.add(value);
        }
    }
}