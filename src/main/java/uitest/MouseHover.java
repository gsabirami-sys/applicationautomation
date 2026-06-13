package uitest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MouseHover {
	WebDriver driver;
	@Test
	public void validatemouseoveris() throws InterruptedException{
	driver=new ChromeDriver();
	driver.get("https://the-internet.herokuapp.com/hovers");
	WebElement imageelement = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));
	WebElement profilelink = driver.findElement(By.xpath("(//a[contains(text(),'View profile')])[1]"));		
	Actions actions = new Actions(driver);
	actions.moveToElement(imageelement).perform();
	Thread.sleep(5000);
	profilelink.click();
	Thread.sleep(5000);
	driver.quit();

}
}