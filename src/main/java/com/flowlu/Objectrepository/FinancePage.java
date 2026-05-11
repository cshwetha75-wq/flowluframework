package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FinancePage {
	public WebDriver driver;

	public FinancePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@href='/_module/fin/view/estimates']")
	private WebElement estimates;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getEstimates() {
		return estimates;
	}

}
