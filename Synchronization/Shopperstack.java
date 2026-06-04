package Synchronization;

import java .time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Shopperstack {
public static void main(String[] args)throws InterruptedException {
	
	 ChromeDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://shoppersstack.com/");
     WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(1));
     wait.until(ExpectedConditions.elementToBeClickable(By.id("login.Btn")));
     driver.findElement(By.id("loginBtn")).click();

	}

}
