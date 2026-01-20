package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class homePage {
	@FindBy(xpath="//span[text()='admin']")
	private WebElement admin;
	
	@FindBy(className = "oxd-userdropdown")
	private WebElement profileIcon;
	
	@FindBy(xpath="//span[text()='Logout']")
	private WebElement logout;
	
	
	@FindBy(className = "oxd-main-menu-item active")
	private WebElement dashboard;
	
	
	public homePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public WebElement admin() {
		return admin;
	}
	
	public WebElement profilrIcon() {
		return profileIcon;
	}
	
	public WebElement logout() {
		return logout;
	}
	public WebElement dashboard() {
		return dashboard;
	}
	
	

}
