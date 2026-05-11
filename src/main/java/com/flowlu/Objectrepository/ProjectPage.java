package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectPage {

	public WebDriver driver;

	public ProjectPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@name='name']")
	private WebElement projectnameen;
	@FindBy(xpath = "//select[@name='priority']")
	private WebElement dropprioprety;
	@FindBy(xpath = "//div[@class='lexical-editor has-draggable external-draggable']")
	private WebElement editarea;
	@FindBy(xpath = "//div[@class='tag-container tag-container--empty']")
	private WebElement tages;
	@FindBy(xpath = "//div[@class='dtp2-button js-dtp2-show-popover']")
	private WebElement stratdate;
	@FindBy(xpath = "//div[@class='dtp2-popover popover dtp2-popover--visible']/descendant::td[contains(text(),'20')]")
	private WebElement enterstartdate;
	@FindBy(xpath = "//div[@option-name='enddate']")
	private WebElement enddateclick;
	@FindBy(xpath = "//div[@class='datepicker-inline datepicker']/descendant::tr[6]/td[text()='12']")
	private WebElement enddatesel;
	@FindBy(xpath = "(//button[text()='Apply'])[1]")
	private WebElement applystarbtn;
	@FindBy(xpath = "(//button[text()='Apply'])[2]")
	private WebElement applyendbtn;
	@FindBy(xpath = "//span[@class='component-editable__content-inner editable2-two-lines ']")
	private WebElement projecthead;
	@FindBy(xpath = "//textarea[@class='form__control component-editable-input component-editable-title-no-padding']")
	private WebElement opporProjectHead;
	@FindBy(xpath = "//button[@name='save']")
	private WebElement savebtn;
	@FindBy(xpath = "//span[text()='Cancel']")
	private WebElement cancelbtn;

	public WebElement getTages() {
		return tages;
	}

	public WebElement getOpporProjectHead() {
		return opporProjectHead;
	}

	public WebElement getProjecthead() {
		return projecthead;
	}

	public WebElement getApplystarbtn() {
		return applystarbtn;
	}

	public WebElement getApplyendbtn() {
		return applyendbtn;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getCancelbtn() {
		return cancelbtn;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getProjectnameen() {
		return projectnameen;
	}

	public WebElement getDropprioprety() {
		return dropprioprety;
	}

	public WebElement getEditarea() {
		return editarea;
	}

	public WebElement getStratdate() {
		return stratdate;
	}

	public WebElement getEnterstartdate() {
		return enterstartdate;
	}

	public WebElement getEnddateclick() {
		return enddateclick;
	}

	public WebElement getEnddatesel() {
		return enddatesel;
	}

	public void projectpagess(String data,String data1) {
		projectnameen.sendKeys(data);
		editarea.sendKeys(data1);
	}

	public void setDateandSave() {
		stratdate.click();
		enterstartdate.click();
		applystarbtn.click();
		enddateclick.click();
		enddatesel.click();
		applyendbtn.click();
		savebtn.click();

	}
}
