package testScript;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import vTigerUtils.WebUtils;

public class TestBasePage {

	protected WebDriver driver ;
protected	WebUtils utils ;
	
	@BeforeSuite
	public void tierSetUp() throws InterruptedException {
		 utils = 	new WebUtils();
		driver = utils.launchBrowser("chrome");
		utils.openUrl("http://localhost:8889/");
		utils.maximizeWindow();
		
	}
	@AfterClass
	public void tierDown() {
		driver.close();
		
	}
	public void tierQuit() {
		driver.quit();
	}
}
