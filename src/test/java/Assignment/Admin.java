Package Assignment;

public class HomePage 
{
    
    @Test(priority = 0)
    public void tc_003() 
    {
        System.out.println("Iam tc_003");

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://www.royalchallengers.com/");

        driver.close();
    }

    
    @Test(priority = 1)
    public void tc_004() 
    {
        System.out.println("Iam tc_004");

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://www.chennailuperkings.com/");

        driver.close();
    }
}