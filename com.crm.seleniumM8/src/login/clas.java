
package login;
public class clas {


	public static void main(String[] args)throws InterruptedException {
		chromedriver driver =new chromedrive();
		driver.manage().window().maximize();
		driver.get("http://demo.aautomationtesting.in/datepicker.html";)
		Thread.sleep(2000);
		driver.findelement(by.id("datepicker2")).sendkeys("05/23/2026");
		
		// TODO Auto-generated method stub

	}

}
