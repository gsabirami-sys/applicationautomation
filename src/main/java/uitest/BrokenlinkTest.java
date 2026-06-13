package uitest;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BrokenlinkTest {
	
	WebDriver driver;
	@BeforeClass
	public void browsersetup()
	{
		    driver = new ChromeDriver();
		    driver.manage().window().maximize();
		    driver.get("https://www.google.com/");
	}
	
	@Test (priority=0,enabled=true)
	public void verifybrokenlinks() {	
		//get all anchor tags and store in the List called as links
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total count:" +links.size());
		
		//iterate through all the links, step 2
		for(int i=0;i<links.size();i++) {
			
			String url =links.get(i).getAttribute("href");
			
			if(url==null|| url.isEmpty()||url.startsWith("javascript")){
				continue;
			}
			
			try {
		HttpURLConnection connection= (HttpURLConnection) new URL(url).openConnection();
		connection.setReadTimeout(5000);//5 seconds
		connection.connect();//connected to the server
		//need response from the server
		int responsecode=connection.getResponseCode();
		
		if(responsecode>=400) {
			System.out.println("Broken link:" +url);
		}else {
			System.out.println("valid link:" +url);
		}
		
			}catch(Exception e) {
				System.out.println("Exception for URL" +url);
			}
		}
		
		
	}
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}
}