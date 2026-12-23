package BaseApi;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;

import UtilsClasses.ConfigManager;
import UtilsClasses.ConfigReader;

public class AuthManager_Api {
	private static String userToken;
	private static String adminToken;

	public static synchronized String getUserToken() {
		List<Map<String, String>> users = ConfigReader.getAllUsers();
		String storedUsername = ConfigManager.loadUsername();
		Map<String, String> storedUser = users.stream()
				.filter(user -> storedUsername != null
						&& storedUsername.equalsIgnoreCase(user.get("username")))
				.findFirst()
				.orElse(users.isEmpty() ? null : users.get(0));
		String currentUsername = storedUser == null ? null : storedUser.get("username");
		String currentPassword = storedUser == null ? null : storedUser.get("password");

		if (userToken == null) {
			userToken = ConfigManager.loadAccessToken();
			if (userToken != null) {
				String cachedFingerprint = ConfigManager.loadCredentialFingerprint();
				String currentFingerprint = (currentUsername == null || currentPassword == null)
						? null
						: ConfigManager.createFingerprint(currentUsername, currentPassword);

				if (currentFingerprint == null || !currentFingerprint.equals(cachedFingerprint)) {
					invalidateUserToken();
				} else {
					Login_Api.userId = ConfigManager.loadUserId();
					Login_Api.categoryId = ConfigManager.loadCategoryId();
				}
			}
		}

		if (userToken == null || isTokenExpired(userToken)) {
			List<Map<String, String>> prioritizedUsers = new java.util.ArrayList<>();
			if (storedUser != null) {
				prioritizedUsers.add(storedUser);
			}
			for (Map<String, String> user : users) {
				if (user != storedUser) {
					prioritizedUsers.add(user);
				}
			}
			for (Map<String, String> user : prioritizedUsers) {

				String username = user.get("username");
				String password = user.get("password");

				String token = Login_Api.loginUser(username, password);
				if (token != null) {
					userToken = token;
					ConfigManager.saveAccessToken(token);
					break;
				}
			}
		}

		if (userToken == null) {
			throw new RuntimeException("API login failed for all configured users");
		}
		return userToken;
	}

	public static synchronized void updateCachedUserToken(String token) {
		userToken = token;
	}

	public static synchronized void invalidateUserToken() {
		userToken = null;
		ConfigManager.clearAccessToken();
	}

	public static String getAdminToken() {
		if (adminToken == null || isTokenExpired(adminToken)) {
			Admin_login login = new Admin_login();
			login.Post_AdminLogin();
			adminToken = Admin_login.Admin_accessToken;
		}
		return adminToken;
	}

	private static boolean isTokenExpired(String token) {
		try {
			String[] parts = token.split("\\.");
			if (parts.length != 3) {
				return false;
			}

			String payload = new String(Base64.getUrlDecoder().decode(parts[1]), StandardCharsets.UTF_8);
			JSONObject claims = new JSONObject(payload);
			if (!claims.has("exp")) {
				return false;
			}

			long expirySeconds = claims.getLong("exp");
			long nowSeconds = System.currentTimeMillis() / 1000;
			return expirySeconds <= nowSeconds + 60;
		} catch (Exception e) {
			return false;
		}
	}

}