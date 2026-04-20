package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import browser.BrowserImplementation;

public class DynamicElementsTest {

	BrowserImplementation browserImplementation;
	WebDriver driver;

	@BeforeTest
	public void setUp() {
		browserImplementation = new BrowserImplementation();
		driver = browserImplementation.launchBrowser();
	}
	@Test(priority = 0)
	public void testDynamicId() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Dynamic ID']")).click();
		WebElement dynamicId = driver.findElement(By.cssSelector(".btn.btn-primary"));

		driver.navigate().back();
		Thread.sleep(2000);
	}

	@Test(priority = 1)
	public void testClassAttribute() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Class Attribute']")).click();
		WebElement dynamicClass = driver.findElement(By.xpath("//button[contains(@class, 'btn-primary')]"));
		dynamicClass.click();
		Alert btnAlert = driver.switchTo().alert();
		String alertText = btnAlert.getText();
		System.out.println(alertText);
		btnAlert.accept();
		driver.navigate().back();
		Thread.sleep(2000);
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
