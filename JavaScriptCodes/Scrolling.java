package JavaScriptCodes;

public class Scrolling {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://omayo.blogspot.com/");
		Thread.sleep(2000);
		JavaScriptExecutor js=(JavaScriptExecutor) driver;
		js.executeScript("window.scrollTo(0.1000);");
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(0,-1000);");
		

	}

}
 