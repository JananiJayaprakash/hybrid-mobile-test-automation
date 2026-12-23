package TestFiles;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

import Api_Files.MyCourse_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.MycoursePage;

public class MycourseTest extends baseclassnew {

	@Test(priority = 2)
	public void Mycourse() throws Exception {
		MycoursePage mycoursePage = new MycoursePage(driver);
		mycoursePage.NavigateToMycoursePage();

		System.out.println("🔹 Fetching My Course API Data...");
		String apiResponse = MyCourse_Api.Get_MycourseforUser();
		JSONObject responseJson = new JSONObject(apiResponse);
		JSONObject data = responseJson.getJSONObject("data");

		JSONArray subCategories = data.getJSONArray("sub_categories");
		for (int i = 0; i < subCategories.length(); i++) {
			JSONObject subCategory = subCategories.getJSONObject(i);
			String subCategoryName = subCategory.getString("name");
			String subCategoryExpired = String.valueOf(subCategory.get("expired_at"));

			System.out.println(subCategoryName + " valid until: " + convertApiDateToUIDateSafe(subCategoryExpired));

			JSONArray subCourses = subCategory.getJSONArray("courses");
			for (int j = 0; j < subCourses.length(); j++) {
				JSONObject course = subCourses.getJSONObject(j);
				String courseName = course.getString("name");
				System.out.println("   " + (j + 1) + ". " + courseName);
			}
		}

		JSONArray IndividealCourses = data.getJSONArray("courses");
		System.out.println("\n🔹 Individual purchased Courses List:");
		for (int k = 0; k < IndividealCourses.length(); k++) {
			JSONObject course = IndividealCourses.getJSONObject(k);
			String courseName = course.getString("name");
			String courseExpired = String.valueOf(course.get("expired_at"));
			System.out.println(
					"   " + (k + 1) + ". " + courseName + " valid until: " + convertApiDateToUIDateSafe(courseExpired));
		}
	}

	public String convertApiDateToUIDateSafe(String apiDate) {
		try {
			if (apiDate == null || apiDate.equalsIgnoreCase("lifetime") || apiDate.equalsIgnoreCase("null")) {
				return "Valid for Lifetime";
			}

			if (apiDate.matches("\\d+")) {
				long timestamp = Long.parseLong(apiDate);
				Instant instant = Instant.ofEpochMilli(timestamp);
				LocalDateTime dateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
				DateTimeFormatter uiFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
				return "Valid until " + dateTime.format(uiFormatter);
			}

			LocalDateTime dateTime = LocalDateTime.parse(apiDate, DateTimeFormatter.ISO_DATE_TIME);
			DateTimeFormatter uiFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
			return "Valid until " + dateTime.format(uiFormatter);

		} catch (Exception e) {
			return "Valid until (unknown format: " + apiDate + ")";
		}
	}
}
