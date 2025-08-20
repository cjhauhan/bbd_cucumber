package com.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import java.sql.*;
import java.time.Duration;

import pages.HomePage;
import pages.LoginPage;
import pages.SignInPage;

public class BaseTest {
	WebDriver driver;
	LoginPage loginPage;
	HomePage homePage;
	SignInPage signinPage;
	
	Connection connection;
	String userName;
	String password;
	
	

	@BeforeMethod
	public void setUpEnv() {
		try {
			
			
			
//		Class.forName("com.mysql.cj.jdbc.Driver");
//		System.out.println("driver loaded");
//		connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/world","root","root") ;
//		System.out.println("connection made");
//		Statement stmt=connection.createStatement();
//		System.out.println("statement created");
//		ResultSet rs=stmt.executeQuery("select * from users");
//		System.out.println("data loaded");
//		rs.next();
//		userName=rs.getString(1);
//		System.out.println(userName);
//		password=rs.getString(2);
//		System.out.println(password);
		}
		catch(Exception e) {
			System.out.println("driver issue and not loaded in memory");
		}
		
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://bstackdemo.com/");
		driver.manage().window().maximize();
		loginPage = new LoginPage(driver);
		homePage = new HomePage(driver);
		signinPage=new SignInPage(driver);
		
		

	}
	
	

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
	 @DataProvider(name = "testData1")
	    public Object[][] provideTestData1() {
	        return new Object[][] {
	        	{ "problem_user", "secret_sauce" }
	           
	        };
	    }
	
    @DataProvider(name = "testData")
    public Object[][] provideTestData() {
        return new Object[][] {
            { "standard_user", "secret_sauce" },
            { "problem_user", "secret_sauce" },
            { "performance_glitch_user", "secret_sauce" },
            { "standard_user", "secret_sauce" },
        };
    }
}
