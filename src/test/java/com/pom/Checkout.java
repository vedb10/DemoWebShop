package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checkout extends BaseClass {
	
	@FindBy(xpath = "//input[@value = 'Continue']")
	WebElement finCntn;
	
	@FindBy(xpath = "(//input[@value = 'Continue'])[1]")
	WebElement cntn1;
	
	@FindBy(xpath = "(//input[@value = 'Continue'])[2]")
	WebElement cntn2;
	
	@FindBy(xpath = "(//input[@value = 'Continue'])[3]")
	WebElement cntn3;
	
	@FindBy(xpath = "(//input[@value = 'Continue'])[4]")
	WebElement cntn4;
	
	@FindBy(xpath = "(//input[@value = 'Continue'])[5]")
	WebElement cntn5;
	
	@FindBy(xpath = "//input[@value = 'Confirm']")
	WebElement cchkout;
	
	
	public void clickContinue() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.elementToBeClickable(cntn1));
		cntn1.click();
		wait.until(ExpectedConditions.elementToBeClickable(cntn2));
		cntn2.click();
		wait.until(ExpectedConditions.elementToBeClickable(cntn3));
		cntn3.click();
		wait.until(ExpectedConditions.elementToBeClickable(cntn4));
		cntn4.click();
		wait.until(ExpectedConditions.elementToBeClickable(cntn5));
		cntn5.click();
		wait.until(ExpectedConditions.elementToBeClickable(cchkout));
		cchkout.click();
		wait.until(ExpectedConditions.elementToBeClickable(finCntn));
		finCntn.click();
	}
	

}
