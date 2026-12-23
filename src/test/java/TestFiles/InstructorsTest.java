package TestFiles;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.Instructors_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.InstructorsPage;
import UtilsClasses.ConfigManager;
import UtilsClasses.HybridTestError;

public class InstructorsTest extends baseclassnew {
	@Test(priority = 3)
	public void Instructors() {

		System.out.println("🔹 Starting Instructor Test");
		int categoryId = ConfigManager.loadCategoryId();
		InstructorsPage Instructors = new InstructorsPage(driver);
		Instructors.openInstructorPage();

		String apiResponse = Instructors_Api.Get_InstructorsforUser(categoryId);
		JSONObject responseJson = new JSONObject(apiResponse);

		if (!responseJson.has("data")) {
			System.err.println("❌ API response missing 'data' array!");
			Assert.fail("Invalid API response");
		}

		JSONArray instructorsData = responseJson.getJSONArray("data");

		List<String> apiInstructorNames = new ArrayList<>();

		for (int i = 0; i < instructorsData.length(); i++) {
			JSONObject item = instructorsData.getJSONObject(i);

			if (item.has("name")) {
				String apiName = item.getString("name").trim();
				apiInstructorNames.add(apiName);
			}
		}

		
		List<String> missingInUI = Instructors.validateInstructorList(apiInstructorNames);

		if (missingInUI.isEmpty()) {
			System.out.println("✅ All instructors are displayed correctly in UI.");
		} else {
			HybridTestError.fail("Instructors", apiInstructorNames, missingInUI);
		}
	}
}