package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

	@FindBy(id="signin")
	WebElement signinButton;
	
	
//	@FindBy(id = "user-name")
//	WebElement userName;
//	
//	@FindBy(id = "password")
//	WebElement userPassword;
//	
//	@FindBy(id = "login-button")
//	WebElement loginButton;
//	
	

	
	 public LoginPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);  //add this line only
	}

//	// Actions on the page
//    public void enterUsername(String username) {
//    	userName.sendKeys(username);
//    }

    public void selectSignInButton() {
    	signinButton.click();
    }
//    public void enterPassword(String password) {
//    	userPassword.sendKeys(password);
//    }
//
//    public void clickLogin() throws InterruptedException {
//        loginButton.click();
//        Thread.sleep(10000);
//    }

}
