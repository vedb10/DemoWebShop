package com.CaseStudy1Test;

import org.testng.annotations.Test;

import com.CaseStudy.UrbanCompany1.Haircut;
import com.CaseStudy1.SofaCleaning;
import com.generic.DriverUtils;

public class TestCls {
	
	@Test
	public void haircut() throws InterruptedException {
//		SofaCleaning sf = new SofaCleaning();
		Haircut hc = new Haircut();
		DriverUtils.getDriver().get("https://www.urbancompany.com/mumbai");
		Thread.sleep(5000);
		hc.scrollDown();
		Thread.sleep(5000);
		hc.clickHaircut();
		Thread.sleep(5000);
		hc.closePopup();
		Thread.sleep(5000);
		hc.scrollToPackage();
		hc.clickAdd();
		Thread.sleep(30000);
//		hc.selectSlot();
		
		
	}

}
