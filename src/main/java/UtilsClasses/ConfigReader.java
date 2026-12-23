package UtilsClasses;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class ConfigReader {

	private static JSONArray usersArray;

	static {
		try {
			String configPath = System.getProperty("user.dir") + "\\config.properties";
			FileInputStream file = new FileInputStream(configPath);
			String jsonText = new String(file.readAllBytes(), StandardCharsets.UTF_8);
			usersArray = new JSONArray(jsonText);
			file.close();
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("❌ Failed to load config.properties", e);
		}
	}

	public static List<Map<String, String>> getAllUsers() {
		List<Map<String, String>> users = new ArrayList<>();

		for (int i = 0; i < usersArray.length(); i++) {
			JSONObject obj = usersArray.getJSONObject(i);

			Map<String, String> user = new HashMap<>();
			user.put("username", obj.getString("username"));
			user.put("password", obj.getString("password"));

			users.add(user);
		}

		return users;
	}
}