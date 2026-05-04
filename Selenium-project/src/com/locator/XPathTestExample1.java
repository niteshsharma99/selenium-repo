package com.locator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class XPathTestExample1 {
	
	@Test
	public void testFacebookSign() {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Open the FaceBook.com
		driver.get("https://www.facebook.com");

		// Verify Page Tittle
		String pageTitle = driver.getTitle();
		Assert.assertEquals(pageTitle,
				"Facebook");
		
//		Create New Account
		driver.findElement(By.xpath("//a[@aria-label='Create new account']")).click();		
//      driver.findElement(By.cssSelector("a[aria-label='Create new account']")).click();
//		try {
//					Thread.sleep(3000);
//				} catch (InterruptedException e) {
//					e.printStackTrace();
//				}
//		Enter First Name		
		//driver.findElement(By.xpath("//input[@id='_R_1cl2p4jikacppb6amH1_']")).sendKeys("Nitesh");
		 
		List<WebElement> textFields = driver.findElements(By.xpath("//input[@type='text']"));
		 textFields.get(0).sendKeys("Nitesh");
//		try {
//			Thread.sleep(4000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//		Enter SurName/LastName
		textFields.get(1).sendKeys("Sharma");
		
//		try {
//			Thread.sleep(4000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
		
		WebElement day = driver.findElement(By.xpath("//div[@aria-label='Select day']"));
		day.sendKeys("5");
		day.sendKeys(Keys.ENTER);
		
		WebElement month = driver.findElement(By.xpath("//div[@aria-label='Select month']"));
		month.sendKeys("Apr");
		month.sendKeys(Keys.ENTER);

		WebElement year = driver.findElement(By.xpath("//div[@aria-label='Select year']"));
		year.sendKeys("1999");
		year.sendKeys(Keys.ENTER);
		
//		try {
//			Thread.sleep(4000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
		
//		Select the Gender
		WebElement genderDropdown = driver.findElement(
			    By.xpath("//span[text()='Select your gender']/ancestor::div[@role='combobox']")
			);
		genderDropdown.sendKeys("Male");
		genderDropdown.sendKeys(Keys.ENTER);
			
//		try {
//			Thread.sleep(4000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//		Enter Mobile Number or Email Address
		driver.findElement(By.xpath("//input[@id='_R_6ad8p4jikacppb6amH1_']")).sendKeys("9784839299");
//		try {
//			Thread.sleep(4000);
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//		Enter Password
		driver.findElement(By.cssSelector("input[type='password']"))
	      .sendKeys("Test@1234");
		
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}


//		Submit the details
		driver.findElement(By.xpath("//span[contains(text(),'Submit')]")).click();
		
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
//		// Verify the Profile Title
//		Assert.assertEquals(driver.getTitle(), "Welcome to Facebook");
		
		driver.quit();
	}

}
