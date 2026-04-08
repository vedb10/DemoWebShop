package com.day1;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;


public class OpenURL {

	public static void main(String[] args) throws InterruptedException, IOException {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Ved Bhosle\\eclipse-workspace\\Testing\\Testing\\src\\test\\resources\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
//		driver.navigate().to("https://googlechromelabs.github.io/chrome-for-testing/");
//		System.out.println(driver.getCurrentUrl());
//		System.out.println(driver.getTitle());
//		driver.navigate().to("https://www.youtube.com/");
//		System.out.println(driver.getCurrentUrl());
//		System.out.println(driver.getTitle());
//		driver.navigate().back();
//		Thread.sleep(3000);
//		driver.navigate().forward();
//		Thread.sleep(3000);
//		driver.close();
		
		// Register Page
//		driver.get("https://demowebshop.tricentis.com/register");
//		driver.findElement(By.xpath("//input[@value = 'M']")).click();
//		driver.findElement(By.name("FirstName")).sendKeys("John");
//		driver.findElement(By.name("LastName")).sendKeys("Doe");
//		driver.findElement(By.name("Email")).sendKeys("johndoe99@gmail.com");
//		driver.findElement(By.name("Password")).sendKeys("Password");
//		driver.findElement(By.name("ConfirmPassword")).sendKeys("Password");
//		driver.findElement(By.name("register-button")).click();
		
		//Login wait instead of thread.sleep
//		driver.navigate().to("https://demowebshop.tricentis.com/Login");
		WebDriverWait wait = new WebDriverWait(driver, 10);
//		driver.findElement(By.name("Email")).sendKeys("johndoe99@gmail.com");
//		wait.until(ExpectedConditions.attributeToBe(By.name("Email"), "value", "johndoe99@gmail.com"));
//		driver.findElement(By.name("Password")).sendKeys("Password");
//		wait.until(ExpectedConditions.attributeToBe(By.name("Password"), "value", "Password"));
//		driver.findElement(By.xpath("//input[@value = 'Log in']")).click();
		
		//Add to cart  Link Text
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Books')]")));
//		driver.findElement(By.linkText("Books"));
//		driver.findElement(By.xpath("//a[contains(text(),'Books')]")).click();
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@type = 'button'][@value = 'Add to cart'])[1]")));
//		driver.findElement(By.xpath("(//input[@type = 'button'][@value = 'Add to cart'])[1]")).click();
		
		
		//Cart Page  CSS selector and partial Link text
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text() = 'Shopping cart']")));
//		driver.findElement(By.partialLinkText("Shopping cart")).click();
//		driver.findElement(By.xpath("//span[text() = 'Shopping cart']")).click();
//		driver.findElement(By.cssSelector("#termsofservice")).click();
//		driver.findElement(By.name("checkout")).click();
		
		
		//Add new address
//		driver.findElement(By.name("BillingNewAddress.Company")).sendKeys("New address");
//		driver.findElement(By.xpath("//select[@id = 'BillingNewAddress_CountryId']")).sendKeys("India");
//		driver.findElement(By.name("BillingNewAddress.City")).sendKeys("Mumbai");
//		driver.findElement(By.name("BillingNewAddress.Address1")).sendKeys("add 1");	
//		driver.findElement(By.name("BillingNewAddress.ZipPostalCode")).sendKeys("5444");
//		driver.findElement(By.name("BillingNewAddress.PhoneNumber")).sendKeys("465446464");
		
		//Checkout
//		driver.findElement(By.xpath("(//input[@value = 'Continue'])[1]")).click();
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@value = 'Continue'])[2]")));
//		driver.findElement(By.xpath("(//input[@value = 'Continue'])[2]")).click();
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@value = 'Continue'])[3]")));
//		driver.findElement(By.xpath("(//input[@value = 'Continue'])[3]")).click();
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@value = 'Continue'])[4]")));
//		driver.findElement(By.xpath("(//input[@value = 'Continue'])[4]")).click();
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@value = 'Continue'])[5]")));
//		driver.findElement(By.xpath("(//input[@value = 'Continue'])[5]")).click();
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value = 'Confirm']")));
//		driver.findElement(By.xpath("//input[@value = 'Confirm']")).click();
//		wait.until(ExpectedConditions.textToBe(By.tagName("strong"), "Your order has been successfully processed!")); 
//		driver.findElement(By.xpath("//input[@value = 'Continue']")).click();
		
//		WebElement element=		driver.findElement(By.id("products-orderby"));
//		Select sel=new Select(element);
//		Thread.sleep(2000);
//		sel.selectByValue("https://demowebshop.tricentis.com/books?orderby=11");
//		Thread.sleep(2000);
//		sel.selectByVisibleText("Created on");
		
//		List<WebElement> alloptions= sel.getOptions();
//
//		for(WebElement e : alloptions) {
//			System.out.println(e.getText());
//		}
		
//		TakesScreenshot t=(TakesScreenshot)driver;//Downcasting	 
//		File src=t.getScreenshotAs(OutputType.FILE);//will create screenshot in source path 
//		File f=new File("C:\\Users\\Ved Bhosle\\Downloads\\Ved.jpeg");
//		FileUtils.copyFile(src, f);
		
//		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
//		driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
//		driver.findElement(By.name("username")).sendKeys("Admin");
//		driver.findElement(By.name("password")).sendKeys("admin123");
//
//		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
//		WebDriverWait wait = new WebDriverWait(driver, 10);
//		wait.until(ExpectedConditions.titleContains("OrangeHRM"));
//		driver.navigate().to("https://www.youtube.com");
		
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")));
//		driver.navigate().to("https://www.youtube.com");
		
//		wait.until(ExpectedConditions.urlToBe("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"));
//		driver.navigate().to("https://www.youtube.com"); 
				

	
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		
//		driver.navigate().to("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5j0bx521tf_e&adgrpid=150668181581&hvpone=&hvptwo=&hvadid=674842289449&hvpos=&hvnetw=g&hvrand=10510118013743478780&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=1007785&hvtargid=kwd-10544572015&hydadcr=5621_2359492&gad_source=1");
//		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone");
//		List <WebElement> ele = driver.findElements(By.className("left-pane-results-container"));
//		for(WebElement e : ele) {
//			Thread.sleep(4000);
//			
//			String str = e.getText();
//			System.out.println(str);
//			
//			if(str.equals("iphone 14 plus")) {
//				Thread.sleep(4000);
//				WebDriverWait wait = new WebDriverWait(driver, 10);
//				wait.until(ExpectedConditions.elementToBeClickable(e));
//				e.click();
//			}
//		}
		
//		driver.navigate().to("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_alert");
//
//		// Switch to the iframe containing the button
//		driver.switchTo().frame("iframeResult");
//
//		// Find and click the button
//		driver.findElement(By.xpath("//button[text()='Try it']")).click();
//
//		// Switch back to the default content to handle the alert
//		driver.switchTo().defaultContent();
//
//		// Switch to the alert and handle it
//		Alert alert = driver.switchTo().alert();
//		System.out.println(alert.getText()); // Print the alert message
//		alert.accept(); // Accept the alert (close it)
//		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Actions a = new Actions(driver);
//		WebElement rcbtn = driver.findElement(By.xpath("//span[text()='right click me']"));
//		a.moveToElement(rcbtn).contextClick(rcbtn).perform();
//		WebElement ele = driver.findElement(By.xpath("//button[contains(text(), 'Double-Click Me To See Alert')]"));
//		a.moveToElement(ele).doubleClick().perform();
		
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		WebElement sales = driver.findElement(By.xpath("//a[contains(text(), 'SALES')]"));
		WebElement dest = driver.findElement(By.id("loan"));
		a.dragAndDrop(sales, dest).perform();
		
		
		
	}

}
