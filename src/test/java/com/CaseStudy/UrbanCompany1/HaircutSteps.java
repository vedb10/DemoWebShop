package com.CaseStudy.UrbanCompany1;

import com.generic.DriverUtils;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HaircutSteps {
	com.CaseStudy1.Haircut hc = new com.CaseStudy1.Haircut();
	@Given("UrbanClap URL is open")
	public void urban_clap_url_is_open() {
		DriverUtils.getDriver().get("https://www.urbancompany.com/mumbai");
	  
	}

	@Then("Scrolldown to haircut option")
	public void scrolldown_to_haircut_option() throws InterruptedException {
		Thread.sleep(5000);
		hc.scrollDown();
		Thread.sleep(5000);
		hc.clickHaircut();
	  
	}
	

	@Then("click on close button of popup")
	public void click_on_close_button_of_popup() throws InterruptedException {
		Thread.sleep(5000);
		hc.closePopup();
		Thread.sleep(5000);
		hc.scrollToPackage();
		
	}
	
	@Then("click add")
	public void click_add() {
		hc.clickAdd();
	   
	}
	

@Given("when cart is opend")
public void when_cart_is_opend() throws InterruptedException {
	Thread.sleep(30000);
    
}


@Then("I should be able to select a time slot")
public void i_should_be_able_to_select_a_time_slot() {
	
    
}

@Then("I should be able to view the charges breakup")
public void i_should_be_able_to_view_the_charges_breakup() {
    
}

@Then("I should be able to select a payment method")
public void i_should_be_able_to_select_a_payment_method() {
    
}


}
