package github;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class GethubPracticeTest {
	@Test
	public void gethubPracticeTest() {
		Reporter.log("Hii Github",true);
		String Browser = System.getProperty("browser");
		System.out.println(Browser);
	}
}
