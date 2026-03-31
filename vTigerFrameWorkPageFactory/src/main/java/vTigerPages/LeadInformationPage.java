package vTigerPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import vTigerUtils.WebUtils;

public class LeadInformationPage {

	private WebUtils utils ;
	private WebDriver driver ;
	
	
	public LeadInformationPage(WebUtils utils ) {
		this.utils=utils ;
		PageFactory.initElements(utils.getDriver(), this);
	}
	
	@FindBy(xpath="//input[@name='Edit']")
	private WebElement editButton;
	
	public  void validEditButton() {
		utils.validateGetText(editButton, "Edit");
	}
	
}
