package vTigerPages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import vTigerUtils.WebUtils;

public class LoginPage {
protected	WebUtils utils;
	
	public LoginPage(WebUtils utils) {
		this.utils=utils ;
		PageFactory.initElements(utils.getDriver(), this);
	}
	
	
	@FindBy(xpath =  "//input[@name='user_name']")
	private WebElement userName;
	
	@FindBy(xpath = "//input[@name='user_password']")
	private WebElement  passWord ;
	
	@FindBy(xpath = "//input[@id='submitButton']")
	private WebElement login ; 
	
	
	public void validLogin(String usernameValue, String passwordValue) throws InterruptedException {
		utils.sendKeys(userName,usernameValue );
		utils.sendKeys(passWord,passwordValue );
		utils.click(login);
	}
	
	public void invalidLogin(String usernameValue, String passwordValue) throws InterruptedException {
		utils.sendKeys(userName,usernameValue );
		utils.sendKeys(userName,passwordValue );
		utils.click(login);
		
	}
		
	
}
