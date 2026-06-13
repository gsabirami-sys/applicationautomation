package uitest;

import org.testng.annotations.Test;

public class dependsOnMethodsTest {
    @Test
	public void login() {
		System.out.println("Logged in Successfully");
	}
	@Test(dependsOnMethods="login")
	public void dashboard()
	{
		System.out.println("I will be executed only if the login test is passed");
	}

}
