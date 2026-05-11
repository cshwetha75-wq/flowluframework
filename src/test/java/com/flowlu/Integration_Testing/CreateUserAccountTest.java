package com.flowlu.Integration_Testing;


import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.flowlu.Baseclass.Utility.BaseclassTest;
import com.flowlu.Objectrepository.CreateUserPage;
import com.flowlu.Objectrepository.HomePage;
import com.flowlu.Objectrepository.MyRolePage;
import com.flowlu.Objectrepository.Myteampage;
import com.flowlu.generic.webdriverutility.UtilityClassObject;

@Listeners(com.flowlu.listnerutility.listimps.class)
public class CreateUserAccountTest extends BaseclassTest {
	@Test(groups = "Integration_testing")
	public void createUserAccountTest() throws InterruptedException, EncryptedDocumentException, IOException {

		UtilityClassObject.gettest().log(Status.INFO, "Data read from Excel");
		String first = elib.getDataFromExcel("Sheet3", 13, 1);
		String last = elib.getDataFromExcel("Sheet3", 13, 2);
		String emailid = "kumarkshiva" + jlib.getRandomNumber() + "@gmail.com";
		String names = elib.getDataFromExcel("Sheet3", 13, 4);
		String group = elib.getDataFromExcel("Sheet3", 13, 5);

		UtilityClassObject.gettest().log(Status.INFO, "home pgae is displayed");
		HomePage hp = new HomePage(driver);
		hp.getPlusbtn().click();
		hp.getNewUser().click();
		UtilityClassObject.gettest().log(Status.INFO, "create user page is displayed");
		CreateUserPage cre = new CreateUserPage(driver);
		cre.createuser(first, last, emailid);
		WebElement ff = hp.getMyteamicon();
		wlib.scrollup(driver, ff);
		hp.getClickmyteam().click();
		UtilityClassObject.gettest().log(Status.INFO, "teampage is displayed");
		Myteampage my = new Myteampage(driver);
		my.myteans();
	//	MyRolePage mys = new MyRolePage(driver);
	//	mys.myRolepage(names, group);
	//	UtilityClassObject.gettest().log(Status.INFO, "Rolepage is displayed");
	}

}
