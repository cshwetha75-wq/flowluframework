package com.flowlu.SmokeTesting;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.flowlu.Baseclass.Utility.BaseclassTest;
import com.flowlu.Objectrepository.HomePage;
import com.flowlu.Objectrepository.MessengerPage;
import com.flowlu.generic.webdriverutility.UtilityClassObject;

@Listeners(com.flowlu.listnerutility.listimps.class)
public class SendMessengerTest extends BaseclassTest {
	@Test(groups="Smoke_testing")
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
	}
}

