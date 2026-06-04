package JavaScriptCodes;

import java.time.Duration;

import Iframe.ChromeDriver;

public class ClickOnDisableElement {
	 public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
            driver.manage().timeouts().implicitlywait(Duration.ofSeconds(15));
	        driver.get("http://demo.automationtesting.in/Frames.html");
	        Thread.sleep(2000);
	        WebElement jdk=driver.findElement(By.linkText("jdk-17.0.19_linux-x64_bin.rmp"));
	        javascriptexecutor js=(javascriptexecutor)driver ;
	        WebElement disableTextfield=driver.findElement(By.id("datepicker1"));
	        js.executeScript("arguments[0].value='04/05/2026'",disabletextfield);
}
	 }


	