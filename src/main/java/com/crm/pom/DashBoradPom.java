package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoradPom {
	
	@FindBy(className = "oxd-icon oxd-menu-icon")
	private WebElement AssignLeaveIcon;


	public  DashBoradPom(WebDriver driver) {
	PageFactory.initElements(driver,this);
	
	}
	
	public WebElement AssignLeaveIcon() {
		return AssignLeaveIcon;
	}
}
