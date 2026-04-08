package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass  {

		
	@FindBy(name="Email")
	WebElement textEmail;
	
	@FindBy(name="Password")
	WebElement textPassword;
	
	@FindBy(xpath="//input[@value='Log in']")
	WebElement loginBtn;
	
	@FindBy(className = "validation-summary-errors")
	WebElement errorMessage;
	

	
	public void enterEmail(String str)
	{
		textEmail.sendKeys(str);
	}
	public void enterPassword(String str)
	{
		textPassword.sendKeys(str);
	}
	public void loginBtn()
	{
		loginBtn.click();
	}
	
	public boolean isErrorMessageDisplayed() {
	    try {
	        return errorMessage.isDisplayed();
	    } catch (Exception e) {
	        return false; 
	    }
	}
	
	
	
		
		


}
