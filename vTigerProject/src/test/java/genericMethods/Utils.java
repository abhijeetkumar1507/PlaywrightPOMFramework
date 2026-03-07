package genericMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Utils {

	protected WebDriver driver;

	public Utils(WebDriver driver) {
		this.driver = driver;

	}

	protected WebElement searchElement(By locator) {

		try {
			driver.findElement(locator);
		} catch (Exception e) {
			System.out.println("element did not found");

		}
		return driver.findElement(locator);
	}

	protected void sendKeys(By locator, String text) {
		try {
			WebElement element = searchElement(locator);
			Thread.sleep(3000);
			element.clear();
			element.sendKeys(text);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	protected void click(By locator) throws InterruptedException {
		try {
			WebElement element = searchElement(locator);
			Thread.sleep(3000);
			element.click();
		} catch (Exception e) {
			System.out.println(e);

		}
	}

	protected void getText(By locator) {
		try {
			WebElement element = searchElement(locator);
			String text = element.getText();
			System.out.println(text);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
