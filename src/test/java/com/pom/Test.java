//package com.pom;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class Test {
//
//	public static void main(String[] args) throws InterruptedException {
//		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Ved Bhosle\\eclipse-workspace\\Testing\\Testing\\src\\test\\resources\\chromedriver.exe");
//		WebDriver driver = new ChromeDriver();
//		
////		Register rg = new Register(driver);
////		driver.get("https://demowebshop.tricentis.com/register");
////		rg.clickGender();
////		rg.setFname("ABC");
////		rg.setLname("XYZ");
////		rg.setEmail("sample00@gmail.com");
////		rg.setPass("Password");
////		rg.setConPass("Password");
//		
//		
//		LoginPage lp = new LoginPage();
//		driver.get("https://demowebshop.tricentis.com/login");
//		lp.enterEmail("johndoe99@gmail.com");
//		lp.enterPassword("Password");
//		lp.loginBtn();
//		
//		Books bks = new Books(driver);
//		bks.gotToBooks();
//		bks.addToCart();
//		bks.gotToShoppingCart();
//		
//		Cart crt = new Cart(driver);
//		crt.acceptTos();
//		crt.checkout();
//		
//		Checkout cntn = new Checkout(driver);
//		cntn.clickContinue();
//		
//		driver.navigate().to("https://demowebshop.tricentis.com/");
//		Cmputers cmp = new Cmputers(driver);
//		Thread.sleep(4000);
//		cmp.goToCmp();
//		cmp.goToDcomp();
//		cmp.selectProcessor();
//		cmp.selectRam();
//		cmp.selectSoftware();
//		cmp.addToCart();
//		bks.gotToShoppingCart();
//		crt.acceptTos();
//		crt.checkout();
//		
//		
//		
//		
//		
//
//	}
//
//}
