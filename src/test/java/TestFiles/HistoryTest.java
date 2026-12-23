package TestFiles;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Api_Files.History_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.HistoryPage;
import UtilsClasses.ConfigManager;
import UtilsClasses.HybridTestError;

public class HistoryTest extends baseclassnew {

	@Test(priority = 2)
	public void History() {
		HistoryPage historyPage = new HistoryPage(driver);
		historyPage.NavigateToHistoryPage();
		String apiResponse = History_Api.Get_HistoryforUser();
		if (apiResponse == null || apiResponse.trim().isEmpty()) {
			HybridTestError.fail("History API response", "non-empty response", apiResponse);
		}

		JSONObject responseJson = new JSONObject(apiResponse);
		JSONArray historyData = responseJson.optJSONArray("data");
		if (historyData == null || historyData.length() == 0) {
			System.out.println("No history data found in API response.");
			return;
		}

		int storedUserId = ConfigManager.loadUserId();
		System.out.println("Stored login user ID: " + storedUserId);
		List<String> apiVideoNames = new ArrayList<>();
		List<String> missingInUI = new ArrayList<>();

		for (int i = 0; i < historyData.length(); i++) {
			JSONObject item = historyData.optJSONObject(i);
			if (item == null) {
				continue;
			}
			int rowUserId = item.optInt("user_id", 0);
			if (storedUserId > 0 && rowUserId > 0 && rowUserId != storedUserId) {
				HybridTestError.fail("History API user ID", storedUserId, rowUserId);
			}
			JSONObject video = item.optJSONObject("video");
			if (video == null) {
				continue;
			}
			String apiVideoName = video.optString("name", "").trim();
			if (apiVideoName.isEmpty()) {
				continue;
			}
			apiVideoNames.add(apiVideoName);
			System.out.println("Checking API history video: " + apiVideoName);
			WebElement videoElement = historyPage.scrollToVideoByName(apiVideoName);
			if (videoElement == null) {
				missingInUI.add(apiVideoName);
			}
		}
		System.out.println("API history videos: " + apiVideoNames.size());
		System.out.println("API videos found in UI: " + (apiVideoNames.size() - missingInUI.size()));
		if (!missingInUI.isEmpty()) {
			HybridTestError.fail("History videos", apiVideoNames, missingInUI);
		}
	}
}