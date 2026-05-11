
package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewContactPage {
	public WebDriver driver;

	public NewContactPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//*[@id='select2-honorific_id-8h-container']")
	private WebElement mrsdrop;

	public WebElement getMrsdrop() {
		return mrsdrop;
	}

	@FindBy(name = "first_name")
	private WebElement firstnames;
	@FindBy(name = "last_name")
	private WebElement lastnames;
	@FindBy(xpath = "(//span[@class='select2-selection select2-selection--single'])[1]")
	private WebElement mrsdropdown;
	@FindBy(xpath = "//label[text()='Title']/following::span[contains(@class,'select2-selection')][1]")
	private WebElement selectCategary;
	@FindBy(xpath = "//select[@class='industries-select2  form__control field-select__693fd5c9de616 select2-hidden-accessible']")
	private WebElement industryName;
	@FindBy(xpath = "(//input[@placeholder='Add email'])[1]")
	private WebElement ContactEmail;
	@FindBy(xpath = "//button[@class='btn btn-success inline-save btn-primary ']")
	private WebElement ContactSaveBtn;
	@FindBy(xpath = "(//input[@placeholder='Search'])[1]")
	private WebElement serachtext;
	@FindBy(xpath = "//a[text()='David Howell']/ancestor::tbody/descendant::a[1]")
	private WebElement selcontact;
	@FindBy(xpath = "(//a[contains(text(),'Create')])[1]")
	private WebElement cretecontactbtn;
	@FindBy(xpath = "//a[text()='Task']")
	private WebElement seltask;

	public WebElement getCretecontactbtn() {
		return cretecontactbtn;
	}

	public WebElement getSeltask() {
		return seltask;
	}

	public WebElement getSerachtext() {
		return serachtext;
	}

	public WebElement getSelcontact() {
		return selcontact;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getFirstnames() {
		return firstnames;
	}

	public WebElement getLastnames() {
		return lastnames;
	}

	public WebElement getMrsdropdown() {
		return mrsdropdown;
	}

	public WebElement getSelectCategary() {
		return selectCategary;
	}

	public WebElement getIndustryName() {
		return industryName;
	}

	public WebElement getContactEmail() {
		return ContactEmail;
	}

	public WebElement getContactSaveBtn() {
		return ContactSaveBtn;
	}

	public void createContact(String firstname, String lastname, String emailid) {
		firstnames.sendKeys(firstname);
		lastnames.sendKeys(lastname);
		ContactEmail.sendKeys(emailid);
		ContactSaveBtn.click();
	}

	public void clickContact() {
		cretecontactbtn.click();
		seltask.click();
	}

}
