package interviewPreptest;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AlertVerify {
	WebDriver driver;
	@Test
	public void drodownvalidation() throws InterruptedException
	{
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		WebElement alertbtn=driver.findElement(By.xpath("//button[text()='Click for JS Alert']"));
		alertbtn.click();
		Alert alert=driver.switchTo().alert();
		alert.accept();
		alert.dismiss();
		driver.quit();
	}

}
