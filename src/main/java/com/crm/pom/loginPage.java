package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage {
	
	
	
	@FindBy(xpath="//input[@placeholder='Username'] ")
	private WebElement username;
	
	@FindBy(xpath = "//input[@name=\"password\"]")
	private WebElement password;
	
	@FindBy(xpath="//button[@class=\"oxd-button oxd-button--medium oxd-button--main orangehrm-login-button\"]")
	private WebElement login;
	
	
	public loginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		
	}
	
	public WebElement username() {
		return username;
	}
	
	public WebElement password() {
		return password;
	}
	
	public WebElement loginButton() {
		return login;
	}
	
}
