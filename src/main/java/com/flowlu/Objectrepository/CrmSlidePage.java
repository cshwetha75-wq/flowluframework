package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CrmSlidePage {
	public WebDriver driver;

	public CrmSlidePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//span[contains(text(),'Organizations')])[1]")
	private WebElement organization;
	@FindBy(xpath = "//table[@class='list2-table table-hover table md-shadow-none bg-white']/tbody/tr[2]/td[2]/div/a")
	private WebElement createdorgaName;
	@FindBy(xpath = "//button[@id='ui-693fd0d6630b74-79859646']")
	private WebElement creatbutton;
	@FindBy(xpath = "//span[contains(text(),'Contacts')]")
	private WebElement contact;
	@FindBy(xpath = "//span[contains(text(),'Pipeline')]")
	private WebElement pipeline;

	public WebElement getPipeline() {
		return pipeline;
	}

	public WebElement getContact() {
		return contact;
	}

	public WebElement getCreatbutton() {
		return creatbutton;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getOrganization() {
		return organization;
	}

	public WebElement getCreatedorgaName() {
		return createdorgaName;
	}

}
