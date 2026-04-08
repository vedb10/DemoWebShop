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

public class Haircut extends BaseClass {
	
	@FindBy(linkText = "Haircut for men")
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
	
	@FindBy(xpath = "//p[contains(text(),'Select an address')]")
	WebElement selectAddressBtn;
	
	@FindBy(xpath = "//p[contains(text(),'Use current location')]")
	WebElement currentLoc;
	
	@FindBy(xpath = "//p[contains(text(),'Select time & date')]")
	WebElement slot;
	
	@FindBy(xpath = "//div[@aria-label='Friday 26 April button']")
	WebElement lastSlotDate;
	
	@FindBy(css = "#contain-scroll > div > div > div > div > div.css-1dbjc4n.r-14lw9ot.r-1867qdf.r-16y2uox.r-1udh08x > div > div > div.css-1dbjc4n.r-14lw9ot.r-pm9dpa.r-1xnpdrn.r-1mdbw0j.r-gy4na3.r-9aemit.r-wk8lta.r-13qz1uu > div > div.css-1dbjc4n.r-16y2uox > div:nth-child(10) > div > div > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(3) > div.css-1dbjc4n.r-14lw9ot.r-1ok911v.r-qklmqi.r-wh77r2.r-n3tof8.r-1ljd8xs.r-1xfd6ze.r-15t7ei.r-13l2t4g.r-1phboty.r-1pt6hil.r-5kkj8d.r-rs99b7.r-nsbfu8.r-1i6wzkk.r-13qz1uu > div:nth-child(7) > div.css-1dbjc4n.r-18u37iz.r-1w6e6rj > div.css-1dbjc4n.r-11wrixw.r-1mnahxq > div > div > div.css-1dbjc4n.r-1awozwy.r-1vj9u4n.r-eu75d2.r-1xfd6ze.r-1phboty.r-rs99b7.r-1loqt21.r-h3s6tt.r-1777fci.r-1udh08x.r-1otgn73.r-1i6wzkk.r-lrvibr.r-13qz1uu > p")
	WebElement lastSlotTime;
	
	@FindBy(xpath = "//div[@aria-label = 'Proceed to checkout']")
	WebElement proceedChkOut;
	
	WebDriverWait wait = new WebDriverWait(DriverUtils.getDriver(), 10);
	public void scrollDown() {
		JavascriptExecutor j=(JavascriptExecutor)DriverUtils.getDriver();
		String script = "window.scrollBy(0, 1400)";
		j.executeScript(script, DriverUtils.getDriver().findElement(By.linkText("Haircut for men")));
		
	}
	
	public void clickHaircut() {
		haircutPage.click();
	}
	
	public void closePopup() {
		wait.until(ExpectedConditions.elementToBeClickable(closeBtn));
		closeBtn.click();
	}
	
	public void scrollToPackage() {
		JavascriptExecutor j=(JavascriptExecutor)DriverUtils.getDriver();
		String script = "window.scrollBy(0, 500)";
		j.executeScript(script, DriverUtils.getDriver().findElement(By.xpath("//p[contains(text(),'Summer refresh package')]")));
		
	}
	
	public void clickAdd() {
		addBtn.click();
		wait.until(ExpectedConditions.elementToBeClickable(viewCart));
		viewCart.click();
		
	}
	
	public void address() {
		selectAddressBtn.click();
		currentLoc.click();
		
	}
	
	public void selectSlot() throws InterruptedException {
		slot.click();
		wait.until(ExpectedConditions.elementToBeClickable(lastSlotDate));
		lastSlotDate.click();
		wait.until(ExpectedConditions.elementToBeClickable(lastSlotTime));
		lastSlotTime.click();
		proceedChkOut.click();
	}

}
