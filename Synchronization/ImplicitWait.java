package Synchronization;

import java .time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ImplicitWait {
	public static void main(String[] args) {
	 ChromeDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
     driver.get("https://shoppersstack.com/");
     driver.findElement(By.id("loginbtn")).click();
     driver.findElement(By.xpath("//span[text()='CreateAccount']")).click();
     
}
} 