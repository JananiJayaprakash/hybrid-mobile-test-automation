package TestFiles;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.SubCategory_Api;
import BaseApi.Login_Api;
import Raaonline_2.RaaonlineProject.CoursePage;

public class CourseTest extends SubcategoryTest {

	@Test(priority = 4)
	public void courses() throws Exception {

		String apiResponse = SubCategory_Api.Get_subcategoryforUser(Login_Api.categoryId);
		System.out.println("API Response: " + apiResponse);

		if (apiResponse == null || apiResponse.isEmpty()) {
			Assert.fail("No subcategories returned from API!");
		}

		JSONObject responseJson = new JSONObject(apiResponse);
		JSONArray subCategories = responseJson.optJSONArray("data");

		if (subCategories == null || subCategories.length() == 0) {
			Assert.fail("No subcategories found in API 'data'!");
		}

		CoursePage coursePage = new CoursePage(driver);
		coursePage.NavigateToVideosPage();

		List<String> failedUiNames = new ArrayList<>();
		int maxSubCategories = Math.min(3, subCategories.length());

		for (int i = 0; i < maxSubCategories; i++) {
			JSONObject subCategory = subCategories.getJSONObject(i);
			String subCatName = subCategory.getString("name");

			System.out.println("\n🔹 SubCategory API name → " + subCatName);

			boolean subCategoryVisible = coursePage.scrollAndVerifySubCategoryByText(subCatName);
			Assert.assertTrue(subCategoryVisible,
					"Subcategory API name not found on UI: " + subCatName);

			coursePage.scrollAndClickSubCategoryByText(subCatName);

			JSONArray courses = subCategory.optJSONArray("courses");
			if (courses == null || courses.length() == 0) {
				System.out.println("⚠ No courses returned for subcategory: " + subCatName);
				continue;
			}

			int maxCourses = Math.min(2, courses.length());
			for (int j = 0; j < maxCourses; j++) {
				JSONObject course = courses.getJSONObject(j);
				String courseName = course.getString("name");

				System.out.println("   🔸 Course API name → " + courseName);

				boolean courseVisible = coursePage.scrollAndVerifyCourseByText(courseName);
				if (!courseVisible) {
					failedUiNames.add(subCatName + " > " + courseName);
					System.out.println("   ❌ Course API name not found on UI: " + courseName);
					continue;
				}

				System.out.println("   ✅ Course name verified on UI: " + courseName);
				coursePage.scrollAndClickCourseByText(courseName);

				boolean courseNameOnDetails = coursePage.verifyCourseNameOnDetailsScreen(courseName);
				if (!courseNameOnDetails) {
					failedUiNames.add(subCatName + " > " + courseName + " (details page)");
					System.out.println("   ❌ Course name missing on details screen: " + courseName);
				} else {
					System.out.println("   ✅ Course name displayed on details screen: " + courseName);
				}

				boolean freeLecturesVisible = coursePage.verifyFreeLecturesAndCurriculumVisible();
				if (freeLecturesVisible) {
					System.out.println("   ✅ 'Free Lectures & Curriculum' section verified");
				} else {
					System.out.println("   ⚠ 'Free Lectures & Curriculum' section not displayed");
				}

				// Return from the course details screen to the subcategory course list
				driver.navigate().back();
			}
		}

		if (!failedUiNames.isEmpty()) {
			Assert.fail("API course names missing on UI: " + String.join(" | ", failedUiNames));
		}
	}
}