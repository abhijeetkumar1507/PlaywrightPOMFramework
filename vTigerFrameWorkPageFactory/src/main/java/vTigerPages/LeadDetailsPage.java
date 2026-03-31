package vTigerPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import vTigerUtils.WebUtils;

public class LeadDetailsPage {
	protected WebDriver driver ;
	protected WebUtils utils ;
	
	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement createLeadButton; 

	public LeadDetailsPage(WebUtils utils ) {
		this.utils = utils ;
		PageFactory.initElements(utils.getDriver(), this);
		
	}
	public void leadCreateButtonValidation() throws InterruptedException {
		utils.isEnabled(createLeadButton);
		utils.isDisplayed(createLeadButton);
	}
	
	public void clickOnLeadCreateButton() throws InterruptedException {
		utils.click(createLeadButton);
	}
}
