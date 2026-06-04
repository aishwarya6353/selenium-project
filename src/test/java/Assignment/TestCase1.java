package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import BeseClass.Base;




public class TestCase1 extends Base  {
	  

	          @Test
		    public void giftCard() throws InterruptedException {

		       
		        JavascriptExecutor js = (JavascriptExecutor) driver;
		        js.executeScript("window.scrollBy(0,700)");

		       
		        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

		       
		        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Shruti");
		        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("mehershruti27@gmail.com");
		        driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("Meher");
		        driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("mehershruti27@gmail.com");

		     
		        driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
		        driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");

		      
		        driver.findElement(By.id("add-to-cart-button-2")).click();

		       
		        driver.findElement(By.linkText("Shopping cart")).click();

		        String expected = "$25 Virtual Gift Card";
		        String actual = driver.findElement(By.xpath("//a[contains(text(),'$25 Virtual Gift Card')]")).getText();

		        if(actual.equals(expected)) {
		            System.out.println("25$ Gift Card added successfully in shopping cart");
		        } else {
		            System.out.println("Gift Card not added");
		        }

		        
		        driver.findElement(By.linkText("Log out")).click();

		        
		        driver.quit();
	    }
	}