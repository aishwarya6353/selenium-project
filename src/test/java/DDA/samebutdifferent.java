package DDA;

public class samebutdifferent {
  @dataProvider(name="dwsLogin")
  public Object [][] sender()throws EncryptedDocumentException,IOexception{
	  string[][]obj =ReadFromExcel.multipleData(path.getDwsLogin(),"Login");
	  return obj;
  }
  @Test(dataProvider="dwsLogin")
  public void receiver(String username,String password) {
	  System.out.println(username);
	  System.out.println(password);
	  WebDriver driver=new ChromeDriver();
	  
  }
