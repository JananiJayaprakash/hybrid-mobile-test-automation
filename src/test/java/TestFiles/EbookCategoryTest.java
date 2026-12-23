package TestFiles;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Api_Files.EbookCategory_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.EbookCategoryPage;
import UtilsClasses.ConfigManager;
import UtilsClasses.HybridTestError;

@Test(priority = 3)
public class EbookCategoryTest extends baseclassnew {

	public void verifyAllCategoriesAndEbooks() throws Exception {
		EbookCategoryPage ebookPage = new EbookCategoryPage(driver);
		ebookPage.NavigateToEbookspage();
		int categoryId = ConfigManager.loadCategoryId();
		String apiResponse = EbookCategory_Api.Get_EbookcategoryforUser(categoryId);

//		String apiResponse = EbookCategory_Api.Get_EbookcategoryforUser(Login_Api.categoryId);

		JSONObject json = new JSONObject(apiResponse);

		if (!json.has("data") || json.isNull("data")) {
			System.out.println("⚠ No ebook data found for category ID: " + categoryId);
			return;
		}

		JSONArray dataArray = json.optJSONArray("data");
		if (dataArray == null || dataArray.length() == 0) {
			System.out.println("⚠ No ebook categories found for category ID: " + categoryId);
			return;
		}

		for (int i = 0; i < dataArray.length(); i++) {
			JSONObject categoryObj = dataArray.getJSONObject(i);
			String apiCategoryName = categoryObj.getString("name").trim();
			System.out.println("📘 Checking Category: " + apiCategoryName);

			WebElement categoryElement = ebookPage.getEbbokElementByName(apiCategoryName);
			if (categoryElement == null) {
				HybridTestError.fail("Ebook Category", apiCategoryName, "NOT FOUND in UI");
			}
			String uiCategoryName = categoryElement.getText().trim();
			if (!uiCategoryName.equals(apiCategoryName)) {
				HybridTestError.fail("Ebook Category Name", apiCategoryName, uiCategoryName);
			}

			JSONArray ebookList = categoryObj.optJSONArray("EbookCategoryInfos");
			if (ebookList == null || ebookList.length() == 0) {
				System.out.println("   ⚠ No ebooks found → Skipping category: " + apiCategoryName);
				continue;
			}

			for (int j = 0; j < ebookList.length(); j++) {
				JSONObject ebookObj = ebookList.getJSONObject(j);
				String apiEbookName = ebookObj.getString("name").trim();
				System.out.println("   → Checking Ebook: " + apiEbookName);
				WebElement uiElement = ebookPage.getEbbokElementByName(apiEbookName);
				if (uiElement == null) {
					HybridTestError.fail("Ebook Name", apiEbookName, "NOT FOUND in UI");
				}
				String uiText = uiElement.getText().trim();
				if (!uiText.equals(apiEbookName)) {
					HybridTestError.fail("Ebook Name", apiEbookName, uiText);
				}
			}
		}
		System.out.println("\n🎉 Categories and available Ebooks Verified Successfully!");
	}
}