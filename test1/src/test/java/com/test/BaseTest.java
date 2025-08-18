package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.HomePage;
import pages.LoginPage;

public class BaseTest {
	WebDriver driver;
	LoginPage loginPage;
	HomePage homePage;

	@BeforeMethod
	public void setUpEnv() {
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1/index.html");
		driver.manage().window().maximize();
		loginPage = new LoginPage(driver);
		homePage = new HomePage(driver);

	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
