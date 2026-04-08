package com.CaseStudy1;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.generic.DriverUtils;
import com.pom.BaseClass;

public class SofaCleaning extends BaseClass{
	@FindBy(xpath = "//p[text()='Cushions (set of 5)']")
	WebElement sofaCard;
	
	@FindBy(linkText = "Sofa cleaning")
	WebElement sofaCleaning;
	
	@FindBy(xpath = "//div[@aria-label='Close Button']")
	WebElement closeBtn;
	
	@FindBy(xpath = "//div[@aria-label='Add']")
	WebElement add;
	
	
	
	public void scrollDown() {
		JavascriptExecutor j = (JavascriptExecutor)DriverUtils.getDriver();
		String scrolldown = "window.scrollBy(0, 900)";
		j.executeScript(scrolldown);
		
	}

	public void clickSofaCleaning() {
		sofaCleaning.click();
	}
	
	
	public void closeButton() {
		String parent_handle= DriverUtils.getDriver().getWindowHandle();
		System.out.println(parent_handle);
		Set<String> handles = DriverUtils.getDriver().getWindowHandles();
		System.out.println(handles);
		for(String handle1:handles)
		    if(!parent_handle.equals(handle1))
		    {
		    	DriverUtils.getDriver().switchTo().window(handle1);
		        break;}

		closeBtn.click();
	}
	
	public void sofaCardOpen() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(DriverUtils.getDriver(), 10);
	    wait.until(ExpectedConditions.elementToBeClickable(sofaCard));
	    sofaCard.click();
	    Thread.sleep(10000);
	    Actions a = new Actions(DriverUtils.getDriver());
	    String parent_handle= DriverUtils.getDriver().getWindowHandle();
		System.out.println(parent_handle);
		Set<String> handles = DriverUtils.getDriver().getWindowHandles();
		System.out.println(handles);
		for(String handle1:handles)
		    if(!parent_handle.equals(handle1))
		    {
		    	DriverUtils.getDriver().switchTo().window(handle1);
		    	add.click();
		        break;
		        }
	    
	}
			
			
		
	
	
	
	
}
