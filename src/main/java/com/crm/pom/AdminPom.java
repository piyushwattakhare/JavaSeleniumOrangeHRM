package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPom {
	
	@FindBy(xpath="//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary\"]")
	private WebElement add;
	
	
	
	@FindBy(xpath="//div[@class=\"oxd-select-text oxd-select-text--active\"]")
	private WebElement user_role;
	
	@FindBy(xpath="(//div[@class='oxd-select-text-input'])[2]")
	private WebElement status;
	
	@FindBy(xpath="//div[@class=\"oxd-autocomplete-text-input--after\"]")
	private WebElement employee_name;
	
	@FindBy(xpath = "(//input[@autocomplete=\"off\"])[1]")
	private WebElement username;
	
	
	@FindBy(xpath = "(//input[@autocomplete=\"off\"])[2]")
	private WebElement password;
	
	@FindBy(xpath = "(//input[@autocomplete=\"off\"])[3]")
	private WebElement confirmpassword;
	
	
	@FindBy(xpath = "//button[@type=\"submit\"]")
	private WebElement save;
	
	
	//SystemUser
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement usernam;
	
	
	
	@FindBy(xpath = "(//div[@class='oxd-select-text oxd-select-text--active'])[1]")
	private WebElement userRole;

	@FindBy(className = "oxd-autocomplete-text-input--after")
	private WebElement EmpName;
	
	@FindBy(xpath = "(//div[@class='oxd-select-text oxd-select-text--active'])[2]")
	private WebElement statusAdmin;
	
	
	@FindBy(className = "oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space")
	private WebElement search;
	

	public  AdminPom(WebDriver driver) {
		PageFactory.initElements(driver,this);
		

	}
	
	public WebElement add() {
		return add;
		
	}
	
	public WebElement employee_user_rolename() {
		return user_role;
		
	}
	
	public WebElement employee_name() {
		return employee_name;
	}
	
	public WebElement username() {
		return username;
	}
	public WebElement password() {
		return password;
	}
	public WebElement confirmpassword() {
		return confirmpassword;
	}
	public WebElement save() {
		return save;
	}
	public WebElement status() {
		return status;
	}
	
	
	
	
	
	
	
	
	
	

}
