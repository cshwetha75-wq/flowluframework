package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MessengerPage {
	public WebDriver driver;
	public MessengerPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//textarea[@placeholder='Write a message ...']")
	private WebElement textfieldsarea;
	@FindBy(xpath = "//button[contains(@class,'im-message-control__btn-send')]")
	private WebElement clicksendbtn;
	@FindBy(xpath = "//div[@class='vui-icon-button-menu']/button[1]")
	private WebElement attachfile;
	@FindBy(xpath = "(//div[@class='im-thread__avatar'])[1]")
	private WebElement selectmessage;
	public WebElement getSelectmessage() {
		return selectmessage;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getTextfieldsarea() {
		return textfieldsarea;
	}
	public WebElement getClicksendbtn() {
		return clicksendbtn;
	}
	public WebElement getAttachfile() {
		return attachfile;
	}
	public void Messengerenter(String textarea)
	{
		selectmessage.click();
		textfieldsarea.click();
		textfieldsarea.sendKeys(textarea);
		clicksendbtn.click();
		
	}

	
	
}
