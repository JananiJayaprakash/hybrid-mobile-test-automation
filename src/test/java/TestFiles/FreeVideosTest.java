package TestFiles;

import org.testng.annotations.Test;

import Api_Files.FreeVideos_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.FreeVideosPage;
import UtilsClasses.ConfigManager;
import UtilsClasses.HybridTestError;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;

public class FreeVideosTest extends baseclassnew {

	@Test(priority = 2)
	public void validateFreeVideosFromAPIInUI() throws Exception {
		System.out.println("🔹 Starting Free videos Test");
		int categoryId = ConfigManager.loadCategoryId();
		
		FreeVideosPage freeVideoPage = new FreeVideosPage(driver);
		freeVideoPage.navigateToFreeVideos();

		FreeVideos_Api api = new FreeVideos_Api();
		String apiResponse = api.GetFreeVideosForUser(categoryId);

		JSONObject responseJson = new JSONObject(apiResponse);
		JSONArray dataArray = responseJson.getJSONArray("data");

		for (int i = 0; i < dataArray.length(); i++) {
			JSONObject dataObj = dataArray.getJSONObject(i);

			String categoryName = dataObj.getJSONObject("sub_category").getString("name");
			System.out.println("\n📂 Category: " + categoryName);

			if (dataObj.has("videos")) {
				JSONArray videosArray = dataObj.getJSONArray("videos");

				for (int j = 0; j < videosArray.length(); j++) {
					JSONObject videoObj = videosArray.getJSONObject(j);

					if (videoObj.has("name")) {
						String apiVideoName = videoObj.getString("name").trim();
						System.out.println("🎬 Checking: " + apiVideoName);

						WebElement videoElement = freeVideoPage.getVideoElementByName(apiVideoName);
						if (videoElement == null) {
							HybridTestError.fail("Free Video", apiVideoName, "NOT FOUND in UI");
						}
					}
				}
			}
		}
	}
}