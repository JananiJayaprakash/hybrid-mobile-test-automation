package TestFiles;

import org.testng.annotations.Test;
import Raaonline_2.RaaonlineProject.VideoPage;


public class VideosTest extends LoginTest {
	@Test
	public void testVideosPage() throws InterruptedException {
		VideoPage Videos = new VideoPage(driver);

		System.out.println("navigating to videos page");
		Videos.NavigateToVideosPage();
		System.out.println("Selecting sub category");
		Videos.scrollAndClick("MD/DNB Anesthesia");
		System.out.println("Selecting Course");
		Videos.SelectcourseInList();
		System.out.println("Selecting VideoLectures");
		Videos.SelectVideoLecturesInList();
		System.out.println("waiting...");

	}
	

}
