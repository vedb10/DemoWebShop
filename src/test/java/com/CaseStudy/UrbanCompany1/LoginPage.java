package com.CaseStudy.UrbanCompany1;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage
{
	
	
	
	//Decleration 
	@FindBy(xpath = "//p[@class='css-901oao css-cens5h r-1qimiim r-1b43r93 r-rjixqe r-13wfysu r-3twk1y']")
	WebElement buttonLogin; 
	@FindBy(xpath = "//input[@placeholder='Enter mobile number']")
	WebElement buttonMobileNumber;
	@FindBy(xpath = "//input[@class='css-11aywtz r-13awgt0 r-1ej5qbt r-1b43r93 r-16dba41 r-z80fyv r-rjixqe r-mk0yit r-rjfia r-fdjqy7']")
	WebElement txtMobileNumber;
	@FindBy(xpath = "//div[@class='css-1dbjc4n r-1awozwy r-1472mwg r-1777fci r-lrsllp']")
	WebElement buttonCheckBox;
	@FindBy(xpath = "//div[@class='css-1dbjc4n r-1awozwy r-18u37iz r-1pi2tsx r-1777fci r-13qz1uu']")
	WebElement buttonProceed;
	@FindBy(xpath = "//div[@aria-label='Sign up']")
	WebElement buttonSignUp;
	

    
	//Utilization
	public void buttonLogin()
	{
		buttonLogin.click();
	}
	public void buttonMobileNumber()
	{
		buttonMobileNumber.click();
	}
	public void enterMobileNumber(String str)
	{
		txtMobileNumber.sendKeys(str);
	}
	public void buttonCheckBox()
	{
		buttonCheckBox.click();
	}
	public void buttonProceed()
	{
		buttonProceed.click();
	}
	public void buttonSignUp()
	{
		buttonSignUp.click();
	}
	
}
























































/*
@FindBy(xpath = "//div[@class='css-1dbjc4n r-1habvwh r-13awgt0 r-eqz5dr r-h3s6tt r-1777fci r-23eiwj']")
WebElement buttonMobileNumber;
@FindBy(name = "css-11aywtz r-13awgt0 r-1ej5qbt r-1b43r93 r-16dba41 r-z80fyv r-rjixqe r-mk0yit r-rjfia r-fdjqy7")
WebElement txtMobileNumber;

@FindBy(xpath = "(//div[@tabindex='-1'])[178]")
WebElement buttonMobileNumber;
*/


//@FindBy(xpath = "(//div[@tabindex='-1'])[182]")
//WebElement buttonMobileNumberfield;