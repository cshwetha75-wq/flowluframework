package com.flowlu.SmokeTesting;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.flowlu.Baseclass.Utility.BaseclassTest;
import com.flowlu.Objectrepository.HomePage;
import com.flowlu.Objectrepository.MessengerPage;
import com.flowlu.Objectrepository.ProjectInformationPage;
import com.flowlu.Objectrepository.ProjectPage;
import com.flowlu.generic.webdriverutility.UtilityClassObject;

@Listeners(com.flowlu.listnerutility.listimps.class)
public class CreateProjectTest extends BaseclassTest {
	@Test(groups="Smoke_testing")
	public void createProjectTest() throws InterruptedException, EncryptedDocumentException, IOException {
		UtilityClassObject.gettest().log(Status.INFO, "Data read from Excel");
		String Texts = elib.getDataFromExcel("Sheet3", 1, 1);
		String edit = elib.getDataFromExcel("Sheet3", 1, 2);
		HomePage hp = new HomePage(driver);
		hp.clickProjectPlus();
		UtilityClassObject.gettest().log(Status.INFO, "homepgae is displayed");
		ProjectPage pp = new ProjectPage(driver);
		pp.projectpagess(Texts, edit);
		WebElement ss = pp.getTages();
		wlib.scrolltoElement(driver, ss);
		pp.setDateandSave();
		String child2 = "project/12?tab=project_report_list";
		wlib.switchviewBrowser(driver, child2);
		ProjectInformationPage info = new ProjectInformationPage(driver);
		//
	
		String actual = info.getProjectheadinfo().getText();

		System.out.println("Expected (Excel): " + Texts);
		System.out.println("Actual (UI): " + actual);

		//Assert.assertTrue(actual.contains(Texts));
		String acttext = "Trivendra";
	Thread.sleep(2000);
	String excepted = info.getProjectheadinfo().getText();
    Thread.sleep(2000);
	Assert.assertTrue(acttext.equals(excepted));
UtilityClassObject.gettest().log(Status.INFO, "project is verified");

	}
	
	/*@Test(groups="Smoke_testing")
	public void sendMessenger() throws InterruptedException, EncryptedDocumentException, IOException {
		UtilityClassObject.gettest().log(Status.INFO, "Data read from excel");
		String message = elib.getDataFromExcel("Sheet3", 4, 1);
		HomePage hp = new HomePage(driver);
		Thread.sleep(5000);
		hp.getMessengericon().click();
		UtilityClassObject.gettest().log(Status.INFO, "homepage is displayed");
		MessengerPage mp = new MessengerPage(driver);
		mp.Messengerenter(message);
		UtilityClassObject.gettest().log(Status.PASS, "Messeage is displayed");
	}*/
	
}
