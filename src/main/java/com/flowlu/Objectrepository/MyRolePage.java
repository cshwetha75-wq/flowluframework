package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyRolePage {
	public WebDriver driver;

	public MyRolePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "group_name")
	private WebElement newRoleName;
	@FindBy(id = "group_description")
	private WebElement groupdescription;
	@FindBy(xpath = "//button[text()='Next']")
	private WebElement nextBtn;
	@FindBy(xpath = "//div[@class='js-search-items flw-list team-list member-block selectable scrollbar']/descendant::div[@class='flw-userinfo__name js-search-title text-overflow']")
	private WebElement selectUser;
	@FindBy(xpath = "//button[@class='btn blue popup-save']")
	private WebElement userSaveBtn;
	@FindBy(xpath = "//div[@class='col-xs-12 empty_page_placeholder__large_buttons']/a")
	private WebElement newRoleAddBtn;
	@FindBy(xpath = "//button[@class='btn btn-success inline-save btn-primary green']")
	private WebElement clickaftersave;
	

	public WebElement getClickaftersave() {
		return clickaftersave;
	}

	public WebElement getNewRoleAddBtn() {
		return newRoleAddBtn;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getNewRoleName() {
		return newRoleName;
	}

	public WebElement getGroupdescription() {
		return groupdescription;
	}

	public WebElement getNextBtn() {
		return nextBtn;
	}

	public WebElement getSelectUser() {
		return selectUser;
	}

	public WebElement getUserSaveBtn() {
		return userSaveBtn;
	}
	public void myRolepage(String names, String group) throws InterruptedException
	{
		newRoleName.sendKeys(names);
		groupdescription.sendKeys(group);
		nextBtn.click();
		nextBtn.click();
		newRoleAddBtn.click();
		Thread.sleep(2000);
		selectUser.click();
		userSaveBtn.click();
		clickaftersave.click();

	}

}
