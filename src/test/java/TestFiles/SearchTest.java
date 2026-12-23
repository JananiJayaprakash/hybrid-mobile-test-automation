package TestFiles;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.Search_Api;
import BaseClass.baseclassnew;

import Raaonline_2.RaaonlineProject.SearchPage;
import UtilsClasses.ConfigManager;

public class SearchTest extends baseclassnew {

	@Test(priority = 3)
	public void Search() throws Exception {

		System.out.println("🔹 Starting Search Test");
		int categoryId = ConfigManager.loadCategoryId();
		System.out.println("Category ID for Search: " + categoryId);

		SearchPage Search = new SearchPage(driver);
		System.out.println("Click & Navigate Search Page");
		Search.SearchIcon();

		Map<String, String> apiResult = Search_Api.GetSearch(categoryId);
		String queryValue = apiResult.get("query");
		String apiResponse = apiResult.get("response");

		System.out.println("🔹 Typing in UI: " + queryValue);
		Search.enterSearchQuery(queryValue);

		JSONObject responseJson = new JSONObject(apiResponse);
		if (!responseJson.has("data")) {
			System.err.println("❌ API response missing 'data' array!");
			Assert.fail("Invalid API response");
		}

		JSONArray SearchData = responseJson.getJSONArray("data");

		List<String> apiNames = new ArrayList<>();

		for (int i = 0; i < SearchData.length(); i++) {
			JSONObject item = SearchData.getJSONObject(i);

			Assert.assertTrue(item.has("name"), "Search API result is missing its name: " + item);
			String apiName = item.getString("name").trim();
			apiNames.add(apiName);
		}
		Assert.assertFalse(apiNames.isEmpty(), "Search API returned no named results for: " + queryValue);
		System.out.println("API Results: " + apiNames);

		List<String> uiNames = Search.getUiSearchResults();
		Set<String> normalizedUiNames = new HashSet<>();
		for (String uiName : uiNames) {
			normalizedUiNames.add(uiName.trim().toLowerCase(Locale.ROOT));
		}

		List<String> missingInUI = new ArrayList<>();

		for (String apiName : apiNames) {
			boolean found = normalizedUiNames.contains(apiName.toLowerCase(Locale.ROOT));
			if (!found) {
				found = Search.scrollToSearchText(apiName);
			}

			if (found) {
				System.out.println("✅ Found in UI: " + apiName);
			} else {
				System.out.println("❌ Missing in UI: " + apiName);
				missingInUI.add(apiName);
			}
		}

		if (missingInUI.isEmpty()) {

			System.out.println("✅ All Search results are displayed correctly in UI.");

		} else {

			System.err.println("❌ Missing Search results in UI: " + missingInUI);
			Assert.fail("Some Search results are missing in UI");
		}
	}
}
