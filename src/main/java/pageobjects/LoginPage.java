package pageobjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;
	
	By username=By.id("user-name");
	By password=By.id("password");
	By loginbutton=By.id("login-button");
	By errormessage=By.cssSelector("h3");
	By menubutton=By.id("react-burger-menu-btn");
	By logoutbutton=By.id("logout_sidebar_link");
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	public void enterusername(String user)
	{
		driver.findElement(username).sendKeys(user);
	}
	public void enterpassword(String pwd) {
		driver.findElement(password).sendKeys(pwd);
	}
    public void clickloginbutton() {
    	driver.findElement(loginbutton).click();
    }
    public void logintoapplication(String user,String pwd) {
    	enterusername(user);
    	enterpassword(pwd);
    	clickloginbutton();
    	
    }
    public String geterrormessage()
    {
    	return driver.findElement(errormessage).getText();
    }
    public boolean isusernamedisplayed()
    {
    	return driver.findElement(username).isDisplayed();
    }
    public boolean ispassworddisplayed()
    {
    	return driver.findElement(password).isDisplayed();
    }
    public boolean isloginbtndisplayed()
    {
    	return driver.findElement(loginbutton).isDisplayed();
    }
    public void logoutapplication() {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	driver.findElement(menubutton).click();
    	wait.until(ExpectedConditions.visibilityOfElementLocated(logoutbutton));
    	driver.findElement(logoutbutton).click();
    }
}
