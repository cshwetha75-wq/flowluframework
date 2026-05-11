package com.flowlu.Integration_Testing;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.flowlu.Baseclass.Utility.BaseclassTest;
import com.flowlu.Objectrepository.CrmSlidePage;
import com.flowlu.Objectrepository.HomePage;
import com.flowlu.Objectrepository.OrganizationPage;
import com.flowlu.Objectrepository.ProjectPage;
import com.flowlu.generic.webdriverutility.UtilityClassObject;

@Listeners(com.flowlu.listnerutility.listimps.class)
public class CreateOraganizationTest extends BaseclassTest {
	@Test(groups= "Integration_testing")
	public void createOrganizationTest() throws InterruptedException, EncryptedDocumentException, IOException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		UtilityClassObject.gettest().log(Status.INFO, "Data read from Excel");
		String Orgname = elib.getDataFromExcel("Sheet3", 10, 1);
		String name = elib.getDataFromExcel("Sheet3", 10, 2);
		String data = elib.getDataFromExcel("Sheet3", 10, 3);
		
		UtilityClassObject.gettest().log(Status.INFO, "home page is displayed");
		HomePage hp = new HomePage(driver);
		hp.getPlusbtn().click();
		hp.getNewOrganization().click();
		
		OrganizationPage org = new OrganizationPage(driver);
		org.getOrganizationName().sendKeys(Orgname);
		Thread.sleep(2000);
		org.getSavebtn().click();
		
		hp.getCrmicon().click();
		CrmSlidePage crm = new CrmSlidePage(driver);
		Thread.sleep(2000);
		crm.getOrganization().click();
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.tagName("awc-skeleton")));
		Thread.sleep(2000);
		crm.getCreatedorgaName().click();
		OrganizationPage orgd = new OrganizationPage(driver);
		orgd.getCreatebtn().click();
		Thread.sleep(2000);
		orgd.getSelProject().click();
		UtilityClassObject.gettest().log(Status.INFO, "Organization is created and Verified");
		ProjectPage pp = new ProjectPage(driver);
		pp.projectpagess(name, data);
		pp.getSavebtn().click();
		UtilityClassObject.gettest().log(Status.INFO, "project is created and verified");

	}

}
