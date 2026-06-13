package uitest;

import org.testng.annotations.Test;

public class groupingTest {
	@Test(enabled=true,groups= {"smoke"})
	public void login1() {
		System.out.println("Iam a smoke group");
	}
	@Test(enabled=true,groups= {"regression"})
	public void login2()
	{
		System.out.println("Iam a regression group");
	}
	@Test(enabled=true,groups= {"smoke","regression"})
	public void login3() {
		System.out.println("Iam part of smoke and reggression testing");
	}
}
