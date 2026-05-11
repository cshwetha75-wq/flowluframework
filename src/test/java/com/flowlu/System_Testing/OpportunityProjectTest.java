package com.flowlu.System_Testing;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.flowlu.Baseclass.Utility.BaseclassTest;
import com.flowlu.Objectrepository.HomePage;
import com.flowlu.Objectrepository.OpportunityPage;
import com.flowlu.Objectrepository.ProjectPage;
import com.flowlu.generic.webdriverutility.UtilityClassObject;
@Listeners(com.flowlu.listnerutility.listimps.class)
public class OpportunityProjectTest extends BaseclassTest {
	@Test(groups= "System_testing")
	public void opportunityProject() throws InterruptedException, EncryptedDocumentException, IOException {
		String name = elib.getDataFromExcel("Sheet3", 22, 1);
		HomePage hp = new HomePage(driver);
		hp.getPlusbtn().click();
		hp.getNewOpportunity().click();
		UtilityClassObject.gettest().log(Status.INFO, "Homepage is displayed");
		OpportunityPage opp = new OpportunityPage(driver);
		opp.createOpportunity(name);
		String info = opp.getInfoOpportunity().getText();
		System.out.println(info);
		System.out.println(name);
		UtilityClassObject.gettest().log(Status.INFO, "Opportunity is created");
		opp.getCreateDropbtn().click();
		Thread.sleep(2000);
		opp.getDropcreateProject().click();
		ProjectPage pro = new ProjectPage(driver);
		Thread.sleep(3000);
		pro.getSavebtn().click();
		UtilityClassObject.gettest().log(Status.INFO, "Opportunity is verified");

	}
}
