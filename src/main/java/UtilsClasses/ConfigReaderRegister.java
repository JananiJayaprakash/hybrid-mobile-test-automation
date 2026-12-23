package UtilsClasses;

import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

public class ConfigReaderRegister {
	private static JSONArray usersArray;

	static {
		try {
			FileInputStream file = new FileInputStream("C:\\Users\\janan\\git\\appium\\configReaderRegister.properties");
			String jsonText = new String(file.readAllBytes(), StandardCharsets.UTF_8);
			usersArray = new JSONArray(jsonText);
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("❌ Failed to load config.json file", e);
		}
	}

	public static List<Map<String, String>> getAllUsers() {
		List<Map<String, String>> users = new ArrayList<>();

		for (int i = 0; i < usersArray.length(); i++) {
			JSONObject obj = usersArray.getJSONObject(i);

			Map<String, String> user = new HashMap<>();
			
			user.put("phone", obj.getString("phone"));
			user.put("password", obj.getString("password"));
			user.put("email", obj.getString("email"));
			users.add(user);
		}

		return users;
	}
}
