package com.test;

import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;

public class HomePageTest extends BaseTest {

	@Test(enabled=false)
	public void testSortFunction(String username, String password) throws Exception {

//		loginPage.enterUsername(username);
//		loginPage.enterPassword(password);
//		loginPage.clickLogin();
//		Alert alert = driver.switchTo().alert();
//
//		// Get the text of the alert
//		String alertText = alert.getText();
//		System.out.println("Alert message: " + alertText);
//
//		// Accept the alert (click OK)
//		alert.accept();
//	    Set<String> allWindowHandles = driver.getWindowHandles();
//	    String mainWindowHandle = driver.getWindowHandle();
//	    System.out.println("Main window handle: " + mainWindowHandle);
//	   
//	    	for (String handle : allWindowHandles) {
//	    	    if (handle.equals(mainWindowHandle)) { // To switch to a child window
//	    	        driver.switchTo().window(handle);
//	    	        // Now you can interact with elements in the child window
//	    	        System.out.println("Switched to window with title: " + driver.getTitle());
//	    	        break; // Exit loop after switching to the desired window
//	    	    }
//	    	}
//
//		homePage.selectSortButton();
//		homePage.addItemToCart();
//		Thread.sleep(5000);

	}

}
