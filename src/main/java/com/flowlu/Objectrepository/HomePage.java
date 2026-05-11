package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[contains(@class,'page-header-add__icon')]")
	private WebElement plusbtn;
	@FindBy(xpath = "//a[contains(text(),'New Project	')]")
	private WebElement newprojectsel;
	@FindBy(xpath = "//a[@class='dropdown-toggle header-user-control']")
	private WebElement profilebtn;
	@FindBy(xpath = "//a[@id='js-logout-link']")
	private WebElement logoutbtn;
	@FindBy(xpath = "//li[@id='im-header-icon']")
	private WebElement messengericon;
	@FindBy(xpath = "//a[contains(text(),'New Organization')]")
	private WebElement NewOrganization;
	@FindBy(xpath = "//li[@data-menu-item-code='crm']")
	private WebElement crmicon;
	@FindBy(xpath = "//a[contains(text(),'New User')]")
	private WebElement newUser;
	@FindBy(xpath = "//li[@data-menu-item-code='company']")
	private WebElement clickmyteam;
	@FindBy(xpath = "//ul[@data-menu='main']")
	private WebElement mainscroll;
	@FindBy(xpath = "//a[@data-rich-link='company']")
	private WebElement myteamicon;
	@FindBy(xpath = "//a[contains(text(),'New Contact')]")
	private WebElement newContact;
	@FindBy(xpath = "//a[@href='/_module/fin/view/invoices?_ref=menu']")
	private WebElement finance;
	@FindBy(xpath = "//span[contains(text(),'Organizations ')]")
	private WebElement Organization;
	@FindBy(xpath = "//a[contains(text(),'New Opportunity')]")
	private WebElement NewOpportunity;
    @FindBy(xpath = "//a[@href='/_module/task/view/n_index?_ref=menu']")
    private WebElement clickTask;
	public WebElement getClickTask() {
		return clickTask;
	}

	public WebElement getNewOpportunity() {
		return NewOpportunity;
	}

	public WebElement getOrganization() {
		return Organization;
	}

	public WebElement getFinance() {
		return finance;
	}

	public WebElement getNewContact() {
		return newContact;
	}

	public WebElement getMyteamicon() {
		return myteamicon;
	}

	public WebElement getMainscroll() {
		return mainscroll;
	}

	public WebElement getClickmyteam() {
		return clickmyteam;
	}

	public WebElement getNewUser() {
		return newUser;
	}

	public WebElement getCrmicon() {
		return crmicon;
	}

	public WebElement getNewOrganization() {
		return NewOrganization;
	}

	public WebElement getMessengericon() {
		return messengericon;
	}

	public WebElement getProfilebtn() {
		return profilebtn;
	}

	public WebElement getLogoutbtn() {
		return logoutbtn;
	}

	public WebElement getNewprojectsel() {
		return newprojectsel;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getPlusbtn() {
		return plusbtn;
	}

	public void clickProjectPlus() {
		plusbtn.click();
		newprojectsel.click();
	}

	public void setLogout() {
		profilebtn.click();
		logoutbtn.click();

	}

}
