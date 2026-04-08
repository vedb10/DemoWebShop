package com.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Books extends BaseClass {
	
	@FindBy(linkText="Books")
	WebElement books;
	
	@FindBy(xpath="(//input[@type = 'button'][@value = 'Add to cart'])[1]")
	WebElement addToCart;
	
	@FindBy(xpath="//span[text() = 'Shopping cart']")
	WebElement shoppingCart;
	
	
	
	
	public void gotToBooks() {
		books.click();
	}
	
	public void addToCart() {
		addToCart.click();
	}
	
	public void gotToShoppingCart() {
		shoppingCart.click();
	}
	

}
