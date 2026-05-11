package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.flowlu.generic.webdriverutility.Webdriverutility;

public class LoginPage {
	Webdriverutility wlib=new Webdriverutility();
	public WebDriver driver;
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy (xpath = "(//div[@class='header__buttons'])/a[1]")
	private WebElement loginbtn;
	@FindBy(xpath = "//input[@id='inputEmail']")
	private WebElement emailenter;
	@FindBy(xpath = "//input[@id='inputPassword']")
	private WebElement passwordenter;
	@FindBy(xpath = "//button[@class='btn btn-primary btn-block btn-lg flw-signup_btn flw-signup_btn--signup']")
	private WebElement logbtnclick;
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getLoginbtn() {
		return loginbtn;
	}
	public WebElement getEmailenter() {
		return emailenter;
	}
	public WebElement getPasswordenter() {
		return passwordenter;
	}
	public WebElement getLogbtnclick() {
		return logbtnclick;
	}
	 String child="https://my.flowlu.com/login/?utm_content=https://www.flowlu.com/";
	public void getloginpage(String child,String username, String password)
	{
		loginbtn.click();
		wlib.switchviewBrowser(driver, child);
		emailenter.sendKeys(username);
		passwordenter.sendKeys(password);
		logbtnclick.click();
		
	}
	


}
