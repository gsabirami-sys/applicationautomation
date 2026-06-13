package uiinteraction;


import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import pageobjects.LoginPage;

public class Launchapp  extends BaseTest{
	
	LoginPage page;
	
	@BeforeClass
		public void PageSetup()
		{
			page=new LoginPage(driver);
		}
	

	@Test(priority=0,enabled=true)
	public void launchappandvalidatetitle() {
		
        
        String actualtitle=driver.getTitle();
        String expectedtitle="Swag Labs";
        Assert.assertEquals(actualtitle,expectedtitle);
        Assert.assertTrue(page.isusernamedisplayed());
        Assert.assertTrue(page.ispassworddisplayed());
        Assert.assertTrue(page.isloginbtndisplayed());
		
	}
	@Test(priority=1,enabled=true)
	public void invalidLoginTest()
	{
		page.logintoapplication("wrong_user","wrong_pass");
		String errormsg=page.geterrormessage();
		Assert.assertTrue(errormsg.contains("Username and password do not match"));
		
	}
	@Test(priority=2,enabled=true)
	public void emptyCredentialsTest() {
		driver.navigate().refresh();
		page.clickloginbutton();
		String errormsg=page.geterrormessage();
		Assert.assertTrue(errormsg.contains("Username is required"));
		
		
	}
	@Test(priority=3,enabled=true)
	public void lockedUserTest() {
		driver.navigate().refresh();
		page.logintoapplication("locked_out_user","secret_sauce");
		String errormsg=page.geterrormessage();
		Assert.assertTrue(errormsg.contains("locked out"));
		
		
	}
	
@Test(priority=4,enabled=true)
	public void logintoapp() {
	
        driver.navigate().refresh();
        page.logintoapplication("standard_user", "secret_sauce");
        String currenturl=driver.getCurrentUrl();
        Assert.assertTrue(currenturl.contains("inventory"));


	}
@Test(priority=5,enabled=false)
public void logoutTest() {
	page.logoutapplication();
	String currentUrl = driver.getCurrentUrl();
	Assert.assertTrue(currentUrl.contains("saucedemo"));
	
}
@AfterClass
public void tearDown()
{
	driver.quit();
}


}
