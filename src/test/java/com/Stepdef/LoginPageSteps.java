package com.Stepdef;

import com.generic.DriverUtils;
import com.pom.Books;
import com.pom.Cart;
import com.pom.Checkout;
import com.pom.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class LoginPageSteps {
	LoginPage lp = new LoginPage();
	Books bk = new Books();
	Checkout ck = new Checkout();
	Cart ct = new Cart();

@Given("Open URL")
public void open_url() {
	DriverUtils.getDriver().get("https://demowebshop.tricentis.com/login");;


}

@When("user enters {string} and {string}")
public void user_enters_and(String string, String string2) {
	lp.enterEmail(string);
	lp.enterPassword(string2);

}

@Then("click login button")
public void click_login_button() {
	lp.loginBtn();

}


@When("user clicks on particular section redirect to that section")
public void user_clicks_on_particular_section_redirect_to_that_section() {
	bk.gotToBooks();
	
    
}

@Then("Click on Add To Cart")
public void click_on_add_to_cart() {
   
	bk.addToCart();
	bk.gotToShoppingCart();
}


@When("user Clicks terms of service")
public void user_clicks_terms_of_service() {
   ct.acceptTos();
  
    
}

@Then("Click on checkout")
public void click_on_checkout() throws InterruptedException {
	 ct.checkout();
	 ck.clickContinue();
}


}
