package testScripts;

import pages.LoginPage;

public class Test extends BaseTest {

	@org.testng.annotations.Test
	public void validateLoginPage() throws InterruptedException {

		LoginPage page = new LoginPage(driver);
		page.login("admin", "admin");
	}
}
