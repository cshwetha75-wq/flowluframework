package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {
	public WebDriver driver;

	public OrganizationInfoPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//a[@href='/_module/st/view/project/19']")
	private WebElement createdinfoverify;
	@FindBy(xpath = "//a[contains(text(),'Create')]")
	private WebElement createdropbtn;
	@FindBy(xpath = "//a[contains(text(),'Project')]")
	private WebElement clickProject;
	

	public WebElement getCreatedropbtn() {
		return createdropbtn;
	}
	public WebElement getClickProject() {
		return clickProject;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getCreatedinfoverify() {
		return createdinfoverify;
	}
	public void getorginfo()
	{
		createdropbtn.click();
		clickProject.click();
	}
	
}
