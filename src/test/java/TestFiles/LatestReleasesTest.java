package TestFiles;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.LatestRelease_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.LatestReleasesPage;
import UtilsClasses.ConfigManager;
import UtilsClasses.HybridTestError;

public class LatestReleasesTest extends baseclassnew {

	@Test(priority = 2)
	public void LatestRelease() throws Exception {
		System.out.println("🔹 Starting Instructor Test");
		int categoryId = ConfigManager.loadCategoryId();

		LatestReleasesPage latestReleases = new LatestReleasesPage(driver);
		latestReleases.NavigateToLatestReleasespage();

		String apiResponse = LatestRelease_Api.Get_LatestReleasesforUser(categoryId);
		JSONObject responseJson = new JSONObject(apiResponse);

		if (!responseJson.has("data")) {
			Assert.fail("❌ API response does not contain 'data' array!");
			return;
		}

		JSONArray sections = responseJson.getJSONArray("data");

		List<String> apiVideos = new ArrayList<>();
		List<String> apiTopics = new ArrayList<>();
		List<String> apiCourses = new ArrayList<>();

		for (int i = 0; i < sections.length(); i++) {
			JSONObject section = sections.getJSONObject(i);

			String type = section.optString("type", "").toLowerCase(); 
			JSONArray subCategories = section.getJSONArray("data");

			for (int j = 0; j < subCategories.length(); j++) {
				JSONObject subCat = subCategories.getJSONObject(j);
				JSONArray items = subCat.getJSONArray("items");

				for (int k = 0; k < items.length(); k++) {
					JSONObject item = items.getJSONObject(k);

					if (item.has("name")) {
						String name = item.getString("name").trim();

						if (type.equals("video")) {
							apiVideos.add(name);
						} else if (type.equals("topic")) {
							apiTopics.add(name);
						} else if (type.equals("course")) {
							apiCourses.add(name);
						}
					}
				}
			}
		}

		System.out.println("🎥 API Videos: " + apiVideos);
		System.out.println("🧠 API Topics: " + apiTopics);
		System.out.println("📚 API Courses: " + apiCourses);

		Assert.assertFalse(apiVideos.isEmpty() && apiTopics.isEmpty() && apiCourses.isEmpty(),
				"❌ Latest Releases API returned no items!");

		if (latestReleases.isTabPresent("Videos") && !apiVideos.isEmpty()) {
			latestReleases.navigateToTab("Videos");
			validateUIElements(latestReleases, apiVideos, "Videos");
		}

		if (latestReleases.isTabPresent("Topics") && !apiTopics.isEmpty()) {
			latestReleases.navigateToTab("Topics");
			validateUIElements(latestReleases, apiTopics, "Topics");
		}

		if (latestReleases.isTabPresent("Courses") && !apiCourses.isEmpty()) {
			latestReleases.navigateToTab("Courses");
			validateUIElements(latestReleases, apiCourses, "Courses");
		}
	}

	private void validateUIElements(LatestReleasesPage page, List<String> apiList, String section) {

		if (apiList.isEmpty()) {
			Assert.fail("❌ API returned empty list for " + section);
			return;
		}

		List<String> missing = new ArrayList<>();

		for (String name : apiList) {
			WebElement element = page.getLatestReleasesElementByName(name);
			if (element == null) {
				missing.add(name);
			}
		}

		if (missing.isEmpty()) {
			System.out.println("✅ All " + section + " from API are present in UI!");
		} else {
			System.err.println("❌ Missing " + section + " in UI: " + missing);
			HybridTestError.fail(section + " Items", apiList, missing);
		}
	}
}