package TestFiles;

import org.testng.annotations.Test;

import BaseClass.baseclassnew;
import Raaonline_2.RaaonlineProject.GoogleSignInPage;

public class GoogleSingInTest extends baseclassnew{
		@Test(priority = 1)
		public class GoogleSignInTest extends baseclassnew {

		    @Test(priority = 1)
		    public void GoogleSignIn() {

		        GoogleSignInPage signin = new GoogleSignInPage(driver);
		        System.out.println("🔹 Starting Google Sign-In");

		        signin.ClickSignIn();
		        signin.ChooseYourAccount();
		        signin.ClickContinue();
		    }
		}

}
