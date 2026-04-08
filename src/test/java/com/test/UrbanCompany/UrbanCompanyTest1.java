package com.test.UrbanCompany;


import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import com.CaseStudy.UrbanCompany1.Haircut1;
import com.CaseStudy.UrbanCompany1.LoginPage;
import com.CaseStudy.UrbanCompany1.ACServicePage;
import com.generic.DriverUtils;

public class UrbanCompanyTest1
{
	
	@Test(priority = 0, enabled = true)
	public void VerifyLogin() throws InterruptedException
	{
		LoginPage lp = new LoginPage();
		DriverUtils.getDriver().get("https://www.urbancompany.com/chennai");
		Thread.sleep(5000);
		lp.buttonLogin();
		Thread.sleep(2000);
		DriverUtils.getDriver().getWindowHandles().forEach(tab->{
			DriverUtils.getDriver().switchTo().window(tab);
		});
		lp.buttonMobileNumber();
		Thread.sleep(2000);
		lp.enterMobileNumber("9920380149");
		Thread.sleep(2000);
		lp.buttonCheckBox();
		Thread.sleep(20000);
		lp.buttonProceed();
		Thread.sleep(30000);

	}
	
	
	
	@Test(priority = 1, dependsOnMethods = "VerifyLogin")
	public void VerifyACService() throws InterruptedException
	{
		ACServicePage ac = new ACServicePage();
		Thread.sleep(2000);
		
		JavascriptExecutor j = (JavascriptExecutor)DriverUtils.getDriver();
		String scrolldown = "window.scrollBy(0, 1800)";
		j.executeScript(scrolldown);
		Thread.sleep(3000);
		
		ac.clickAcServiceButton();
		Thread.sleep(8000);
		
		JavascriptExecutor j1 = (JavascriptExecutor)DriverUtils.getDriver();
		String scrolldown1 = "window.scrollBy(0, 1000)";
		j1.executeScript(scrolldown1);
		Thread.sleep(3000);
		
		String currentUrl = DriverUtils.getDriver().getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        
	    ac.buttonViewDetails();
	    Thread.sleep(3000);	
		
	    DriverUtils.getDriver().getWindowHandles().forEach(tab->{
	    DriverUtils.getDriver().switchTo().window(tab);
			
		});
	    
	    String currentUr2 = DriverUtils.getDriver().getCurrentUrl();
        System.out.println("Current URL: " + currentUr2);  
        
		ac.buttonAdd();
		Thread.sleep(2000);
		
		ac.buttonDone();
		Thread.sleep(3000);
		
		ac.buttonViewCart1();
		Thread.sleep(2000);
		
		ac.buttonViewCart2();
		Thread.sleep(3000);
		
		ac.buttonAddExtra();
		Thread.sleep(3000);
		
		ac.buttonViewBreakUp();
		Thread.sleep(3000);
		
		ac.buttonSelectTimeDate();
		Thread.sleep(7000);
		
		DriverUtils.getDriver().getWindowHandles().forEach(tab->{
		DriverUtils.getDriver().switchTo().window(tab);
			
		});
		
		ac.buttonDate();
		Thread.sleep(6000);
		
		ac.buttonSlot();
		Thread.sleep(6000);
		
		
		ac.buttonProceedtoCheckout();
		Thread.sleep(3000);
		
		
		ac.buttonPay1();
		Thread.sleep(5000);
		
		DriverUtils.getDriver().getWindowHandles().forEach(tab->{

				DriverUtils.getDriver().switchTo().window(tab);
	
		});
		
		ac.buttonAddaCard();
		Thread.sleep(3000);
		
		DriverUtils.getDriver().getWindowHandles().forEach(tab->{
				DriverUtils.getDriver().switchTo().window(tab);
			
		});
		
		ac.buttonCardNumber();
		Thread.sleep(3000);
		
		ac.txtCardNumber("1234123412341234");
		Thread.sleep(3000);
		
		ac.buttonCardNumberDate();
		Thread.sleep(3000);
		
		ac.txtCardNumberDate("1027");
		Thread.sleep(3000);
		
		ac.buttonCardNumberCvv();
		Thread.sleep(3000);
		
		ac.txtCardNumberCvv("931");
		Thread.sleep(3000);		
		
		DriverUtils.getDriver().navigate().to("https://www.urbancompany.com/chennai");
		Thread.sleep(5000);
	    	
	}
	
	
	@Test(priority = 2, dependsOnMethods = "VerifyACService")
	public void haircut() throws InterruptedException 
	{
		Haircut1 hc = new Haircut1();
		Thread.sleep(2000);
		
		hc.scrollDown();
		Thread.sleep(5000);
		
		hc.clickHaircut();
		Thread.sleep(8000);
		
		hc.scrollUp();
		Thread.sleep(7000);

		hc.clickAdd();
		Thread.sleep(5000);

		
		hc.buttonViewCart2();
		Thread.sleep(3000);
		
		hc.buttonViewBreakUp();
		Thread.sleep(3000);
		
		hc.buttonSelectTimeDate();
		Thread.sleep(3000);
		
		DriverUtils.getDriver().getWindowHandles().forEach(tab->{
			try {
				DriverUtils.getDriver().switchTo().window(tab);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
		
		hc.buttonDate();
		Thread.sleep(6000);
		
		hc.buttonSlot();
		Thread.sleep(6000);
		
		hc.buttonProceedtoCheckout();
		Thread.sleep(4000);
		
		hc.buttonPay1();
		Thread.sleep(5000);
		
		DriverUtils.getDriver().getWindowHandles().forEach(tab->{
			try {
				DriverUtils.getDriver().switchTo().window(tab);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
		
		hc.buttonUPI();
		Thread.sleep(3000);
		
		DriverUtils.getDriver().getWindowHandles().forEach(tab->{
			try {
				DriverUtils.getDriver().switchTo().window(tab);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
		
		hc.buttonUpiId();
		Thread.sleep(3000);
		
		hc.txtUpiId("RandomName@okaxis");
		Thread.sleep(3000);
		
		hc.buttonProceed();
		Thread.sleep(8000);
		
		
	}
	
}












