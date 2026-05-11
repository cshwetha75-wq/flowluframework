package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectInformationPage {
	public WebDriver driver;

	public ProjectInformationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[@class='component-editable__content-inner editable2-two-lines ']")
	private WebElement projectheadinfo;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getProjectheadinfo() {
		return projectheadinfo;
	}

}
