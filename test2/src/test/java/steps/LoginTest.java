package steps;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import pages.LoginPage;
import pages.SignInPage;

public class LoginTest {
	
	WebDriver driver;
	LoginPage loginPage;
	HomePage homePage;
	SignInPage signinPage;
	
	@After
	public void tearDown() {
		driver.quit();
	}
	
	@Before
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	@Given("user is on home page")
	public void user_is_on_home_page() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://bstackdemo.com/");
		driver.manage().window().maximize();
		loginPage = new LoginPage(driver);
		homePage = new HomePage(driver);
		signinPage=new SignInPage(driver);
	   
	}

	@When("user provides valid credentials")
	public void user_provides_valid_credentials() {
		loginPage.selectSignInButton();
		signinPage.provideUserName();
		signinPage.providePassword();
		
	}

	@When("user select login button")
	public void user_select_login_button() throws Exception {
		signinPage.clickLoginButton();
		Thread.sleep(10000);
	}

	

}
