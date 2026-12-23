package TestFiles;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.Bookmarks_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.BookmarksPage;
import UtilsClasses.HybridTestError;
import io.appium.java_client.AppiumBy;

public class BookmarksTest extends baseclassnew {

	@Test(priority = 2)
	public void Bookmarks() {
		BookmarksPage bookmarksPage = new BookmarksPage(driver);
		bookmarksPage.NavigateToBookmarksPage();

		String apiResponse = Bookmarks_Api.Get_bookmarksforUser();
		JSONObject responseJson = new JSONObject(apiResponse);

		if (!responseJson.has("data")) {
			System.err.println("❌ API response does not contain 'data' object!");
			Assert.fail("API response invalid");
			return;
		}

		JSONObject dataObject = responseJson.getJSONObject("data");
		if (!dataObject.has("rows")) {
			System.err.println("❌ API response does not contain 'rows' array!");
			Assert.fail("Missing 'rows' key in data object");
			return;
		}

		JSONArray bookmarksArray = dataObject.getJSONArray("rows");
		if (bookmarksArray.length() == 0) {
			System.out.println("No bookmark data found in API response.");
			return;
		}

		List<String> videoBookmarks = new ArrayList<>();
		List<String> ebookBookmarks = new ArrayList<>();
		List<String> slideBookmarks = new ArrayList<>();

		for (int i = 0; i < bookmarksArray.length(); i++) {
			JSONObject item = bookmarksArray.getJSONObject(i);
			String type = item.optString("type", "").trim();

			switch (type) {
			case "video":
				if (item.has("video") && !item.isNull("video")) {
					String name = item.getJSONObject("video").getString("name").trim();
					videoBookmarks.add(name);
				}
				break;
			case "ebook":
				if (item.has("ebook") && !item.isNull("ebook")) {
					String name = item.getJSONObject("ebook").getString("name").trim();
					ebookBookmarks.add(name);
				}
				break;
			case "slide":
				if (item.has("slide") && !item.isNull("slide")) {
					String name = item.getJSONObject("slide").getString("name").trim();
					slideBookmarks.add(name);
				}
				break;
			}
		}

		verifyBookmarksByType(bookmarksPage, "Videos", videoBookmarks);
		verifyBookmarksByType(bookmarksPage, "Ebooks", ebookBookmarks);
		verifyBookmarksByType(bookmarksPage, "Slides", slideBookmarks);
	}

	private void verifyBookmarksByType(BookmarksPage page, String tabName, List<String> apiList) {
		System.out.println("\n🔹 Checking " + tabName + " Tab...");
		page.navigateToTab(tabName);
		int uiCount = getCountFromTab(tabName);
		int apiCount = apiList.size();
		System.out.println("📊 API Count = " + apiCount + " | UI Count = " + uiCount);

		if (apiCount != uiCount) {
			HybridTestError.fail(tabName + " Count", apiCount, uiCount);
		}

		List<String> missingInUI = new ArrayList<>();
		for (String apiName : apiList) {
			WebElement element = page.getBookmarksElementByName(apiName);
			if (element == null) {
				missingInUI.add(apiName);
			} else {
				System.out.println("🎥 Found in UI: " + apiName);
			}
		}

		if (missingInUI.isEmpty()) {
			System.out.println("✅ All " + tabName + " bookmarks from API are present in UI!");
		} else {
			HybridTestError.fail(tabName + " Items", apiList, missingInUI);
		}
	}

	private int getCountFromTab(String tabName) {
		String tabText = driver
				.findElement(AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + tabName + "\")"))
				.getText();
		Matcher matcher = Pattern.compile("\\((\\d+)\\)").matcher(tabText);
		if (matcher.find()) {
			return Integer.parseInt(matcher.group(1));
		} else {
			System.err.println("⚠️ Could not find count in text: " + tabText);
			return 0;
		}
	}
}