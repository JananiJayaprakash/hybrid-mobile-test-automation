package TestFiles;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Api_Files.McqCategory_Api;
import Api_Files.MyCourse_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.McqCategoryPage;
import UtilsClasses.ConfigManager;
import UtilsClasses.HybridTestError;

@Test(priority = 1)
public class McqCategoryTest extends baseclassnew {

	public void McqCategoryLevel() throws Exception {
		McqCategoryPage McqsPage = new McqCategoryPage(driver);
		McqsPage.NavigateToMcqspage();
		List<Integer> purchasedMcqIds = MyCourse_Api.getPurchasedMcqIds();

		if (purchasedMcqIds.isEmpty()) {
			System.out.println("⚠ No purchased MCQs found. Ending test execution.");
			return;
		}

		int categoryId = ConfigManager.loadCategoryId();
		String apiResponse = McqCategory_Api.Get_McqcategoryforUser(categoryId);
		JSONObject responseJson = new JSONObject(apiResponse);
		if (!responseJson.has("data") || responseJson.isNull("data")
				|| responseJson.optJSONArray("data") == null
				|| responseJson.getJSONArray("data").length() == 0) {
			System.out.println("⚠ No MCQ categories found for category ID: " + categoryId);
			return;
		}

		JSONArray dataArray = responseJson.getJSONArray("data");
		for (int i = 0; i < dataArray.length(); i++) {
			JSONObject categoryObj = dataArray.getJSONObject(i);
			String apiCategoryName = categoryObj.optString("name", "").trim();
			if (apiCategoryName.isEmpty()) {
				continue;
			}

			System.out.println("📘 Checking Category: " + apiCategoryName);
			WebElement categoryElement = McqsPage.getMcqElementByName(apiCategoryName);
			if (categoryElement == null) {
				HybridTestError.fail("MCQ Category", apiCategoryName, "NOT FOUND in UI");
			}
			String uiCategoryName = categoryElement.getText().trim();
			if (!uiCategoryName.equals(apiCategoryName)) {
				HybridTestError.fail("MCQ Category Name", apiCategoryName, uiCategoryName);
			}

			JSONArray mcqList = categoryObj.optJSONArray("mcqs");
			if (mcqList == null || mcqList.length() == 0) {
				System.out.println("  ⚠ No MCQs found → Skipping category: " + apiCategoryName);
				continue;
			}

			for (int j = 0; j < mcqList.length(); j++) {
				JSONObject mcqObj = mcqList.getJSONObject(j);
				int apiMcqId = mcqObj.optInt("id", 0);
				String apiMcqName = mcqObj.optString("name", "").trim();
				if (apiMcqName.isEmpty()) {
					continue;
				}
				System.out.println("   → Checking MCQs: " + apiMcqName);
				System.out.println("   → MCQ ID: " + apiMcqId);
				McqCategory_Api.McqId = apiMcqId;
				WebElement uiElement = McqsPage.getMcqByName(apiCategoryName, apiMcqName);
				if (uiElement == null) {
					HybridTestError.fail("MCQ Name", apiMcqName, "NOT FOUND in UI");
				}
				String uiText = uiElement.getText().trim();
				if (!uiText.equals(apiMcqName)) {
					HybridTestError.fail("MCQ Name", apiMcqName, uiText);
				}
			}
		}
		System.out.println("\n🎉 Available MCQ categories and MCQs verified successfully!");
	}
}