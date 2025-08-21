package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginTest {
	@Given("user is on home page")
	public void user_is_on_home_page() {
	    System.out.println("user is on home page");
	}

	@When("user provides valid credentials")
	public void user_provides_valid_credentials() {
	    System.out.println("user provides password and user name");
	}

	@When("user select login button")
	public void user_select_login_button() {
	    System.out.println("user clicked login button");
	}

	@Then("user is able to login")
	public void user_is_able_to_login() {
	    System.out.println("user is able to login successfully");
	}

}
