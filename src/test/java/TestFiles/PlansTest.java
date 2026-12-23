package TestFiles;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import Api_Files.Plans_Api;
import BaseApi.AuthManager_Api;
import BaseApi.Login_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.PlansPage;

public class PlansTest extends baseclassnew {

	@Test(priority = 3)
	public void verifyPlansUI() throws Exception {
		PlansPage planpage = new PlansPage(driver);
		planpage.navigateToProfilePage();
		planpage.navigateToPlansPage();

		AuthManager_Api.getUserToken();
		int categoryId = Login_Api.categoryId;
		Assert.assertTrue(categoryId > 0, "Category ID was not initialized by API authentication");

		String apiResponse = Plans_Api.Get_PlansforUser(categoryId);
		JSONObject responseJson = new JSONObject(apiResponse);
		JSONArray plans = responseJson.getJSONArray("data");
		Assert.assertTrue(plans.length() > 0, "Plans API returned no plans for category ID: " + categoryId);

		System.out.println("🔹 Starting Plans Page UI Validation");

		int limit = Math.min(1, plans.length());

		for (int i = 0; i < limit; i++) {
			JSONObject plan = plans.getJSONObject(i);
			String planName = plan.getString("name");
			JSONArray planVersions = plan.getJSONArray("plan_versions");
			Assert.assertTrue(planVersions.length() > 0, "Plan has no versions: " + planName);
			JSONObject planVersion = planVersions.getJSONObject(0);

			String featureTitle = planVersion.getString("feature_title");
			String duration = planVersion.isNull("duration_label")
					? "Lifetime"
				: planVersion.getString("duration_label");
			
			String offerPrice = planVersion.getString("offer_price");

			System.out.println("\n🔸 Checking Plan: " + planName);

			boolean isDisplayed = planpage.isPlanDisplayed(planName);

			if (!isDisplayed) {
				System.out.println("Plan not visible. Scrolling...");
				planpage.scrollAndClick(planName);
				isDisplayed = planpage.isPlanDisplayed(planName);
			}
			Assert.assertTrue(isDisplayed, "❌ Plan not found in UI: " + planName);
			System.out.println("✅ Verified Plan in UI: " + planName);
			System.out.println("   ➤ Feature: " + featureTitle);
			System.out.println("   ➤ Duration: " + duration);
			System.out.println("   ➤ Offer Price: ₹ " + offerPrice);

			System.out.println("Plan: " + planName + ", Offer Price: " + offerPrice);
			planpage.clickPayButtonByPrice(offerPrice);
		}

	}
}