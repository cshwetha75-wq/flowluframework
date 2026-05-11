package com.flowlu.Objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EstimatePage {
	public WebDriver driver;

	public EstimatePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[contains(text(),'Create')]")
	private WebElement createbutton;
	@FindBy(xpath = "//input[@name='reference_number']")
	private WebElement reference;
	@FindBy(xpath = "//input[@class='js-fin-items-input-name fin-items-input form__control fin-items-input__with-icon text-overflow']")
	private WebElement productService;
	@FindBy(xpath = "//input[@class='fin-items-input fin-items-input--right form__control']")
	private WebElement quatity;
	@FindBy(xpath = "(//span[@class='flex two-lines'])[1]")
	private WebElement estimateTitle;
	@FindBy(xpath = "//button[@data-href='/_module/fin/view/create_invoice?from_estimate_id=13']")
	private WebElement convertToInvoice;
	@FindBy(xpath = "//button[@class='dropdown-toggle flw-mi-btn tooltips btn__lead-link']")
	private WebElement sendbtn;
	@FindBy(xpath = "(//i[@class='material-icons md-18 margin-right-5 notranslate'])[1]")
	private WebElement sendtToEmail;
	@FindBy(xpath = "//input[@placeholder='0.00']")
	private WebElement priceamout;
	@FindBy(xpath = "//button[@class='btn btn-success inline-save btn-primary green']")
	private WebElement savebtn;
	@FindBy(xpath = "//span[@class='select2-results']/descendant::div[@class='select2-client__svg-icon'][1]")
	private WebElement headname;
	@FindBy(xpath = "(//div[@class='preview_container_hover'])[1]/descendant::strong[contains(text(),'PREPARED BY:')]")
	private WebElement headpageveri;

	public WebElement getHeadpageveri() {
		return headpageveri;
	}

	public WebElement getHeadname() {
		return headname;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getPriceamout() {
		return priceamout;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCreatebutton() {
		return createbutton;
	}

	public WebElement getReference() {
		return reference;
	}

	public WebElement getProductService() {
		return productService;
	}

	public WebElement getQuatity() {
		return quatity;
	}

	public WebElement getEstimateTitle() {
		return estimateTitle;
	}

	public WebElement getConvertToInvoice() {
		return convertToInvoice;
	}

	public WebElement getSendbtn() {
		return sendbtn;
	}

	public WebElement getSendtToEmail() {
		return sendtToEmail;
	}

	public void setEstimate(String refer, String product, String one, String two) {
		createbutton.click();
		reference.sendKeys(refer);
		productService.sendKeys(product);
		quatity.sendKeys(one);
		priceamout.sendKeys(two);
		savebtn.click();
		//headname.click();
		savebtn.click();

	}

	public void sendEmail() throws InterruptedException {
		Thread.sleep(2000);
		sendbtn.click();
		sendtToEmail.click();
	}

}
