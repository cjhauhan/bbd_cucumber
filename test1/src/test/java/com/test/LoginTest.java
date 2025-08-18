package com.test;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.List;

// org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

import org.testng.annotations.Test;

public class LoginTest {
	WebDriver driver;

	//cross browser testing
	//data driven testing
	/***
	 * Test case to verify home page opened
	 */
	@Test(enabled=false, priority = 1 ,description = "Test case to verify home page opened")
	@Parameters({ "url", "user", "password", "browser" })
	public void testHomePageOpened(String url, String user, String pass, String browser) {
		try {
			
			String expectedTitle="Swag Labs";
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\Dell\\Downloads\\chromedriver-win64\\chromedriver.exe");
			driver = new ChromeDriver();
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(3000));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
			driver.get(url); // data

			driver.manage().window().maximize();
			
			String actualTitle=driver.getTitle();
			
			//Verify page title coming as expected and page is opened
			assertEquals(actualTitle,expectedTitle,"Title is not coming as expected");
//			Thread.sleep(5000);
		

		} catch (Exception exp) {
			System.out.println("Check Locator seems wrong");
		}finally {
			driver.quit();
		}
}

	/***
	 * Test case to verify login using edge and chrome web browsers
	 */
	@Test(enabled = true,description = "Test case to verify login using edge and chrome web browsers")
	@Parameters({ "url", "user", "password", "browser" })
	public void testLoggedOutUser(String url, String user, String pass, String browser) {
		// Create an instance of ChromeDriver (launch the Chrome browser)

		if (browser.equalsIgnoreCase("edge")) {
			try {
				System.setProperty("webdriver.edge.driver",
						"C:\\Users\\Dell\\Downloads\\edgedriver_win64\\msedgedriver.exe");
				driver = new EdgeDriver();
				driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(3000));
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
				driver.get(url); // data

				driver.manage().window().maximize();
//				Thread.sleep(5000);
				WebElement logo = driver.findElement(By.xpath("//div[@class = 'login_logo']"));

				WebElement userName = driver.findElement(By.name("user-name"));
				userName.sendKeys(user); // data

				WebElement password = driver.findElement(By.name("password"));
				password.sendKeys(pass); // data

//				Thread.sleep(5000);
				WebElement button = driver.findElement(By.id("login-button"));
				button.click();
//				Thread.sleep(5000);

			} catch (Exception exp) {
				System.out.println("Check Locator seems wrong");
			}finally {
				driver.quit();
			}
		}
		else if(browser.equalsIgnoreCase("chrome")) {
				try {
					System.setProperty("webdriver.chrome.driver",
							"C:\\Users\\Dell\\Downloads\\chromedriver-win64\\chromedriver.exe");
					driver = new ChromeDriver();
					driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(3000));
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
					driver.get(url); // data

					driver.manage().window().maximize();
//					Thread.sleep(5000);
					WebElement logo = driver.findElement(By.xpath("//div[@class = 'login_logo']"));

					WebElement userName = driver.findElement(By.name("user-name"));
					userName.sendKeys(user); // data

					WebElement password = driver.findElement(By.name("password"));
					password.sendKeys(pass); // data

//					Thread.sleep(5000);
					WebElement button = driver.findElement(By.id("login-button"));
					button.click();
					Thread.sleep(5000);
//					Alert alert = driver.switchTo().alert(); // Switch to the alert
					
		            
		            Thread.sleep(5000);
//		            alert.accept(); // Click the "O
					
				// now check if after login page appear assert it and pass or fail according
					WebElement otherPagerProductVerification=driver.findElement(By.xpath("//*[text()='Products']"));
					String productsText=otherPagerProductVerification.getText();
					
					assertEquals(productsText, "Products","after login page not appear");
					System.out.println(productsText);


					WebElement logout=driver.findElement(By.id("logout_sidebar_link"));
					Actions action = new Actions(driver);
				      action.moveToElement(logout).click().build().perform();
				      
				      
				      
			        WebElement link=driver.findElement(By.xpath("//div[@class='bm-burger-button']//button"));
			        
//					WebElement logout=driver.findElement(By.id("logout_sidebar_link"));
//					
//					logout.click();
					
					Thread.sleep(10000);
				} catch (Exception exp) {
					System.out.println("Check Locator seems wrong");
				}finally {
					driver.quit();
				}
		}
		else
			System.out.println("use valid browser");
	

	}

}
