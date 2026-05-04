package com.locator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TagNameFormTest {
	
	 WebDriver driver;

	    @BeforeMethod
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        // Sample demo site
	        driver.get("https://the-internet.herokuapp.com/login");
	    }

	    @Test
	    public void testTagNameForm() {

	        // Find all input fields
	        List<WebElement> inputs = driver.findElements(By.tagName("input"));

	        // Enter username and password
	        inputs.get(0).sendKeys("tomsmith");
	        inputs.get(1).sendKeys("SuperSecretPassword!");

	        // Find button using tagName and click
	        WebElement button = driver.findElement(By.tagName("button"));
	        button.click();

	        // Print success message
	        System.out.println("Login attempted using tagName locator");
	    }

	    @AfterTest
	    public void tearDown() {
	        driver.quit();
	    }

}
