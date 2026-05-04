package com.selenium;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class FindAllLinks {

	public class FindElementsRealExample {

		 @Test
		    public void findAllLinks() {

		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		        // Open website
		        driver.get("https://example.com");

		        // Find all links
		        List<WebElement> links = driver.findElements(By.tagName("a"));

		        // Print total links
		        System.out.println("Total links: " + links.size());
		        System.out.println("-------------");

		        // Loop through each link
		        for (WebElement link : links) {

		            String text = link.getText();
		            String url = link.getAttribute("href");

		            System.out.println("Text: " + text);
		            System.out.println("URL: " + url);
		            System.out.println("-------------");
		        }

		        driver.quit();
		    }
	}
}
