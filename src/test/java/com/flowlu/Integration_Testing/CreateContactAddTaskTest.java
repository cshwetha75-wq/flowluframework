package com.flowlu.Integration_Testing;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.flowlu.Baseclass.Utility.BaseclassTest;
import com.flowlu.Objectrepository.CreateTaskPage;
import com.flowlu.Objectrepository.CrmSlidePage;
import com.flowlu.Objectrepository.HomePage;
import com.flowlu.Objectrepository.NewContactPage;
import com.flowlu.generic.webdriverutility.UtilityClassObject;
@Listeners(com.flowlu.listnerutility.listimps.class)
public class CreateContactAddTaskTest extends BaseclassTest {
	@Test(groups= "Integration_testing")
	public void createContactAddTask() throws InterruptedException, EncryptedDocumentException, IOException {
		
		UtilityClassObject.gettest().log(Status.INFO, "Read data from excel");
		String firstname = elib.getDataFromExcel("Sheet3", 7, 1);
		String lastname = elib.getDataFromExcel("Sheet3", 7, 2);
		String emailid = elib.getDataFromExcel("Sheet3", 7, 3);
		
		String taskname = elib.getDataFromExcel("Sheet3", 7, 4);
		
		HomePage hp = new HomePage(driver);
		hp.getPlusbtn().click();
		hp.getNewContact().click();
		UtilityClassObject.gettest().log(Status.INFO, "homepage is displayed");
		NewContactPage con = new NewContactPage(driver);
		con.createContact(firstname, lastname, emailid);
		UtilityClassObject.gettest().log(Status.INFO, "contact is created and verified");
		hp.getCrmicon().click();
	//	CrmSlidePage cr = new CrmSlidePage(driver);
		//Thread.sleep(2000);
		//cr.getContact().click();
		//con.getSelcontact().click();
	//	wlib.switchviewBrowser(driver, "_module/crm/view/account_view/9?tab=account_info");
	//	con.clickContact();
	//	CreateTaskPage crete = new CreateTaskPage(driver);
	//	crete.createTask(taskname);
	//	UtilityClassObject.gettest().log(Status.INFO, "Task is created and verified");

	//	Assert.assertEquals("Shiva kumar", "Shive");
	}

}
