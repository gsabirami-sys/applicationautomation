package uitest;
import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import utilities.ExcelUtils;
public class LaunchBrowser {
	WebDriver driver;
	@BeforeClass
	public void browsersetup()
	{
		ChromeOptions options= new ChromeOptions();
		options.addArguments("--disable-notifications");
		options.addArguments("--start-maximized");	
		Map<String, Object> preferences = new HashMap<>();
		preferences.put("credentials_enable_service", false);
		preferences.put("profile.password_manager_enabled", false);
		preferences.put("profile.password_manager_leak_detection", false);

		options.setExperimentalOption("prefs", preferences);
		driver = new ChromeDriver(options);
		driver.get("https://www.saucedemo.com/");
		
	}
	@Test(priority=0,enabled=true)
	public void launchappandvalidatetitle() {
		
        
        String actualtitle=driver.getTitle();
        String expectedtitle="Swag Labs";
        Assert.assertEquals(actualtitle,expectedtitle);
        Assert.assertTrue(driver.findElement(By.id("user-name")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("password")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("login-button")).isDisplayed());
		
	}
	@Test(priority=1,enabled=true)
	public void invalidLoginTest()
	{
		String username =
                ExcelUtils.getTestData("InvalidLogin", "Username");

        String password =
                ExcelUtils.getTestData("InvalidLogin", "Password");

        String expectedError =
                ExcelUtils.getTestData("InvalidLogin", "ExpectedResult");
		driver.findElement(By.name("login-button")).click();
		String errormsg=driver.findElement(By.cssSelector("h3")).getText();
		Assert.assertTrue(errormsg.contains("Username and password do not match any user in this service"));
		
	}
	@Test(priority=2,enabled=true)
	public void emptyCredentialsTest() {
		driver.navigate().refresh();
		driver.findElement(By.id("login-button")).click();
		String errormsg=driver.findElement(By.cssSelector("h3")).getText();
		Assert.assertTrue(errormsg.contains("Username is required"));
		
		
	}
	@Test(priority=3,enabled=true)
	public void lockedUserTest() {
		driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();
		String errormsg=driver.findElement(By.cssSelector("h3")).getText();
		Assert.assertTrue(errormsg.contains("locked out"));
		
		
	}
	
@Test(priority=4,enabled=true)
	public void logintoapp() {
	
        driver.navigate().refresh();
        WebElement user=driver.findElement(By.id("user-name"));
        user.sendKeys("standard_user");
        WebElement password=driver.findElement(By.id("password"));
        password.sendKeys("secret_sauce");
        WebElement login=driver.findElement(By.name("login-button"));
        login.click();
        String currenturl=driver.getCurrentUrl();
        Assert.assertTrue(currenturl.contains("inventory"));


	}
@Test(priority=5,enabled=false)
public void logoutTest() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	driver.findElement(By.xpath("//button[@id='react-burger-menu-btn']")).click();
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='react-burger-menu-btn']")));
	
	driver.findElement(By.id("//a[text()='Logout']")).click();
	String currentUrl = driver.getCurrentUrl();
	Assert.assertTrue(currentUrl.contains("saucedemo"));
	
}
@AfterClass
public void tearDown()
{
	driver.quit();
}

}
