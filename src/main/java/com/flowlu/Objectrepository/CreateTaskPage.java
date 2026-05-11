package com.flowlu.Objectrepository;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateTaskPage {
	public WebDriver driver;

	public CreateTaskPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@name='name']")
	private WebElement createTasktext;
	@FindBy(xpath = "//button[@class='btn btn-success inline-save btn-primary green']")
	private WebElement savebtn;
	@FindBy(xpath = "//span[contains(text(),'Kanban Board')]")
	private WebElement kanbanboard;
	@FindBy(xpath = "//a[contains(text(),'Create')]")
	private WebElement createbtn;
	@FindBy(xpath = "//a[contains(text(),'Other')]")
	private WebElement other;
	@FindBy(xpath = "//a[contains(text(),'Add relation')]")
	private WebElement addrealtion;
	@FindBy(xpath = "//div[@class='tabbable-line']/ul/li[2]")
	private WebElement opportunitybtn;
	@FindBy(xpath = "//div[text()='tekpyramids']/ancestor::tbody/descendant::div[text()='tekpyramids']")
	private WebElement addtoclient;
	@FindBy(xpath = "(//button[contains(text(),'Save')])[3]")
	private WebElement disbalebttn;

	public WebElement getKanbanboard() {
		return kanbanboard;
	}

	public WebElement getCreatebtn() {
		return createbtn;
	}

	public WebElement getOther() {
		return other;
	}

	public WebElement getAddrealtion() {
		return addrealtion;
	}

	public WebElement getOpportunitybtn() {
		return opportunitybtn;
	}

	public WebElement getAddtoclient() {
		return addtoclient;
	}

	public WebElement getDisbalebttn() {
		return disbalebttn;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCreateTasktext() {
		return createTasktext;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public void createTask(String taskname) {
		createTasktext.sendKeys(taskname);
		savebtn.click();
	}
	public void taskcreated() throws InterruptedException
	{
		createbtn.click();
		other.click();
		addrealtion.click();
		opportunitybtn.click();
	}
	public void handledisble(WebElement ff)
	{
		 JavascriptExecutor jss = (JavascriptExecutor) driver;
			jss.executeScript("arguments[0].click();", ff);
	       

	}
	

}
