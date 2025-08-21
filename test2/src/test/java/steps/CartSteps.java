package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CartSteps {
	
	@Given("user is logged in")
	public void user_is_logged_in() {
	  System.out.println("user logged in");
	}

	@When("user add item to cart")
	public void user_add_item_to_cart() {
	   System.out.println("added item to cart");
	}

	@Then("user is able to see item in cart")
	public void user_is_able_to_see_item_in_cart() {
	   System.out.println("user can see items in cart as expected");
	   
	}


}
