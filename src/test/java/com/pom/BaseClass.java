package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.generic.DriverUtils;

public class BaseClass {
	WebDriver driver;
	
	public BaseClass() {
		driver = DriverUtils.getDriver();
		PageFactory.initElements(driver, this);
	}
}
