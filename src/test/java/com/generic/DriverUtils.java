package com.generic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverUtils {
	static WebDriver driver;
	
	public static void createDriver() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Ved Bhosle\\eclipse-workspace\\Testing\\Testing\\src\\test\\resources\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	public static WebDriver getDriver() {
		if (driver == null) {
			createDriver();
			
		}
		return driver;
	}
}
