package com.flowlu.System_Testing;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.flowlu.Baseclass.Utility.BaseclassTest;
import com.flowlu.Objectrepository.CreateTaskPage;
import com.flowlu.Objectrepository.CrmSlidePage;
import com.flowlu.Objectrepository.HomePage;
import com.flowlu.Objectrepository.OpportunityPage;
import com.flowlu.generic.webdriverutility.UtilityClassObject;

@Listeners(com.flowlu.listnerutility.listimps.class)
public class CRMProjectTaskTest extends BaseclassTest {
	@Test(groups= "System_testing")
	public void crmProjectTaskTest() throws InterruptedException, EncryptedDocumentException, IOException {
		UtilityClassObject.gettest().log(Status.INFO, "Data read from Excel");
		String name = elib.getDataFromExcel("Sheet3", 19, 1) + jlib.getRandomNumber();

		UtilityClassObject.gettest().log(Status.INFO, "home page is displayed");
		HomePage hp = new HomePage(driver);
		hp.getCrmicon().click();
		CrmSlidePage crm = new CrmSlidePage(driver);
		crm.getPipeline().click();
		UtilityClassObject.gettest().log(Status.INFO, "CRM page is displayed");
		OpportunityPage opp = new OpportunityPage(driver);
		opp.opportunityCreate(name);
		String child1 = "_module/crm/view/lead/12?tab=lead_info";
		wlib.switchviewBrowser(driver, child1);
		Thread.sleep(2000);
		UtilityClassObject.gettest().log(Status.INFO, "information is verified");
		hp.getClickTask().click();
		CreateTaskPage task = new CreateTaskPage(driver);
		task.getKanbanboard().click();
		Thread.sleep(2000);
		wlib.switchviewBrowser(driver, "_module/task/view/board");
		task.taskcreated();
		driver.findElement(By.xpath("//div[text()='" + name + "']/ancestor::tbody/descendant::div[text()='" + name + "']")).click();
		Thread.sleep(2000);
		WebElement ff = task.getDisbalebttn();
		task.handledisble(ff);
		Thread.sleep(2000);
		task.getSavebtn().click();

	}
}
