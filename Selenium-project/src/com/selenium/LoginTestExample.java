package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTestExample {
	
	WebDriver driver;

    // Setup - runs before each test
    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    // Test Case
    @Test
    public void loginTest() {

        // Open website
        driver.get("https://www.saucedemo.com/");

        // Find elements and perform actions
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        
        
 		try {
 			Thread.sleep(4000);
 		} catch (InterruptedException e) {
 			e.printStackTrace();
 		} 
        
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        
        
 		try {
 			Thread.sleep(4000);
 		} catch (InterruptedException e) {
 			e.printStackTrace();
 		}
 		
        driver.findElement(By.id("login-button")).click();
    }

    // Tear down - runs after each test
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}
