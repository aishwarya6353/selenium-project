
package com.crm.BaseClass;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;


class TestCase2 extends BaseClass {
	@Test
	public void application() throws InterruptedException {
		driver.findElement(By.linkText("Facebook")).click();
		 Set<String> ids = driver.getWindowHandles();
		 for(String id:ids) {
			 driver.switchTo().window(id);
		 }
		 Thread.sleep(3000);
		 driver.findElement(By.xpath("//span[text()='Create new account']")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.name("firstname")).sendKeys("Payal");
		 System.out.println("First name entered successfully");
		 
		 }
	}