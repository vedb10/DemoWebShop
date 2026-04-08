package com.CaseStudy1;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.generic.DriverUtils;
import com.pom.BaseClass;


public class Haircut1 extends BaseClass {
	

	


	@FindBy(css = "#homescreenContent_13 > div > div > div > div > div > div > div > div.css-1dbjc4n.r-1777fci > div.css-1dbjc4n.r-150rngu.r-18u37iz.r-16y2uox.r-1wbh5a2.r-bztko3.r-lltvgl.r-buy8e9.r-2eszeu.r-1sncvnh > div > div:nth-child(4) > div.css-1dbjc4n.r-6koalj.r-18u37iz.r-kmdj9i > div > div > div.css-1dbjc4n.r-1xc7w19.r-1xfd6ze.r-1phboty.r-1yadl64.r-1q94agv.r-1nflyc.r-1udh08x.r-1i6wzkk.r-kmdj9i > div > img")
	WebElement haircutPage;
	
	@FindBy(xpath = "//div[@aria-label = 'Close Button']")
	WebElement closeBtn;
	
	@FindBy(xpath = "//p[contains(text(),'Summer refresh package')]")
	WebElement cutPackage;
	
	@FindBy(xpath = "(//div[@aria-label = 'Add'])[1]")
	WebElement addBtn;
	
	@FindBy(xpath = "/html/body/main/section/div[2]/div[1]/div/div/div/div/div[3]/div/div/div/div[2]/div/div[2]/div/div/div/div[1]/div/div/div/div/div/div[3]/div/div/div[1]/div[1]/div[2]/div/div/div/div[2]/div[3]/div[1]")
	WebElement plusBtn;
	
	@FindBy(className = "css-18t94o4 css-1dbjc4n r-1awozwy r-5qlx7g r-1vznrp2 r-1loqt21 r-zx9znk r-1777fci r-1udh08x r-1otgn73 r-19tjxh9")
	WebElement minusBtn;
	
	@FindBy(xpath = "//p[contains(text(),'View Cart')]")
	WebElement viewCart;
	
	/*
	@FindBy(xpath = "//p[contains(text(),'Select an address')]")
	WebElement selectAddressBtn;
	
	@FindBy(xpath = "//p[contains(text(),'Use current location')]")
	WebElement currentLoc;
	*/
	
	@FindBy(xpath = "(//p[@class='css-901oao css-cens5h r-jwli3a r-144iecu r-1b43r93 r-1kfrs79 r-rjixqe r-13wfysu r-3twk1y'])")
	WebElement buttonViewCart2;
	
	@FindBy(xpath = "(//p[@class='css-901oao css-cens5h r-1qimiim r-1loqt21 r-144iecu r-1b43r93 r-1kfrs79 r-rjixqe r-fdjqy7 r-13wfysu r-3twk1y'])")
	WebElement buttonViewBreakUp;
	
	@FindBy(css = "#packageSelectionRow > div > div > div > div:nth-child(1) > div > div > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(5) > div.css-1dbjc4n.r-1niwhzg.r-1ok911v.r-ndvcnb.r-wh77r2.r-n3tof8.r-gxnn5r.r-1xfd6ze.r-15t7ei.r-fnigne.r-1phboty.r-1pt6hil.r-13yce4e.r-rs99b7.r-nsbfu8.r-1i6wzkk.r-13qz1uu > div:nth-child(2) > div > div > div > div.css-1dbjc4n.r-1awozwy.r-18u37iz.r-1pi2tsx.r-1777fci.r-13qz1uu")
	WebElement buttonSelectTimeDate;
	@FindBy(css = "#contain-scroll > div > div > div > div > div.css-1dbjc4n.r-14lw9ot.r-1867qdf.r-16y2uox.r-1udh08x > div > div > div.css-1dbjc4n.r-14lw9ot.r-1pi2tsx.r-pm9dpa.r-1xnpdrn.r-1mdbw0j.r-gy4na3.r-9aemit.r-wk8lta.r-13qz1uu > div > div.css-1dbjc4n.r-16y2uox > div:nth-child(10) > div > div > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(3) > div.css-1dbjc4n.r-14lw9ot.r-1ok911v.r-qklmqi.r-wh77r2.r-n3tof8.r-1ljd8xs.r-1xfd6ze.r-15t7ei.r-13l2t4g.r-1phboty.r-1pt6hil.r-5kkj8d.r-rs99b7.r-nsbfu8.r-1i6wzkk.r-13qz1uu > div:nth-child(3) > div.css-1dbjc4n.r-150rngu.r-18u37iz.r-16y2uox.r-1wbh5a2.r-lltvgl.r-buy8e9.r-2eszeu.r-1sncvnh > div > div:nth-child(3) > div > div > div.css-1dbjc4n.r-1awozwy.r-13awgt0.r-eqz5dr.r-1777fci.r-13qz1uu > p.css-901oao.r-1qimiim.r-12qh9nz.r-1b43r93.r-b88u0q.r-rjixqe.r-13wfysu.r-3twk1y")
	WebElement buttonDate;
	@FindBy(css = "#contain-scroll > div > div > div > div > div.css-1dbjc4n.r-14lw9ot.r-1867qdf.r-16y2uox.r-1udh08x > div > div > div.css-1dbjc4n.r-14lw9ot.r-1pi2tsx.r-pm9dpa.r-1xnpdrn.r-1mdbw0j.r-gy4na3.r-9aemit.r-wk8lta.r-13qz1uu > div > div.css-1dbjc4n.r-16y2uox > div:nth-child(10) > div > div > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(3) > div.css-1dbjc4n.r-14lw9ot.r-1ok911v.r-qklmqi.r-wh77r2.r-n3tof8.r-1ljd8xs.r-1xfd6ze.r-15t7ei.r-13l2t4g.r-1phboty.r-1pt6hil.r-5kkj8d.r-rs99b7.r-nsbfu8.r-1i6wzkk.r-13qz1uu > div:nth-child(10) > div.css-1dbjc4n.r-18u37iz.r-1w6e6rj > div:nth-child(2) > div > div > div.css-1dbjc4n.r-1awozwy.r-14lw9ot.r-1yav64w.r-1xfd6ze.r-1phboty.r-rs99b7.r-1loqt21.r-h3s6tt.r-1777fci.r-1udh08x.r-1otgn73.r-1i6wzkk.r-lrvibr.r-13qz1uu > p")
	WebElement buttonSlot;
	@FindBy(xpath = "(//p[@class='css-901oao css-cens5h r-jwli3a r-144iecu r-1b43r93 r-1kfrs79 r-rjixqe r-13wfysu r-3twk1y'])[3]")
	WebElement buttonProceedtoCheckout;
	
	@FindBy(css = "#packageSelectionRow > div > div > div > div:nth-child(1) > div > div > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(7) > div.css-1dbjc4n.r-1niwhzg.r-1ok911v.r-ndvcnb.r-wh77r2.r-n3tof8.r-gxnn5r.r-1xfd6ze.r-15t7ei.r-fnigne.r-1phboty.r-1pt6hil.r-13yce4e.r-rs99b7.r-nsbfu8.r-1i6wzkk.r-13qz1uu > div:nth-child(2) > div > div > div > div.css-1dbjc4n.r-1awozwy.r-18u37iz.r-1pi2tsx.r-1777fci.r-13qz1uu > p")
	WebElement buttonPay1;
	
	@FindBy(css = "#alignment_BODY_ROW > div > div > div:nth-child(15) > div > div > div > div.css-1dbjc4n.r-1iusvr4.r-16y2uox.r-1wbh5a2.r-1777fci.r-1kb76zh.r-fdjqy7 > p")
	//@FindBy(className = "Add a card")
	WebElement buttonUPI;
	
	@FindBy(xpath = "(//input[@placeholder='Your UPI ID'])")
	WebElement buttonUpiId;
	@FindBy(xpath = "(//input[@class='css-11aywtz r-1iusvr4 r-16y2uox r-1wbh5a2 r-1ej5qbt r-z80fyv r-13qz1uu'])")
	WebElement txtUpiId;
	@FindBy(css = "#contain-scroll > div > div > div > div > div.css-1dbjc4n.r-14lw9ot.r-1867qdf.r-16y2uox.r-1udh08x > div > div > div.css-1dbjc4n.r-14lw9ot.r-1pi2tsx.r-pm9dpa.r-1xnpdrn.r-1mdbw0j.r-gy4na3.r-9aemit.r-m611by.r-13qz1uu > div > div.css-1dbjc4n.r-1niwhzg.r-wh77r2.r-1phboty.r-5kkj8d.r-1yadl64.r-1p0dtai.r-hqy403.r-1d2f490.r-zchlnj.r-13qz1uu.r-mhe3cw > div > div > div > div > div.css-1dbjc4n.r-1iusvr4.r-18u37iz.r-16y2uox.r-1wbh5a2 > div > div > div.css-1dbjc4n.r-1awozwy.r-18u37iz.r-1pi2tsx.r-1777fci.r-13qz1uu > p")
	WebElement buttonProceed;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//Utilization
	WebDriverWait wait = new WebDriverWait(DriverUtils.getDriver(), 10);
	public void scrollDown() throws InterruptedException {
		JavascriptExecutor j=(JavascriptExecutor)DriverUtils.getDriver();
		String script = "window.scrollBy(0, 1400)";
		j.executeScript(script);
		
	}
	
	public void clickHaircut() {
		haircutPage.click();
	}
	
	public void closePopup() {
		wait.until(ExpectedConditions.elementToBeClickable(closeBtn));
		closeBtn.click();
	}
	
	public void scrollToPackage() throws InterruptedException {
		JavascriptExecutor j=(JavascriptExecutor)DriverUtils.getDriver();
		String script = "window.scrollBy(0, 500)";
		j.executeScript(script);
		
	}
	
	public void scrollUp() throws InterruptedException {
		JavascriptExecutor j=(JavascriptExecutor)DriverUtils.getDriver();
		String script = "window.scrollBy(0, -1900)";
		j.executeScript(script);
		
	}
	
	public void clickAdd() {
		addBtn.click();
		wait.until(ExpectedConditions.elementToBeClickable(viewCart));
		viewCart.click();
		
	}
	
	public void buttonViewCart2()
	{
		buttonViewCart2.click();
	}
	
	/*
	public void address() {
		selectAddressBtn.click();
//		DriverUtils.getDriver().switchTo().frame(0);
		currentLoc.click();
		
		
	}
	*/

	public void buttonViewBreakUp()
	{
		buttonViewBreakUp.click();
	}
	public void buttonSelectTimeDate()
	{
		buttonSelectTimeDate.click();
	}
	public void buttonDate()
	{
		buttonDate.click();
	}
	public void buttonSlot()
	{
		buttonSlot.click();
	}
	public void buttonProceedtoCheckout()
	{
		buttonProceedtoCheckout.click();
	}
	public void buttonPay1()
	{
		buttonPay1.click();
	}
	
	public void buttonUPI()
	{
		buttonUPI.click();
	}
	public void buttonUpiId()
	{
		buttonUpiId.click();
	}
	public void txtUpiId(String str)
	{
		txtUpiId.sendKeys(str);
	}
	public void buttonProceed()
	{
		buttonProceed.click();
	}
	
	
	
}
