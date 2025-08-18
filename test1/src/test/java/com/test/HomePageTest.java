package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;


public class HomePageTest extends BaseTest {

	
	

	@Test
	public void testSortFunction() throws Exception {
		
		
		loginPage.enterUsername("standard_user");
		loginPage.enterPassword("secret_sauce");
	    loginPage.clickLogin();
		homePage.selectSortButton();
		homePage.addItemToCart();
		Thread.sleep(5000);
		
	}

}
