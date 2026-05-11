package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOrganizationPage {
	public WebDriver driver;

	public CreateOrganizationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
@FindBy(xpath = "//label[contains(.,'Organization Name')]/parent::div[@class='form__input--fragment form__input-group form__input-group--text ']/child::div[@class='form__input-wrap']")
private WebElement organizationName;

public WebDriver getDriver() {
	return driver;
}
public WebElement getOrganizationName() {
	return organizationName;
}
}
