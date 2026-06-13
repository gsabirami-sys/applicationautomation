package interviewPreptest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class EnabledTest {
	WebDriver driver;
	@BeforeClass
	public void browsersetup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/dynamic_controls");
		
	}
	@Test(priority=0,enabled=true)
	public void verifyfieldenabledTest()
	{
		WebElement inputbox=driver.findElement(By.xpath("//form[@id='input-example']/input"));
		WebElement enablebtn=driver.findElement(By.xpath("//form[@id='input-example']/button"));
		boolean enabledbtnbeforeclick=inputbox.isEnabled();
		System.out.println("Before clicking the btn state is"+enabledbtnbeforeclick);
		enablebtn.click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(inputbox));
		boolean enablebtnafterclick=inputbox.isEnabled();
		System.out.println("After clicking the btn the state is"+enablebtnafterclick);
		inputbox.sendKeys("abirami");
	}
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}

}
