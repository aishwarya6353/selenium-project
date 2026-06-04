package BeseClass;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class Base {

			public static WebDriver driver=null;
			@BeforeClass
			public static void preCondition()
			{
		       String browser="chrome";
		       if(browser.equalsIgnoreCase("chrome"))
		       {
		    	   driver=new ChromeDriver();
		       }
		       
		       else if(browser.equalsIgnoreCase("firefox"))
		       {
		    	   driver=new FirefoxDriver();
		       }
		       
		       else if(browser.equalsIgnoreCase("edge"))
		       {
		    	   driver=new EdgeDriver();
		       }
		       else
		       {
		    	   driver=new ChromeDriver();
		       }
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.get("https://demowebshop.tricentis.com/");
			System.out.println("precondition");
		    }
			@BeforeMethod
			
			public static void login()
			{
				driver.findElement(By.className("ico-login")).click();
				driver.findElement(By.id("Email")).sendKeys("mehershruti27@gmail.com");
				driver.findElement(By.id("Password")).sendKeys("Shrutimeher27");
				driver.findElement(By.cssSelector(".button-1.login-button")).click();
				System.out.println("Login");
					
			}
			@AfterMethod
			
			public static void logout()
			{
				driver.findElement(By.cssSelector("ico-logout")).click();
				System.out.println("Log out");
				
			}
			@AfterClass
			public static void postCondition()
			{
				System.out.println("precondition");
				driver.close();
			}
			
			
			

			
				
				
				



		


	}
