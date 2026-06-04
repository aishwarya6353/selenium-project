package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class nestediframe {
    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("http://demo.automationtesting.in/Frames.html");
        Thread.sleep(2000);

        driver.findElement(By.linkText("Iframe with in an Iframe")).click();
        driver.switchTo().frame(1);

        Thread.sleep(2000);
        driver.switchTo().frame(0);

        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Manikandan");
    }
}