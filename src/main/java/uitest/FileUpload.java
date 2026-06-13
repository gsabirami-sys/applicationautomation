package uitest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FileUpload {
	public class uploadfileTest {
		
		WebDriver driver;
			
			@Test
			public void mousehoverusingactions() throws InterruptedException {	
				driver=new ChromeDriver();
				driver.get("https://the-internet.herokuapp.com/upload");
				WebElement filepath = driver.findElement(By.id("file-upload"));
				
				filepath.sendKeys("C:\\Users\\Swaminathan\\OneDrive\\Documents\\SDET Automation Day1 (1).pdf");
				WebElement clickuploadbtn = driver.findElement(By.id("file-submit"));
				clickuploadbtn.click();	
				//Use assertions to verify success message
				WebElement successmsg= driver.findElement(By.tagName("h3"));
				Assert.assertEquals(successmsg.getText(), "File Uploaded!");
				driver.quit();
				
		}}

}
