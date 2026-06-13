package uitest;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testngorder {
@BeforeTest
public void beforeTest() {
	System.out.println("This method runs Before<Test> tag starts(BeforeTest)");
	
}
@BeforeClass
public void beforeClass() {
	System.out.println("This method runs before the first method in the class(Beforeclass)");
}
@BeforeMethod
public void beforeMethod() {
	System.out.println("this method runs before each @Test method(Before method)");
}
@Test(priority=2)
	public void testcase1() {
		System.out.println("executing test case1:");
	}
@AfterMethod
public void afterMethod() {
	System.out.println("this method runs before each @Test method(After method)");
}
@AfterClass
public void afterClass() {
	System.out.println("this method runs before each @Test method(After class)");
}
@AfterTest
public void afterTest() {
	System.out.println("this method runs before each @Test method(After Test)");
	
}
}

