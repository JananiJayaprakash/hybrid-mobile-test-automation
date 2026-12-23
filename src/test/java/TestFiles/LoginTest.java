package TestFiles;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseApi.Login_Api;
import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.Loginpage;
import UtilsClasses.ConfigReader;

import java.util.List;
import java.util.Map;

public class LoginTest extends baseclassnew {

	@Test(priority = 1)
	public void HybridLoginTest() {
		List<Map<String, String>> users = ConfigReader.getAllUsers();
		Loginpage loginPage = new Loginpage(driver);

		for (Map<String, String> user : users) {
			String username = user.get("username");
			String password = user.get("password");
			String token = Login_Api.loginUser(username, password);

			loginPage.enterUsername(username);
			loginPage.enterPassword(password);
			loginPage.clickLogin();

			if (token == null) {
				String appError = loginPage.waitForLoginError(Login_Api.apiErrorMessages);
				System.out.println("API Error: " + Login_Api.apiErrorMessage);
				System.out.println("App Error: " + appError);
				Assert.assertNotNull(appError,
						"App did not display a login error matching API response: "
								+ Login_Api.apiErrorMessage);
				continue;
			}

			Assert.assertTrue(loginPage.isLoginSuccessful(), "UI login failed for " + username);
		}
	}
}