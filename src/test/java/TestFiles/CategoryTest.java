package TestFiles;

import org.testng.Assert;
import org.testng.annotations.Test;

import Api_Files.Category_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.CategoryPage;
import UtilsClasses.ConfigManager;

public class CategoryTest extends baseclassnew {

	@Test(priority = 2)
	public void categorySelectionTest() throws Exception {

		System.out.println("🔹 Starting Category Hybrid Test");
		int categoryId = ConfigManager.loadCategoryId(); 

		System.out.println("🔹 Category ID from Login API: " + categoryId);

		Assert.assertTrue(categoryId > 0, "❌ Category ID is invalid");

		String categoryName = Category_Api.getCategoryForUser(categoryId);

		// Select in UI
		CategoryPage page = new CategoryPage(driver);
		page.selectCategory(categoryName);
		String newCategoryName = page.ChangeCategoryToEM();
		int newCategoryId = Category_Api.getCategoryIdByName(newCategoryName);

		ConfigManager.saveCategoryId(newCategoryId);
		System.out.println("🎉 Category sync successful and saved");
	}
}