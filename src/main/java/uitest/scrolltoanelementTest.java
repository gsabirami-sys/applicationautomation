package uitest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class scrolltoanelementTest {
	
WebDriver driver;
	
	@Test
	public void scrollintoviewTest() throws InterruptedException {	
		driver=new ChromeDriver();
		driver.get("https://www.selenium.dev/documentation/webdriver/");
		WebElement linkname= driver.findElement(By.xpath("//a[text()='Browser interactions']"));
		
		JavascriptExecutor jse= (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollintoview(true);",linkname);
		Thread.sleep(5000);
		linkname.click();
		Thread.sleep(5000);
		driver.quit();
}
}