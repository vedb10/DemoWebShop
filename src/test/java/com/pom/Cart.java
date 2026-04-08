package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart extends BaseClass {
	
	@FindBy(id="termsofservice")
	WebElement tos;
	
	@FindBy(name = "checkout")
	WebElement checkout;
	
	@FindBy(xpath="(//input[@type = 'button'][@value = 'Add to cart'])[1]")
	WebElement addToCart;
	
	@FindBy(xpath="//span[text() = 'Shopping cart']")
	WebElement shoppingCart;
	
	
	
	public void acceptTos() {
		tos.click();
	}
	
	public void checkout() {
		checkout.click();
	}
	
	public void gotToShoppingCart() {
		shoppingCart.click();
	}
	
	

}
