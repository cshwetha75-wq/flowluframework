package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
	public WebDriver driver;

	public OrganizationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@name='name']")
	private WebElement OrganizationName;
	@FindBy(xpath = "//button[@name='save']")
	private WebElement savebtn;

	@FindBy(xpath = "//a[@href='/_module/crm/view/account_view/34?tab=account_projects']")
	private WebElement orgProject;
	@FindBy(xpath = "//a[contains(text(),'Create')]")
	private WebElement createbtn;
	@FindBy(xpath = "//a[text()='Project']")
	private WebElement selProject;

	public WebElement getCreatebtn() {
		return createbtn;
	}

	public WebElement getSelProject() {
		return selProject;
	}

	public WebElement getOrganizationName() {
		return OrganizationName;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getOrgProject() {
		return orgProject;
	}

}
