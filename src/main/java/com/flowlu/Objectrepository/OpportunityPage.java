package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OpportunityPage {
	public WebDriver driver;

	public OpportunityPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[contains(text(),'Create')]")
	private WebElement createOpportunity;
	@FindBy(xpath = "//input[@name='name']")
	private WebElement enterName;
	@FindBy(xpath = "//span[@class='select2 select2-container select2-container--bootstrap select2-container--focus select2-container--open select2-container--above']/preceding::select/option[text()='Shivakumar']")
	private WebElement followers;
	@FindBy(xpath = "//button[@name='save']")
	private WebElement saveBtn;
	@FindBy(xpath = "//input[@name='begin_date']")
	private WebElement startDate;
	@FindBy(xpath = "//input[@name='end_date']")
	private WebElement endDate;
	@FindBy(xpath = "(//div[@class='page-bar__inner ']/descendant::div[@class='btn-group header__more-btn'])[2]")
	private WebElement kibabDot;
	@FindBy(xpath = "//a[@href='/_module/crm/view/lead_edit/10']")
	private WebElement clickedit;
	@FindBy(xpath = "//a[@href='/_module/crm/view/lead_edit/12?tab=additional']")
	private WebElement clickmore;
	@FindBy(xpath = "//input[@name='contact_company']")
	private WebElement orgname;
	@FindBy(xpath = "//div[@class='component-editable-content component-editable-have-postfix']/span")
	private WebElement infomation;

	@FindBy(xpath = "/html/body/div[1]/div/div[1]/table/tbody/tr[4]/td[4]")
	private WebElement stratDate;
	@FindBy(xpath = "//table[@class=' table-condensed']/tbody/tr[5]/td[4]")
	private WebElement endDatde;
	@FindBy(xpath = "//span[@class='component-editable__content-inner editable2-two-lines ']")
	private WebElement infoOpportunity;
	@FindBy(xpath = "//table[@class='list2-table  table md-shadow-none bg-white']/descendant::a[1]")
	private WebElement clickopportunity;
	@FindBy(xpath = "(//button[contains(text(),'Create')])[1]")
	private WebElement createDropbtn;
	@FindBy(xpath = "//a[@data-href='/_module/st/view/n_project_new?lead_id=20']")
	private WebElement createProject;
	@FindBy(xpath = "(//i[@class='material-icons md-18 md-dark margin-right-10 notranslate'])[1]")
	private WebElement dropcreateProject;

	public WebElement getDropcreateProject() {
		return dropcreateProject;
	}

	public WebElement getClickopportunity() {
		return clickopportunity;
	}

	public WebElement getCreateDropbtn() {
		return createDropbtn;
	}

	public WebElement getCreateProject() {
		return createProject;
	}

	public WebElement getInfoOpportunity() {
		return infoOpportunity;
	}

	public WebElement getStratDate() {
		return stratDate;
	}

	public WebElement getEndDatde() {
		return endDatde;
	}

	public WebElement getInfomation() {
		return infomation;
	}

	public WebElement getClickmore() {
		return clickmore;
	}

	public WebElement getOrgname() {
		return orgname;
	}

	public WebElement getKibabDot() {
		return kibabDot;
	}

	public WebElement getClickedit() {
		return clickedit;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCreateOpportunity() {
		return createOpportunity;
	}

	public WebElement getEnterName() {
		return enterName;
	}

	public WebElement getFollowers() {
		return followers;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getStartDate() {
		return startDate;
	}

	public WebElement getEndDate() {
		return endDate;
	}

	public void createOpportunity(String name) throws InterruptedException {
		enterName.sendKeys(name);
		Thread.sleep(2000);
		startDate.click();
		stratDate.click();
		endDate.click();
		endDatde.click();
		saveBtn.click();

	}
	public void opportunityCreate(String name)
	{
		createOpportunity.click();
		enterName.sendKeys(name);
		saveBtn.click();
	}
public void clickmore(String orgnames)
{

	clickmore.click();
	orgname.sendKeys(orgnames);
	saveBtn.click();
}
}
