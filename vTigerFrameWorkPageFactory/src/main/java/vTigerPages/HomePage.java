package vTigerPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import vTigerUtils.WebUtils;

public class HomePage {
	protected	WebUtils utils;
	
	@FindBy(xpath="//a[text()='Leads']")
	private WebElement leadButton;
	
	
	
	public HomePage(WebUtils utils ) {
		this.utils= utils;
		PageFactory.initElements(utils.getDriver(), this);
		
	}
	
	
	public void leadButtonValidation() throws InterruptedException {
		utils.isEnabled(leadButton);
		utils.isDisplayed(leadButton);
		
	}
	public void clickOnLead() throws InterruptedException {
		utils.click(leadButton);
	}
	
	
}
