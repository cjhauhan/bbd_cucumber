package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterUsers_Steps {
	
	@Given("user is on registration page")
	public void user_is_on_registration_page() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("user luanch applicaiton");
	}

	@When("user provides {string} as firstname")
	public void user_provides_as_firstname(String string) {
		 System.out.println("User provided  firstname name "+string);
	}

	@When("user provides {string} as sencondname")
	public void user_provides_as_sencondname(String string) {
	    System.out.println("User provided  second name "+string);
	}

	@When("user provide {string} as city")
	public void user_provide_as_city(String string) {
	   System.out.println("user provide city "+string);
	}

	@When("user register")
	public void user_register() {
	   System.out.println("user registerd ");
	}

	@Then("user is successfully registered")
	public void user_is_successfully_registered() {
	   System.out.println("success");
	}


}
