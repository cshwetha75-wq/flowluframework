package com.flowlu.System_Testing;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.flowlu.Baseclass.Utility.BaseclassTest;
import com.flowlu.Objectrepository.CreateTaskPage;
import com.flowlu.Objectrepository.CrmSlidePage;
import com.flowlu.Objectrepository.EstimatePage;
import com.flowlu.Objectrepository.FinancePage;
import com.flowlu.Objectrepository.HomePage;
import com.flowlu.Objectrepository.OpportunityPage;
import com.flowlu.Objectrepository.ProjectPage;
import com.flowlu.generic.webdriverutility.UtilityClassObject;

 @Listeners(com.flowlu.listnerutility.listimps.class)
public class CreateEstimateInvoiceTest extends BaseclassTest {
	@Test(groups= "System_testing")
	public void createEstimateTest() throws InterruptedException, EncryptedDocumentException, IOException {
		
		UtilityClassObject.gettest().log(Status.INFO, "Data read from Excel");
		String refer = elib.getDataFromExcel("Sheet3", 16, 1);
		String product = elib.getDataFromExcel("Sheet3", 16, 2);
		String one = elib.getDataFromExcel("Sheet3", 16, 3);
		String two = elib.getDataFromExcel("Sheet3", 16, 4);

		UtilityClassObject.gettest().log(Status.INFO, "homepage is displayed");
		HomePage hp = new HomePage(driver);
		WebElement ff = hp.getMyteamicon();
		wlib.scrollup(driver, ff);
		hp.getFinance().click();
		UtilityClassObject.gettest().log(Status.INFO, "Finance page is displayed");
		FinancePage fp = new FinancePage(driver);
		Thread.sleep(2000);
		fp.getEstimates().click();
		wlib.switchviewBrowser(driver, "_module/fin/view/estimates");
		UtilityClassObject.gettest().log(Status.INFO, "Estimate page is displayed");
		EstimatePage est = new EstimatePage(driver);
		Thread.sleep(2000);
		est.setEstimate(refer, product, one, two);
		Thread.sleep(2000);
		
		String header = est.getHeadpageveri().getText();
		Assert.assertTrue(header.contains("PREPARED BY:"));
		est.sendEmail();
		UtilityClassObject.gettest().log(Status.INFO, "Email send to client and displayed");

	}
	
}
