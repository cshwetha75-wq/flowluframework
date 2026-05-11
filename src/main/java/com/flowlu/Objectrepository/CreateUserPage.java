package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateUserPage {
	public WebDriver driver;
	public CreateUserPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath = "//input[@name='first_name']")
	private WebElement fristName;
	@FindBy(xpath = "//input[@name='last_name']")
	private WebElement lastname;
	@FindBy(xpath = "//input[@type='email']")
	private WebElement emailid;
	@FindBy(xpath = "//button[text()='Send']")
	private WebElement savebtn;
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getFristName() {
		return fristName;
	}
	public WebElement getLastname() {
		return lastname;
	}
	public WebElement getEmailid() {
		return emailid;
	}
	public WebElement getSavebtn() {
		return savebtn;
	}
	public void createuser(String firstname, String last, String emailids)
	{
	fristName.sendKeys(firstname);
	lastname.sendKeys(last);
	emailid.sendKeys(emailids);
	savebtn.click();
		
	}
}
