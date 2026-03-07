package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import genericMethods.Utils;

public class LoginPage extends Utils {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	private By userName = By.xpath("//input[@name='user_name']");
	private By passWord = By.xpath("//input[@name='user_password']");
	private By login = By.xpath("//input[@id='submitButton']");

	public void enterUsername(String username) {
		sendKeys(userName, username);
	}

	public void enterPassword(String password) {
		sendKeys(passWord, password);
	}

	public void clickLogin() throws InterruptedException {
		click(login);
	}

	public void login(String username, String password) throws InterruptedException {
		enterUsername(username);
		enterPassword(password);
		clickLogin();
	}

}
