package WebElementMethods;

import java.time.Duration; 

import Synchronization.ChromeDriver;

public class ElementToBePresent {

	public static void main(String[] args)throws Exception {
		 ChromeDriver driver = new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	     driver.get("https://shoppersstack.com/");
	     driver.findElement(By.id("loginbtn")).click();
	     driver.findElement(By.xpath("//span[text()='CreateAccount']")).click();
	     Action act =new Actions(driver);
	     act.MoveToElement(genz).perform();
	     WebElement tishirt=wait.until(expectedconditions.visibilityofelementlocated(by.xpath("//a@data")))
		// TODO Auto-generated method stub

	}
	else {
		driver.close();
		throw new Exception ("Testcase is Fail And Excellent button is disabled");
		
	}
	postCondition();
}
}
