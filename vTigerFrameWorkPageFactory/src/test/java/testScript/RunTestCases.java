package testScript;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;


import vTigerPages.HomePage;
import vTigerPages.LeadDetailsPage;
import vTigerPages.LeadInformationPage;
import vTigerPages.LeadsCreationPage;
import vTigerPages.LoginPage;
import vTigerUtils.WebUtils;

public class RunTestCases extends TestBasePage {
	 HomePage homeObj;
	    LoginPage loginObj;
	    LeadDetailsPage leadDetailsPageObj ;
	    LeadsCreationPage leadsCreationPageObj ;
	    LeadInformationPage leadInformationPageObj ;
	    
	    @BeforeClass
	    public void initPages() {
	        homeObj = new HomePage(utils);   
	        loginObj = new LoginPage(utils);
	        leadDetailsPageObj  =       new LeadDetailsPage(utils);
	        leadsCreationPageObj  =     new LeadsCreationPage(utils);
	        leadInformationPageObj =      new LeadInformationPage(utils);
	    }
	    
	    
	    
	@BeforeMethod
	public void tc001() throws InterruptedException {

		loginObj.validLogin("admin", "admin");
	}
	@Test
	public void dummyTest() {
	    System.out.println("Execution trigger");
	}
	public void tc002() throws InterruptedException {
		loginObj.invalidLogin("admin", "admin123");
	}
	
	public void tc003() throws InterruptedException {
		loginObj.invalidLogin("admin123", "admin");	
	}
	
	public void tc004() throws InterruptedException {
		loginObj.invalidLogin("admin13","admin123");
	}
	
	public void tc005() throws InterruptedException {
		loginObj.invalidLogin("", "admin");
	}
	
	public void tc006() throws InterruptedException {
		loginObj.invalidLogin("admin", "");
	}
	
	public void tc007() throws InterruptedException {

		loginObj.validLogin("admin", "admin");
		homeObj.leadButtonValidation();
		
	}
	public void tc008() throws InterruptedException {
		loginObj.validLogin("admin", "admin");
		
	}
	
	@Test(enabled = false)
	public void tc009() throws InterruptedException {
		loginObj.validLogin("admin", "admin");
		homeObj.clickOnLead();
		leadDetailsPageObj.clickOnLeadCreateButton();

	}
	
	@Test(enabled=false)
	public void tc010() throws InterruptedException {
		loginObj.validLogin("admin", "admin");
		homeObj.clickOnLead();
		leadDetailsPageObj.clickOnLeadCreateButton();
		leadsCreationPageObj.fillFirstName();
		leadsCreationPageObj.fillLastName();
		leadsCreationPageObj.fillCompanyName();
		leadsCreationPageObj.assignToUser();
		leadsCreationPageObj.saveLead();
		leadInformationPageObj.validEditButton();

		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
