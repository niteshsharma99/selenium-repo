package com.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;

public class ReddifSignInTest {
	
	@Test
	public void testReddifSignIn() {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Open the Reddif.com
		driver.get("https://www.rediff.com/");

		// Verify Page Tittle
		String pageTitle = driver.getTitle();
		Assert.assertEquals(pageTitle,
				"Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
		
		// Click Sign-in Button
		//link text means the visible text of a hyperlink (<a> tag) that users see on the webpage.
//		WebElement singInLink = driver.findElement(By.linkText("Sign in"));
//		singInLink.click();
		
		WebElement singInLink = driver.findElement(By.partialLinkText("Sign"));
		singInLink.click();
		
		
		// Verify Sign-in Page Tittle
		Assert.assertEquals(driver.getTitle(), "Rediffmail - Free Email for Login with Secure Access");
		
		// Insert userName & Password
		WebElement username = driver.findElement(By.id("login1"));
		WebElement password = driver.findElement(By.name("passwd"));
		username.sendKeys("nitesh99@reddif.com");
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		password.sendKeys("test@1223");
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		// Click submit button
		WebElement goBtn = driver.findElement(By.name("proceed"));
		goBtn.click();
		
		// Verify the Profile Tittle
//		Assert.assertEquals(driver.getTitle(), "Welcome to Reddif Mail");
		
		driver.quit();
	}
}
