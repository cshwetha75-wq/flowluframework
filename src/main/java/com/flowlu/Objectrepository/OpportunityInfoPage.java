package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OpportunityInfoPage {
	public WebDriver driver;

	public OpportunityInfoPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
@FindBy(xpath = "(//button[contains(text(),'Create')])[1]")
private WebElement createButton;
@FindBy(xpath = "//a[contains(text(),'New Task')]")
private WebElement newtask;
@FindBy(xpath = "//input[@name='name']")
private WebElement taskname;
@FindBy(xpath = "//button[text()='Save']")
private WebElement clickonSave;
@FindBy(xpath = "(//div[@class='component-editable '])[1]/descendant::span[@class='component-editable__content-inner editable2-two-lines ']")
private WebElement infoverify;

public WebDriver getDriver() {
	return driver;
}
public WebElement getCreateButton() {
	return createButton;
}
public WebElement getNewtask() {
	return newtask;
}
public WebElement getTaskname() {
	return taskname;
}
public WebElement getClickonSave() {
	return clickonSave;
}
public WebElement getInfoverify() {
	return infoverify;
}

	
	
	
}
