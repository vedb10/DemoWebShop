package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Register {
	
	@FindBy(id = "gender-male")
	WebElement gndrM;
	
	@FindBy(name = "FirstName")
	WebElement fName;
	
	@FindBy(name = "LastName")
	WebElement lName;
	
	@FindBy(name = "Email")
	WebElement email;
	
	@FindBy(name = "Password")
	WebElement pass;
	
	@FindBy(name = "ConfirmPassword")
	WebElement conPass;
	
	
	
	public Register(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	public void clickGender() {
		gndrM.click();
	}
	
	public void setFname(String str) {
		fName.sendKeys(str);
	}
	
	public void setLname(String str) {
		lName.sendKeys(str);
	}
	
	public void setEmail(String str) {
		email.sendKeys(str);
	}
	
	public void setPass(String str) {
		pass.sendKeys(str);
	}
	
	public void setConPass(String str) {
		conPass.sendKeys(str);
	}

}
