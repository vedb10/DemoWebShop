package com.pom;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.generic.DriverUtils;

public class TestingCls {
	@DataProvider
	public String[][] getData()
	{		
			String[][] Data=new String[1][2];
			Data[0][0]="johndoe99@gmail.com";
			Data[0][1]="Password";
 
		return Data;
	}
	
	@Test(dataProvider="getData")
	public void login(String un,String pw) {
		LoginPage lp = new LoginPage();
		DriverUtils.getDriver().get("https://demowebshop.tricentis.com/login");
		lp.enterEmail(un);
		lp.enterPassword(pw);
		lp.loginBtn();
		Assert.assertFalse(lp.isErrorMessageDisplayed());
		System.out.println();
		
	}
	@Test(dependsOnMethods = "login",dataProvider = "getData")
	public void addToCart(String un, String pw) {
		Books bks = new Books();
		bks.gotToBooks();
		bks.addToCart();
		bks.gotToShoppingCart();	
		Cart crt = new Cart();
		crt.acceptTos();
		crt.checkout();
	}
	@Test(dependsOnMethods = "login",dataProvider = "getData")
	public void checkout(String un, String pw) throws InterruptedException {
		Cart crt = new Cart();
		crt.gotToShoppingCart();
		crt.acceptTos();
		crt.checkout();
		Checkout cntn = new Checkout();
		cntn.clickContinue();
	}

}
