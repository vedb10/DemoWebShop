package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cmputers {
	@FindBy(linkText="Computers")
	WebElement comp;
	
	@FindBy(linkText="Desktops")
	WebElement dcomp;
	
	@FindBy(linkText = "Build your own expensive computer")
	WebElement expensiveComp;
	
	
	@FindBy(id = "product_attribute_74_5_26")
	WebElement expProcessor;
	
	@FindBy(id = "product_attribute_74_6_27_85")
	WebElement expRam;
	
	@FindBy(id = "product_attribute_74_8_29")
	WebElement expSoftware;
	
	@FindBy(id = "add-to-cart-button-74")
	WebElement addToCart;
	
	public Cmputers(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void goToCmp() {
		
		comp.click();
	}
	
	public void goToDcomp() {
		dcomp.click();
	}
	
	private void selectProd() {
		expensiveComp.click();

	}
	
	public void selectProcessor() {
		expProcessor.click();
	}
	
	public void selectRam() {
		expRam.click();
	}
	
	public void selectSoftware() {
		expSoftware.click();
	}
	
	public void addToCart() {
		addToCart.click();
	}
	

}
