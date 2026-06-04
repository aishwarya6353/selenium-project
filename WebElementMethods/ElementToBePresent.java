package WebElementMethods;

public class ElementToBePresent {

	public static void main(String[] args)throws Exception {
		preCondition();
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		driver.findElement(By.Classname("ico-cart")).click();
		List <webelement> album3rd=driver.findelements(By.xpath("//a[text()=3rd Album']"));
		if (album 3rd.size()>0) {
			system.out.println("Testcase is pass And there is no defect")
		}
		// TODO Auto-generated method stub

	}
	else {
		driver.close();
		throw new Exception ("Testcase is Fail And product is not Present");
		
	}
	postCondition();
}
}
