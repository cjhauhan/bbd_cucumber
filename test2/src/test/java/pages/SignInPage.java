package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SignInPage extends BasePage {

	public SignInPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "username")
	WebElement userName;

	@FindBy(xpath = "//div[text()='Select Password']")
	WebElement userPassword;

	@FindBy(id = "login-btn")
	WebElement loginButton;
	
	@FindBy(id = "signin")
	WebElement logoutButton;

	public void provideUserName() {

		Actions action = new Actions(driver);

		action.moveToElement(userName).click().build().perform();
		driver.findElement(By.xpath("//*[contains(text(),'demouser')]")).click();

	}

	public void providePassword() {
		Actions action = new Actions(driver);

		action.moveToElement(userPassword).click().build().perform();
		driver.findElement(By.xpath("//*[contains(text(),'99')]")).click();
	}

	public void clickLoginButton() {
		loginButton.click();
	}

	public void clickLogOutButton() {
		// TODO Auto-generated method stub
		logoutButton.click();
		
	}
}
