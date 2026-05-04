package com.selenium;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.WebDriver;

public class SeleniumDemo {

	public static void main(String[] args) {
		
//		ChromeDriver driver = new ChromeDriver();
		
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\hp5cd\\eclipse-workspace\\Selenium-project\\chromedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.selenium.dev/about");
		driver.close();
	}

}
