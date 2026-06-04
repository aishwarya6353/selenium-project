package HelperMethods;

public class CreatingDependancy {
	@Test(priority=0)
	public void register() {
		fail("defect in register");
		system.out.println("Iam Register");
		
	}
	@Test(Priority=1,dependsonMethods="register")
	public void login() {
		system.out.println("Iam Login");
		
		
	}
	@Test(priority=2 ,dependsonMethods= {"register","login"})
	
	public void homepage() {
		system.out.println("Iam homepage");
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
