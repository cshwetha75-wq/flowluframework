package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Myteampage {
	public WebDriver driver;

	public Myteampage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='User roles']")
	private WebElement userrole;
	@FindBy(xpath = "//button[@class='btn blue   dropdown-toggle']")
	private WebElement addbtn;
	@FindBy(xpath = "//a[contains(text(),'User role')]")
	private WebElement userroleinadd;

	public WebElement getAddbtn() {
		return addbtn;
	}

	public WebElement getUserroleinadd() {
		return userroleinadd;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getUserrole() {
		return userrole;
	}
	public void myteans() throws InterruptedException
	{
		userrole.click();
		addbtn.click();
		Thread.sleep(2000);
		userroleinadd.click();
	
	}

}
