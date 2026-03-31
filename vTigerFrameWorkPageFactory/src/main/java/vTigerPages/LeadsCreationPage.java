package vTigerPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import vTigerUtils.WebUtils;

public class LeadsCreationPage {

	protected WebUtils utils ;
	protected WebDriver driver ;

	public LeadsCreationPage(WebUtils utils) {
		this.utils= utils ;
		PageFactory.initElements(utils.getDriver(), this);
	}

	@FindBy(xpath="//input[@name='firstname']")
	private WebElement firstName ;

	@FindBy(xpath="//input[@name='lastname']")
	private WebElement lastName ;

	@FindBy(xpath="//input[@name='company']")
	private WebElement companyName ;
	
	@FindBy(xpath ="//input[@name='assigntype']")
	private WebElement assignToUser ;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveLeadButton;
	
	
	public void fillFirstName() throws InterruptedException {
		utils.sendKeys(firstName, "Jack");
	}
	
	public void fillLastName() throws InterruptedException {
		utils.sendKeys(lastName, "Ryann");
	}
	
	public void fillCompanyName() throws InterruptedException {
		utils.sendKeys(companyName, "CIA");
	}
	public void assignToUser() throws InterruptedException {
		utils.click(assignToUser);
	}
	
	public void saveLead() throws InterruptedException {
		utils.click(saveLeadButton);
	}
	
	
	
	
}











