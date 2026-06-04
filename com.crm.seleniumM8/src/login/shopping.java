package popup;
import java.time.LocalDate;

import org.openqa.selenium.by;
		driver.findelement(by.id("img2nex")).click();
		Thread.sleep(2000);
		driver.findelement(by.id("img2nex")).click();
		Thread.sleep(2000);
		driver.findelement(by.i
import org.openqa.selenium.chrome.chromedriver;
  
public class calenderwithouttextfield {
	public static void main (string[]args) throws Interrupted exception{
		LocalDate date=LocalDate.now();
		localdate afterdate =date.plusdays(120);
	datetimeformatter formatter=datetimeformater.ofpattern("dd/mm/yyyy");
	string todat=date=date.format(formatter);
	string plus date= after date.format(formatter);
		chromeoptions options=new chromeoptions();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(2000);
		driver.findelement(by.id("dvfarecal")).click();
		Thread.sleep(2000);
		driver.findelement(by.xpath("//li[contains(@id,'"+todaydate+"')]"));
		Thread.sleep(2000);
		driver.findelement(by.id("divrtncal")).click()
		Thread.sleep(2000);
		driver.findelement(by.id("img2nex")).click();
		Thread.sleep(2000);d("fiv_3_26/08/2026")).click();
		Thread.sleep(2000);
	}
}
