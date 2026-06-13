package base;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import pageobjects.LoginPage;

public class BaseTest {
	public WebDriver driver;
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
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}

}
