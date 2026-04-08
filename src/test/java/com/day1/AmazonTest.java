package com.day1;

import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonTest {

	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Ved Bhosle\\eclipse-workspace\\Testing\\Testing\\src\\test\\resources\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.amazon.in/");
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone");
		driver.findElement(By.id("nav-search-submit-button")).click();
		
		JavascriptExecutor j=(JavascriptExecutor)driver;
		String script = "arguments[0].scrollIntoView(true)";
		j.executeScript(script, driver.findElement(By.xpath("(//span[contains(text(),'Apple iPhone 13 (128GB) - Blue')])[1]")));
		driver.findElement(By.xpath("(//span[contains(text(),'Apple iPhone 13 (128GB) - Blue')])[1]")).click();
		
		String parent_handle= driver.getWindowHandle();
		System.out.println(parent_handle);
		Set<String> handles = driver.getWindowHandles();
		System.out.println(handles);
		for(String handle1:handles)
		    if(!parent_handle.equals(handle1))
		    {
		        driver.switchTo().window(handle1);
		        break;}
		
		driver.findElement(By.id("buy-now-button")).click();
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("7506149622");
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.id("auth-login-via-otp-btn")).click();
		Thread.sleep(10000);
		driver.findElement(By.id("cvf-submit-otp-button")).click();
		driver.findElement(By.xpath("//input[@value='SelectableAddCreditCard']")).click();
		driver.findElement(By.linkText("Enter card details")).click();
		driver.switchTo().frame(0);
		driver.findElement(By.name("addCreditCardNumber")).sendKeys("12345467890");
		
		
		
		
		

	}

}
