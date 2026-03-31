package vTigerUtils;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebUtils {
private	WebDriver  driver ;

	public WebDriver  launchBrowser(String browserName ) {
		  driver=null;
		if(browserName.equalsIgnoreCase("Chrome")) {
		driver =	new ChromeDriver();
		}else if(browserName.equalsIgnoreCase("FireFox")) {
		driver =	new FirefoxDriver();
		}else if(browserName.equalsIgnoreCase("edge")) {
	driver =		new EdgeDriver();
		}else {
			System.out.println("invalid browser name ");
		}
		return driver ;
	}

	public WebDriver getDriver() {
		return driver;
	}
	
	
	public void maximizeWindow() {
		driver.manage().window().maximize();
	}

	///launching the browser by this mehod
	//@Param String  url is as the parameter 
	//@wait using explicit wait to wait until url is matched with the given url 
	//@Exception handling multiple exception throu try catch block 
	//@message printing the updation on the method whether it is failed or passed
	//@throw throwing the exception if it is failed
	//@Quit downing the excecution of browser launch 
	public void openUrl(String url) throws InterruptedException {
		try {
			driver.get(url);
			System.out.println("url has opened successfully..");	
		}catch(NullPointerException e) {
			new ChromeDriver();
			WebDriverWait wait =		new WebDriverWait(driver, Duration.ofSeconds(60));
			wait.until(ExpectedConditions.urlContains(url));

			e.printStackTrace();	
		} catch (Exception e) {
			System.out.println("url didn,t opened ..");
			e.printStackTrace();
			throw e;
		}finally {
		//	driver.quit();
		}

	}
	
	
	
	/*Finding the element form the UI By findElement
	 * @param : By locator is for finding the xpath of the element form the UI
	 * @return: returning the element what we found
	 * @message : printing the message if it got the element or not and 
	 * also tracking the error line by line
	 * /
	 */
//	public  WebElement  findElement(WebElement locator) throws InterruptedException {
//		WebElement element =null;
//		try {
//
//			driver.findElement(locator);
//		}catch(NoSuchElementException e) {
//			explicitlyWait(locator);
//			element =	driver.findElement(locator);
//			e.printStackTrace();
//		}catch(StaleElementReferenceException e) {
//			element =	driver.findElement(locator);
//			e.printStackTrace();
//
//		} catch (Exception e) {
//			System.out.println("element searching failed");
//			e.printStackTrace();
//		}
//		return element ;
//	}
	//clicking the element by this method
	//@By locator is as the parameter to send the xpath of he element 
	//@Validation  of the visibility and checked enabled or not 
	//@Exception handilng multiple excepton through try catch 
	//@Wait using explicit wait to wait until the element is visible 
	//@Message printig the message if it is failed or passed and tracking the error by printStackTrace
	
	public void click(WebElement locator) throws InterruptedException {
		try {
			WebElement element =	explicitlyWait(locator);

			if(element.isDisplayed()) {
				System.out.println("is visible on ui "+element.isDisplayed());
				element.click();
				System.out.println(" element clicked successfully ..");

			}else if(element.isEnabled()){
				System.out.println("element is enable on ui "+element.isEnabled());
				element.click();
				System.out.println(" element clicked successfully ..");

			}else {
				System.out.println("element is neither visibled nor enabled on ui");
			}
		}catch(NoSuchElementException e) {
			explicitlyWait(locator);
		}catch(StaleElementReferenceException e) {
			WebElement element =	explicitlyWait(locator);
			element.click();
			System.out.println(" element clicked successfully ..");

			e.printStackTrace();
		} catch(Exception e){
			System.out.println("element didn,t clicked ...failed");
			e.printStackTrace();
		}
	}




	//sendkeys mehod
	//@By locator is as the parameter to send the xpath of he element 
	//@String is the parameter to send the value in the element
	//@Exception handilng multiple excepton through try catch 
	//@Wait using explicit wait to wait until the element is visible 
	//@Message printig the message if it is failed or passed and tracking the error by printStackTrace
	public void sendKeys(WebElement locator , String value) throws InterruptedException {
		try {
			WebElement element =	explicitlyWait( locator);
			Thread.sleep(3000);
			element.sendKeys(value);
			System.out.println("value sent successfully .. ");

		}catch(NoSuchElementException e) {
			WebElement element =	explicitlyWait( locator);
			element.sendKeys(value);
			System.out.println("value sent successfully .. ");

			e.printStackTrace();
		}catch(StaleElementReferenceException e) {
			WebElement element =	explicitlyWait( locator);
			element.sendKeys(value);
			System.out.println("value sent successfully .. ");

			e.printStackTrace();
		} catch (Exception e) {
			System.out.println("value sent failed ...");
			e.printStackTrace();
		}

	}

	//clear  method
	//@By locator is as the parameter to send the xpath of he element 
	//@Exception handilng multiple excepton through try catch 
	//@Wait using explicit wait to wait until the element is visible 
	//@Message printig the message if it is failed or passed and tracking the error by printStackTrace
	public void clear(WebElement locator ) throws InterruptedException {
		try {
			WebElement element = 		explicitlyWait(locator);
			element.clear();
			System.out.println(" value cleared successfully ..");
		}catch(StaleElementReferenceException e) {
			WebElement element = 		explicitlyWait(locator);
			element.clear();
			e.printStackTrace();
		}catch(NoSuchElementException e) {
			WebElement element = 		explicitlyWait(locator);
			element.clear();
			e.printStackTrace();
		} catch (Exception e) {
			System.out.println("value clear failed..");
			e.printStackTrace();
		}
	}

	//=======================================================================================================================	
	//validation method
	//Validation of  getAttribute 
	//@By locator of getting the xpath of the element 
	//@String expectedValue is what we are expecting as a attributeValue
	//@String attributeName we are sending as parameter that we what the value of the attribute 
	//@Wait we are using explicitly wait to get he visibility of he element till i get it and the max time is 60 sec
	//@Exception  we are handling multiple exceptions here to run the code withought any inturruption
	//@Message we are sending he message of fail and pass of the validation
	public String  validateGetAttribute(WebElement locator, String expectedValue,String attributeName,String message) throws InterruptedException {
		String actualValue=null;

		WebElement element = 	explicitlyWait(locator);
		actualValue = element.getAttribute(attributeName);
		if(!actualValue.equals(expectedValue)) {
			String errorMsg = message + " - Attribute :" + attributeName + ",Expected : " + expectedValue + " , Actual :"+ actualValue;
			System.out.println("validation Failed "+ errorMsg);
			throw new AssertionError(errorMsg);

		}else {
			System.out.println("Validation Passed : "+ message);
		}
		return actualValue;
	}

	//validation of  TagName 
	//Validation of  getAttribute 
	//@By locator of getting the xpath of the element 
	//@String expectedTagName is what we are expecting as tagName
	//@Wait we are using explicitly wait to get he visibility of he element till i get it and the max time is 60 sec
	//@Exception  we are handling multiple exceptions here to run the code withought any inturruption
	//@Message we are sending he message of fail and pass of the validation
	public String validateTagNamee(WebElement locator,String expectedTagName ) {
		WebElement element =	explicitlyWait(locator);
		String actualTagName =	element.getTagName();
		if(actualTagName.equals(expectedTagName)) {
			System.out.println("passed");
		}else {
			System.out.println("failed");
			
		}
		return actualTagName ;
	}
	//validation of getText
	//Validation of  getAttribute 
	//@By locator of getting the xpath of the element 
	//@String expectedText is what we are expecting as text
	//@String attributeName we are sending as parameter that we what the value of the attribute 
	//@Wait we are using explicitly wait to get he visibility of he element till i get it and the max time is 60 sec
	//@Exception  we are handling multiple exceptions here to run the code withought any inturruption
	//@Message we are sending he message in parameter  to print the message of fail and pass the validation

	public String validateGetText(WebElement locator,String expectedText) {
	WebElement element =	explicitlyWait(locator);
	String actualText = element.getText();
	

		
		if(actualText.equals(expectedText)) {
			System.out.println("validation of getText  passed ");
		}else {
			System.out.println("validation of getText  failed..");
		}
		return actualText;

	}

	// findElements
	//@By locator is the xpath that which element we want to find
	//@wait we are using the explicit wait for locating the element 
	//@Return we are returning the element 
	//	@message we printing the message if it is failed or passed
	//Exception we are handling the exception by multiople try catch block and exeptions 

	
	
	//Validation of  getTitle
	//@String expectedTitle is what we are expecting as title
	//@Wait we are using explicitly wait to get the visibility of he element till i get it and the max time is 60 sec
	//@Exception  we are handling multiple exceptions here to run the code withought any inturruption
	//@Message we are  printing  the message of fail and pass the validation
	//@Tracking the error is it is failed by printStackTrace

	public String  validateGetTitle(String expextedTitle ) throws InterruptedException {
	String actualTitle =	driver.getTitle();
		if(actualTitle.equals(expextedTitle)) {
			System.out.println("title is matched... passed..");
		}else {
			System.out.println("title is not matched ..failed ..");
		}
		return actualTitle;
	}


	//Validation of  getCurrentUrl
	//@String expectedCurrentUrl is what we are expecting as title
	//@Wait we are using explicitly wait to get the visibility of he element till i get it and the max time is 60 sec
	//@Exception  we are handling multiple exceptions here to run the code withought any inturruption
	//@Message we are  printing  the message of fail and pass the validation
	//@Tracking the error is it is failed by printStackTrace
	public String validateGetCurrentUrl(String exceptedCurrentUrl) throws InterruptedException {
	String actualCurrentUrl =	driver.getCurrentUrl();
		if(actualCurrentUrl.equals(exceptedCurrentUrl)) {
			System.out.println("title is matched... passed..");
		}else {
			System.out.println("title is not matched ..failed ..");
		}
		return actualCurrentUrl;

	}

	//isDisplayed
	//@By locator for getting the xpath of the element 
	//@wait using explicit wait for visibility of the element 
	//@Exception : handling the exception by try catch block
	//@Condition : matching the if it is displayed or not 
	//@message: printig the message this displayed method is passed or not 

	public void isDisplayed(WebElement locator) throws InterruptedException {
	WebElement element =	explicitlyWait(locator);
	Boolean bl = element.isDisplayed();
		if(bl.equals("True")) {
			System.out.println("element is displayed.. pass");
		}else {
			System.out.println("element is not displayed....failed");
		}
	}

	//isDisplayed
	//@By locator for getting the xpath of the element 
	//@wait using explicit wait for visibility of the element 
	//@Exception : handling the exception by try catch block
	//@Condition : matching the if it is displayed or not 
	//@message: printig the message this displayed method is passed or not 

	public void isEnabled( WebElement locator) throws InterruptedException {
	WebElement element =	explicitlyWait(locator);
Boolean bl =	element.isEnabled();
		if(bl.equals("True")) {
			System.out.println(" the element is enabled ... passed");
		}else {
			System.out.println("the elemetn is disabled ...failed");
		}
	}

	//isSelected
	//@By locator for getting the xpath of the element 
	//@wait using explicit wait for visibility of the element 
	//@Exception : handling the exception by try catch block
	//@Condition : matching the if it is selected or not 
	//@message: printig the message that the element is selected or not and  method is passed or not 

	public void isSelected(WebElement locator) throws InterruptedException {
	WebElement element =	explicitlyWait(locator);
Boolean bl =	element.isSelected();
		if(bl.equals("True")) {
			System.out.println("the element is selected ... passed");
		}else {
			System.out.println("the element is not selected...failed");
		}
	}
//======================================================================================================================
	//JSClick
	//@By locator : finding the xpath of the locator 
	//@Wait : using the explicit wait 
	//@Exception : handling the exception by try catch 
	//@Message : printing the message if it js clicked passed or failed

	public void jsClick(WebElement locator) throws InterruptedException {
		try {
			WebElement	element =	explicitlyWait(locator);
			JavascriptExecutor jse =		(JavascriptExecutor) driver;
			jse.executeScript("arguments[0].click();", element);
		} catch (Exception e) {
			System.out.println("js click  failed");
			e.printStackTrace();
		}
	}


	//ActionsClick
	//@By locator : finding the element by the xpath 
	//@Actions : making the object of Actions class 
	//@Wait : using the explicit wait for the visiblity of the element 
	//@Exception : handling the exceptions by the try catch block
	//@Message : printing the message if js clicked is failed

	public void actionsClick(WebElement locator) throws InterruptedException {
		try {
			WebElement element =	explicitlyWait(locator);
			Actions ac =	new Actions(driver);
			ac.click(element);
		} catch (Exception e) {
			System.out.println("action click failed");
			e.printStackTrace();
		}
	}

	//parantWindow by window handling 
	//@Driver : sending the object of webdriver 
	//@Window : getting the window and storing it in a reference variable
	//@ParantWindow : switching the window to parent window 
	//@Message : printing the message if window switched passed 
	//@Exception : handling the exception by try catch block

	public void parentWindow(WebDriver driver ) {
		try {
			String parentWindow =	driver.getWindowHandle();
			driver.switchTo().window(parentWindow);	
			System.out.println("window switched to parent window");
		} catch(Exception e) {
			System.out.println("window switch failed...");
			e.printStackTrace();
		}
	}

	public void getWindowHandles(WebDriver driver, String Window) {
		try {
	Map<String, String >	 map = 	new HashMap<>();
		Set<String> windows = 	 driver.getWindowHandles();
		int i = 1 ;
		for(String window : windows) {
			map.put("Window"+i, window);
			i++;
		}
		driver.switchTo().window(map.get(Window));
		
		}catch(Exception e) {
			System.out.println("window switching failed");
			e.printStackTrace();
		}
		
	}


	//iFrame 
	//@WebDriver : providing the object of the WebDriver in the method
	// @ By locator : finding the xpath of the element in  iframe 
	//@Wait : using the explicit wait for visibility of the element 
	//@Return : returning the frameDriver its referance variable which stored the frame 
	//@Exception : handling the multiple exception using try catch block
	//@Message : printing the message if iframe switched or not 

	public WebDriver switchToframe(WebDriver driver , WebElement locator) {
		WebElement element = null ;
		WebDriver frameDriver = null ;
		try {
			element =	explicitlyWait(locator);
			frameDriver =	driver.switchTo().frame(element);
			return frameDriver;
		}catch(StaleElementReferenceException e) {
			element =	explicitlyWait(locator);
			frameDriver =	driver.switchTo().frame(element);
			return frameDriver;
		} catch(Exception e) {
			System.out.println("frame switching failed ...");
			e.printStackTrace();

		}
		return frameDriver;
	}


	/*  Switch to main frame 
	 * @WebDriver : providing the object of the ChromeDriver
	 *	@MainFrame : switching the main frame where the first frame is 
	 *	@Message : printing the message if switching is passed or failled
	 *	Tracking the error with the line 
	 */
	public WebDriver  switchToMainframe(WebDriver driver) {
		WebDriver mainFrame =null ;
		try {
			mainFrame =	driver.switchTo().defaultContent();
			System.out.println("switched to main DOM successfully..");
			return mainFrame;
		}catch(StaleElementReferenceException e) {
			mainFrame =	driver.switchTo().defaultContent();
			e.printStackTrace();

			return mainFrame;

		} catch(Exception e) {
			System.out.println("switching to main DOM is failed ..");
			e.printStackTrace();
		}
		return mainFrame;
	}


	/*Mouse Hover to one element
	 * @By Locator: finding the xpath of the element  
	 * @Wait using the explicit wait for visiblity of the element
	 * @Message : printing the message if it is failed or passed 
	 * @Exception : handling the exception by the try catch block
	 */
	public void mouseHover(WebElement locator) {
		try {
			WebElement element =		explicitlyWait(locator);
			Actions ac = new Actions(driver);
			ac.moveToElement(element);	
			System.out.println("mouse hovered successfully ..");
		}catch(StaleElementReferenceException e) {
			WebElement element =		explicitlyWait(locator);
			e.printStackTrace();
		} catch(Exception e) {
			System.out.println("mouse hoverd failed..");
			e.printStackTrace();
		}

	}

	/*Select by visible text 
	 * @By locator : sending the xpath of the element 
	 * @String : sending the text to select the matching text from the dropdown 
	 * @Wait : using the explicit wait for visibility of the element 
	 * @Message : printing the message if it is selected or not 
	 * @Tracking : the error by  line by line 
	 * @Exception : handling the exception by try catch block
	 */

	public void selectByVisibleText(WebElement locator, String text) {
		try {
			WebElement element =	explicitlyWait(locator);
			Select sl = new Select(element);
			sl.selectByVisibleText(text);	
			System.out.println("element selected successfully ..");
		} catch(Exception e ) {
			System.out.println("element selection failed ..");
			e.printStackTrace();
		}

	}

	/*Accepting the PopUp  
	 * @Alert : making the object of the alert by switching from driver
	 * @Accepting : acceptin the popup with the reference variable 
	 * @Exception; handling the exception with try catch block
	 * @Track: tracking the error line by line 
	 * @Message : printing the message if it is accepting or not
	 */
	public void acceptPopUp() {
		try {

			Alert al = driver.switchTo().alert();
			al.accept();
			System.out.println("pop up accepted successfully ..");
		} catch(Exception e) {
			System.out.println("pop up acception failed ");
			e.printStackTrace();
		}

	}

	/*Dissmising the PopUp  
	 * @Alert : making the object of the alert by switching from driver
	 * @Dissmissing  : the popup with the reference variable 
	 * @Exception; handling the exception with try catch block
	 * @Track: tracking the error line by line 
	 * @Message : printing the message if it is Dissmissed  or not
	 */
	public void dismissPopUp() {
		try {
			Alert al =	driver.switchTo().alert();
			al.dismiss();
			System.out.println("pop up dissmissed successfully ");
		} catch(Exception e) {
			System.out.println("pop dissmisle failed ");
			e.printStackTrace();
		}
	}
	/*Explicitly wait 
	 * @By locator : sending the xpath of the element to tell that we are using wait for the element 
	 * @Duration : giving the wait of 60 seconds 
	 * @ Condition : condition is to wait untill the element is located 
	 * @Return : returning the WebElement of the wait 
	 * @Exception : handling the exception by try catch 
	 * @Tracking : tracking the error by using try catch 
	 */
	public WebElement  explicitlyWait(WebElement locator) {
		WebElement  element = null;
		try {
			WebDriverWait wait =new  WebDriverWait(driver, Duration.ofSeconds(60));
			element =	wait.until(ExpectedConditions.visibilityOf(locator));
			return element ;
		} catch (Exception e) {

			e.printStackTrace();
			return element ;
		}

	}

	
	
}
