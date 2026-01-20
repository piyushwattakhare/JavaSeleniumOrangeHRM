package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.FileUtility.ReadFromProperties;
import com.crm.pom.homePage;
import com.crm.pom.loginPage;

public class HomePageBase {
	public static WebDriver driver;


@BeforeClass
public void precondition() throws IOException {
	String browser=ReadFromProperties.readProperty("browser");
	String url=ReadFromProperties.readProperty("url");
	if(browser.equalsIgnoreCase("chrome")) {
		driver=new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		driver=new FirefoxDriver();
	}
	else if(browser.equalsIgnoreCase("safari")) {
		driver=new SafariDriver();
	}
	else {
		driver=new ChromeDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(url);
}
	@BeforeMethod
	public void login() throws IOException {
		
		String username=ReadFromProperties.readProperty("username");
		String password=ReadFromProperties.readProperty("password");
		loginPage log=new loginPage(driver);
		log.username().sendKeys(username);
		log.password().sendKeys(password);
		log.loginButton().click();
		
	}
	
	@AfterMethod
	public void logOut() {
		homePage home1=new homePage(driver);
		home1.profilrIcon().click();
		home1.logout().click();
		
		
	}
	
	@AfterClass 
	public void postCondition() {
		driver.quit();
	}
	
	
}


