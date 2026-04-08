package com.CaseStudy.UrbanCompany1;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ACServicePage extends BasePage
{
	public ACServicePage() throws InterruptedException {
		super();
		// TODO Auto-generated constructor stub
	}
	
	//Decleration
	@FindBy(linkText = "AC Service & Repair")
	WebElement buttonAcService;
	@FindBy(xpath = "(//p[@class='css-901oao css-cens5h r-1b43r93 r-rjixqe r-13wfysu r-3twk1y'])[6]")
	WebElement buttonViewDetails;
	@FindBy(xpath = "(//div[@class='css-1dbjc4n r-1awozwy r-puj83k r-1h8ys4a'])[8]")
	WebElement buttonOnClick;
	
	@FindBy(css = "#contain-scroll > div > div > div > div > div.css-1dbjc4n.r-14lw9ot.r-1867qdf.r-16y2uox.r-1udh08x > div > div > div.css-1dbjc4n.r-14lw9ot.r-1pi2tsx.r-pm9dpa.r-1xnpdrn.r-1mdbw0j.r-gy4na3.r-9aemit.r-wk8lta.r-13qz1uu > div > div > div:nth-child(2) > div > div > div > div.css-1dbjc4n.r-1niwhzg.r-18u37iz.r-13qz1uu > div.css-1dbjc4n.r-1awozwy.r-puj83k.r-1h8ys4a > div > div > div > div.css-1dbjc4n.r-1s3egr7 > div > p")
//	@FindBy(className = "Add")
//	@FindBy(xpath = "(//p[@class='css-901oao r-1b43r93 r-z80fyv r-rjixqe r-fdjqy7 r-13wfysu r-3twk1y'])[2]")
	WebElement buttonAdd;
	
//	@FindBy(className = "Done")
	@FindBy(css = "#contain-scroll > div > div > div > div > div.css-1dbjc4n.r-14lw9ot.r-1867qdf.r-16y2uox.r-1udh08x > div > div > div.css-1dbjc4n.r-14lw9ot.r-1pi2tsx.r-pm9dpa.r-1xnpdrn.r-1mdbw0j.r-gy4na3.r-9aemit.r-wk8lta.r-13qz1uu > div > div.css-1dbjc4n.r-1niwhzg.r-wh77r2.r-1phboty.r-5kkj8d.r-1yadl64.r-1p0dtai.r-1d2f490.r-zchlnj.r-13qz1uu > div > div > div > div > div > div > div > div.css-1dbjc4n.r-1awozwy.r-18u37iz.r-1pi2tsx.r-1777fci.r-13qz1uu > p")
//	@FindBy(xpath = "(//p[@class='css-901oao css-cens5h r-1b43r93 r-rjixqe r-13wfysu r-3twk1y'])[16]")
	WebElement buttonDone;
	@FindBy(xpath = "(//p[@class='css-901oao r-jwli3a r-1b43r93 r-rjixqe r-fdjqy7 r-13wfysu r-3twk1y'])")
	WebElement buttonViewCart1;
	@FindBy(xpath = "(//p[@class='css-901oao css-cens5h r-jwli3a r-144iecu r-1b43r93 r-1kfrs79 r-rjixqe r-13wfysu r-3twk1y'])")
	WebElement buttonViewCart2;
	@FindBy(css = "#checkoutSummary > div > div > div > div > div > div > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(6) > div:nth-child(2) > div > div.css-1dbjc4n.r-1777fci > div.css-1dbjc4n.r-150rngu.r-18u37iz.r-16y2uox.r-1wbh5a2.r-bztko3.r-11yh6sk.r-buy8e9.r-2eszeu.r-19z077z.r-1sncvnh > div > div:nth-child(1) > div.css-1dbjc4n.r-6koalj.r-18u37iz > div > div > div > div.css-1dbjc4n.r-6uxfom > div > div.css-1dbjc4n.r-xifl00.r-5dsqua > div > div > div.css-1dbjc4n.r-1s3egr7 > div > p")
//	@FindBy(xpath = "(//p[@class='css-901oao r-144iecu r-1b43r93 r-1kfrs79 r-z80fyv r-rjixqe r-fdjqy7 r-13wfysu r-3twk1y'])[2]")	
	WebElement buttonAddExtra;
	@FindBy(xpath = "(//p[@class='css-901oao css-cens5h r-1qimiim r-1loqt21 r-144iecu r-1b43r93 r-1kfrs79 r-rjixqe r-fdjqy7 r-13wfysu r-3twk1y'])")
	WebElement buttonViewBreakUp;
	@FindBy(xpath = "(//p[@class='css-901oao css-cens5h r-1qimiim r-1ej5qbt r-1b43r93 r-16dba41 r-rjixqe r-fdjqy7 r-13wfysu r-3twk1y'])[9]")
	WebElement buttonAddTips;
	@FindBy(css = "#paymentSummaryRow > div > div > div > div > div > div > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(16) > div.css-1dbjc4n.r-1niwhzg.r-1e9qzpg.r-ndvcnb.r-wh77r2.r-1kzm2oy.r-gxnn5r.r-1xfd6ze.r-dtapdu.r-fnigne.r-1phboty.r-13i2qzh.r-13yce4e.r-rs99b7.r-t60dpp.r-1i6wzkk.r-13qz1uu > div:nth-child(2) > div.css-1dbjc4n.r-1habvwh > div > div.css-1dbjc4n.r-1awozwy.r-cb25cm.r-6ifuk6.r-1xfd6ze.r-1phboty.r-rs99b7.r-1loqt21.r-18u37iz.r-mabqd8.r-1777fci.r-1ifxtd0.r-1kb76zh.r-knv0ih.r-1pn2ns4.r-1rcbeiy.r-1otgn73.r-1i6wzkk.r-lrvibr.r-z2g584 > p:nth-child(1)")
	WebElement buttonAddTips2;
	@FindBy(xpath = "(//p[@class='css-901oao css-cens5h r-jwli3a r-144iecu r-1b43r93 r-1kfrs79 r-rjixqe r-13wfysu r-3twk1y')")
	WebElement buttonAddAddress1;
	@FindBy(css = "#packageSelectionRow > div > div > div > div:nth-child(1) > div > div > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(3) > div.css-1dbjc4n.r-1niwhzg.r-1ok911v.r-ndvcnb.r-wh77r2.r-n3tof8.r-gxnn5r.r-1xfd6ze.r-15t7ei.r-fnigne.r-1phboty.r-1pt6hil.r-13yce4e.r-rs99b7.r-nsbfu8.r-1i6wzkk.r-13qz1uu > div:nth-child(2) > div > div > div > div.css-1dbjc4n.r-1awozwy.r-18u37iz.r-1pi2tsx.r-1777fci.r-13qz1uu > p")
	WebElement buttonAddAddress2;
	
	
	@FindBy(xpath = "(//input[@placeholder='Search for your location/society/apartment'])")
	WebElement buttonSearchLocation;
	@FindBy(xpath = "(//input[@class='css-11aywtz r-1ej5qbt r-1b43r93 r-16dba41 r-z80fyv r-rjixqe r-t60dpp r-fdjqy7'])[2]")
	WebElement txtSearchLocationValue;
	
	@FindBy(css = "#contain-scroll > div > div > div > div > div.css-1dbjc4n.r-14lw9ot.r-1867qdf.r-16y2uox.r-1udh08x > div > div > div.css-1dbjc4n.r-14lw9ot.r-1pi2tsx.r-pm9dpa.r-1xnpdrn.r-1mdbw0j.r-gy4na3.r-9aemit.r-wk8lta.r-13qz1uu > div > div.css-1dbjc4n.r-16y2uox > div:nth-child(3) > div > div.css-1dbjc4n.r-14lw9ot.r-wh77r2.r-17gur6a.r-ymttw5.r-1i6wzkk.r-13qz1uu > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(5) > div.css-1dbjc4n.r-1awozwy.r-1loqt21.r-18u37iz.r-1otgn73.r-1i6wzkk.r-lrvibr.r-13qz1uu > div.css-1dbjc4n.r-1habvwh.r-13awgt0.r-eqz5dr.r-1777fci.r-13qz1uu > div:nth-child(1) > p")
	WebElement buttonSearchLocationEntry;
	
	@FindBy(xpath = "(//input[@placeholder='House/Flat Number*'])")
	WebElement buttonHouseNumber;
	@FindBy(xpath = "(//input[@class='css-11aywtz r-1ej5qbt r-1b43r93 r-16dba41 r-z80fyv r-rjixqe r-t60dpp r-r2ljc4 r-fdjqy7'])[2]")
	WebElement txtHouseNumber;
	@FindBy(xpath = "(//p[@class='css-901oao css-cens5h r-jwli3a r-144iecu r-1b43r93 r-1kfrs79 r-rjixqe r-13wfysu r-3twk1y'])[4]")
	WebElement buttonSaveAndProceed;
	
	@FindBy(css = "#packageSelectionRow > div > div > div > div:nth-child(1) > div > div > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(5) > div.css-1dbjc4n.r-1niwhzg.r-1ok911v.r-ndvcnb.r-wh77r2.r-n3tof8.r-gxnn5r.r-1xfd6ze.r-15t7ei.r-fnigne.r-1phboty.r-1pt6hil.r-13yce4e.r-rs99b7.r-nsbfu8.r-1i6wzkk.r-13qz1uu > div:nth-child(2) > div > div > div > div.css-1dbjc4n.r-1awozwy.r-18u37iz.r-1pi2tsx.r-1777fci.r-13qz1uu > p")
//	@FindBy(className = "Select time & date")
	WebElement buttonSelectTimeDate;
	@FindBy(xpath = "(//p[@class='css-901oao r-1qimiim r-144iecu r-1b43r93 r-1kfrs79 r-rjixqe r-fdjqy7 r-13wfysu r-3twk1y'])[13]")
	WebElement buttonRadioGetServiceLater;
	@FindBy(css = "#contain-scroll > div > div > div > div > div.css-1dbjc4n.r-14lw9ot.r-1867qdf.r-16y2uox.r-1udh08x > div > div > div.css-1dbjc4n.r-14lw9ot.r-1pi2tsx.r-pm9dpa.r-1xnpdrn.r-1mdbw0j.r-gy4na3.r-9aemit.r-wk8lta.r-13qz1uu > div > div.css-1dbjc4n.r-16y2uox > div:nth-child(10) > div > div > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(3) > div.css-1dbjc4n.r-14lw9ot.r-1ok911v.r-qklmqi.r-wh77r2.r-n3tof8.r-1ljd8xs.r-1xfd6ze.r-15t7ei.r-13l2t4g.r-1phboty.r-1pt6hil.r-5kkj8d.r-rs99b7.r-nsbfu8.r-1i6wzkk.r-13qz1uu > div:nth-child(3) > div.css-1dbjc4n.r-150rngu.r-18u37iz.r-16y2uox.r-1wbh5a2.r-lltvgl.r-buy8e9.r-2eszeu.r-1sncvnh > div > div:nth-child(3) > div > div > div.css-1dbjc4n.r-1awozwy.r-13awgt0.r-eqz5dr.r-1777fci.r-13qz1uu > p.css-901oao.r-1qimiim.r-12qh9nz.r-1b43r93.r-b88u0q.r-rjixqe.r-13wfysu.r-3twk1y")
	WebElement buttonDate;
	@FindBy(css = "#contain-scroll > div > div > div > div > div.css-1dbjc4n.r-14lw9ot.r-1867qdf.r-16y2uox.r-1udh08x > div > div > div.css-1dbjc4n.r-14lw9ot.r-1pi2tsx.r-pm9dpa.r-1xnpdrn.r-1mdbw0j.r-gy4na3.r-9aemit.r-wk8lta.r-13qz1uu > div > div.css-1dbjc4n.r-16y2uox > div:nth-child(10) > div > div > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(3) > div.css-1dbjc4n.r-14lw9ot.r-1ok911v.r-qklmqi.r-wh77r2.r-n3tof8.r-1ljd8xs.r-1xfd6ze.r-15t7ei.r-13l2t4g.r-1phboty.r-1pt6hil.r-5kkj8d.r-rs99b7.r-nsbfu8.r-1i6wzkk.r-13qz1uu > div:nth-child(9) > div.css-1dbjc4n.r-18u37iz.r-1w6e6rj > div.css-1dbjc4n.r-11wrixw.r-1mnahxq > div > div > div.css-1dbjc4n.r-1awozwy.r-14lw9ot.r-1yav64w.r-1xfd6ze.r-1phboty.r-rs99b7.r-1loqt21.r-h3s6tt.r-1777fci.r-1udh08x.r-1otgn73.r-1i6wzkk.r-lrvibr.r-13qz1uu > p")
	WebElement buttonSlot;
	@FindBy(xpath = "(//p[@class='css-901oao css-cens5h r-jwli3a r-144iecu r-1b43r93 r-1kfrs79 r-rjixqe r-13wfysu r-3twk1y'])[3]")
	WebElement buttonProceedtoCheckout;
	
	//@FindBy(xpath = "(//div[@class='css-1dbjc4n r-17gur6a r-1w2pmg r-1d2f490 r-633pao r-u8s1d r-ipm5af r-1h2t8mc'])[48]")
	@FindBy(css = "#packageSelectionRow > div > div > div > div:nth-child(1) > div > div > div.css-1dbjc4n.r-bztko3.r-13qz1uu > div:nth-child(7) > div.css-1dbjc4n.r-1niwhzg.r-1ok911v.r-ndvcnb.r-wh77r2.r-n3tof8.r-gxnn5r.r-1xfd6ze.r-15t7ei.r-fnigne.r-1phboty.r-1pt6hil.r-13yce4e.r-rs99b7.r-nsbfu8.r-1i6wzkk.r-13qz1uu > div:nth-child(2) > div > div > div > div.css-1dbjc4n.r-1awozwy.r-18u37iz.r-1pi2tsx.r-1777fci.r-13qz1uu > p")
	WebElement buttonPay1;
	
	@FindBy(css = "#alignment_BODY_ROW > div > div > div:nth-child(12) > div > div > div > div.css-1dbjc4n.r-1iusvr4.r-16y2uox.r-1wbh5a2.r-1777fci.r-1kb76zh.r-fdjqy7 > p")
	//@FindBy(className = "Add a card")
	WebElement buttonAddaCard;
	
	@FindBy(xpath = "(//input[@placeholder='Card number'])")
	WebElement buttonCardNumber;
	@FindBy(xpath = "(//input[@class='css-11aywtz r-1iusvr4 r-16y2uox r-1wbh5a2 r-1ej5qbt r-z80fyv'])")
	WebElement txtCardNumber;
	@FindBy(xpath = "(//input[@placeholder='MM/YY'])")
	WebElement buttonCardNumberDate;
	@FindBy(xpath = "(//input[@class='css-11aywtz r-1iusvr4 r-16y2uox r-1wbh5a2 r-1ej5qbt r-z80fyv r-13qz1uu'])[1]")
	WebElement txtCardNumberdate;
	@FindBy(xpath = "(//input[@placeholder='CVV'])")
	WebElement buttonCardNumberCvv;
	@FindBy(xpath = "(//input[@class='css-11aywtz r-1iusvr4 r-16y2uox r-1wbh5a2 r-1ej5qbt r-z80fyv r-13qz1uu'])[2]")
	WebElement txtCardNumberCvv;
	@FindBy(css = "#contain-scroll > div > div > div > div > div.css-1dbjc4n.r-14lw9ot.r-1867qdf.r-16y2uox.r-1udh08x > div > div > div.css-1dbjc4n.r-14lw9ot.r-1pi2tsx.r-pm9dpa.r-1xnpdrn.r-1mdbw0j.r-gy4na3.r-9aemit.r-wk8lta.r-13qz1uu > div > div.css-1dbjc4n.r-1niwhzg.r-wh77r2.r-1phboty.r-5kkj8d.r-1yadl64.r-1p0dtai.r-hqy403.r-1d2f490.r-gtdqiz.r-zchlnj.r-13qz1uu.r-mhe3cw > div > div > div > div > div.css-1dbjc4n.r-1iusvr4.r-18u37iz.r-16y2uox.r-1wbh5a2 > div > div > div.css-1dbjc4n.r-1awozwy.r-18u37iz.r-1pi2tsx.r-1777fci.r-13qz1uu > p")
	WebElement buttonSaveAndProcess;
	
	
	
	
	//Utilization
	public void clickAcServiceButton()
	{
		buttonAcService.click();
	}
	public void buttonViewDetails()
	{
		buttonViewDetails.click();
	}
	public void buttonOnClick()
	{
		buttonOnClick.click();
	}
	public void buttonAdd()
	{
		buttonAdd.click();
	}
	public void buttonDone()
	{
		buttonDone.click();
	}
	public void buttonViewCart1()
	{
		buttonViewCart1.click();
	}
	public void buttonViewCart2()
	{
		buttonViewCart2.click();
	}
	public void buttonAddExtra()
	{
		buttonAddExtra.click();
	}
	public void buttonViewBreakUp()
	{
		buttonViewBreakUp.click();
	}
	public void buttonAddTips1()
	{
		buttonAddTips.click();
	}
	public void buttonAddTips2()
	{
		buttonAddTips2.click();
	}
	public void buttonSearchLocation()
	{
		buttonSearchLocation.click();
	}
	public void txtSearchLocationValue(String str)
	{
		txtSearchLocationValue.sendKeys(str);;
	}
	public void buttonSearchLocationEntry()
	{
		buttonSearchLocationEntry.click();
	}
	public void buttonHouseNumber()
	{
		buttonHouseNumber.click();
	}
	public void txtHouseNumber(String str)
	{
		txtHouseNumber.sendKeys(str);
	}
	public void buttonSaveAndProceed()
	{
		buttonSaveAndProceed.click();
	}
	public void buttonSelectTimeDate()
	{
		buttonSelectTimeDate.click();
	}
	public void buttonRadioGetServiceLater()
	{
		buttonRadioGetServiceLater.click();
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
	public void buttonAddaCard()
	{
		buttonAddaCard.click();
	}
	public void buttonCardNumber()
	{
		buttonCardNumber.click();
	}
	public void txtCardNumber(String str)
	{
		txtCardNumber.sendKeys(str);
	}
	public void buttonCardNumberDate()
	{
		buttonCardNumberDate.click();
	}
	public void txtCardNumberDate(String str)
	{
		txtCardNumberdate.sendKeys(str);
	}
	public void buttonCardNumberCvv()
	{
		buttonCardNumberCvv.click();
	}
	public void txtCardNumberCvv(String str)
	{
		txtCardNumberCvv.sendKeys(str);
	}
	public void buttonSaveAndProcess()
	{
		buttonSaveAndProcess.click();
	}
	
	
	
	
}
