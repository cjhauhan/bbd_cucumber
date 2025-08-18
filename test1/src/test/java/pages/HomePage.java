package pages;

import static org.testng.Assert.assertEquals;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage extends BasePage {
	

	
	@FindBy(className = "product_label")
	WebElement productTextVerification;
	
	@FindBy(className ="product_sort_container")
	WebElement sortButton;
	
	@FindBy(xpath = "//button[contains(text(),'ADD TO CART')]")
	List<WebElement> addToCart;
	
	public HomePage(WebDriver driver) {
		super(driver);
		
		PageFactory.initElements(driver,this);
	}
	
	// Actions on the page
    public void verifyHomePage(String expectedText) {
    	String actualONPage=productTextVerification.getText();
    	assertEquals(actualONPage, expectedText);
    }
    
    public void selectSortButton() {
    	Select dropDown=new Select(sortButton);
    	dropDown.selectByIndex(2);
    }

	public void addItemToCart() throws Exception {
		// TODO Auto-generated method stub
		
		for(WebElement element:addToCart) {
			element.click();
			
			Thread.sleep(2000);
		}
			
	}
	

}
