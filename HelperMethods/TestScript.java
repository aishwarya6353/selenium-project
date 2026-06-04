package HelperMethods;

public class TestScript {
	@Test (priority=0)
	

	public void rcb()throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.royalchallengers.com/");
		Thread.sleep(2000);
		driver.close();
		
		// TODO Auto-generated method stub

	}
	@Test (priority=1,enabled=true)
	
	public void mi()throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://www.mumbaiindians.com/");
		Thread.sleep(2000);
		driver.close();
		

}
	
@Test (priority=2)
	

	public void csk()throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	driver.get("http://www.chennaisuperkings.com/");
		Thread.sleep(2000);
		driver.close();
}
