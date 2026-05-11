package com.flowlu.Baseclass.Utility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.flowlu.Objectrepository.LoginPage;
import com.flowlu.generic.fileutility.Excelutility;
import com.flowlu.generic.fileutility.Fileutility;
import com.flowlu.generic.webdriverutility.Javautility;
import com.flowlu.generic.webdriverutility.UtilityClassObject;
import com.flowlu.generic.webdriverutility.Webdriverutility;

public class BaseclassTest {
	public Fileutility flib = new Fileutility();
	public Webdriverutility wlib = new Webdriverutility();
	public Javautility jlib = new Javautility();
	public Excelutility elib = new Excelutility();
	public WebDriver driver;
	public static WebDriver sdriver;

	@BeforeSuite(alwaysRun = true)
	public void configBss() {
		System.out.println("===> Before Suite <===");
	}

	@BeforeTest(alwaysRun = true)
	public void configBt() {
		System.out.println("===> Before Test <===");
	}

	// @Parameters("Browser")
	@BeforeClass(alwaysRun = true)
	public void configBs() throws IOException {
		// String browser=Browser;
		System.out.println("===> Launch The Browser <===");
		String browser = flib.getDataFromPropertiesfile("Browser");
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications");
		if (browser.equals("chrome")) {
			driver = new ChromeDriver(option);
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver(option);
		}
		sdriver = driver;
		UtilityClassObject.setDriver(driver);
	}
	
	

	@BeforeMethod(alwaysRun = true)
	public void configBm() throws IOException {
		System.out.println("===> Before Method <===");
		System.out.println("===> Login <===");
		String url = flib.getDataFromPropertiesfile("url");
		String username = flib.getDataFromPropertiesfile("username");
		String passward = flib.getDataFromPropertiesfile("passward");
		String child = "?utm_content=https://www.flowlu.com/";
		driver.manage().window().maximize();
		driver.get(url);
		wlib.waitforPagetoload(driver);
		LoginPage lp = new LoginPage(driver);
		lp.getLoginbtn().click();
		wlib.switchviewBrowser(driver, child);
		lp.getEmailenter().sendKeys(username);
		lp.getPasswordenter().sendKeys(passward);
		lp.getLogbtnclick().click();
		// lp.getloginpage(url, username, password);

	}

	@AfterMethod(alwaysRun = true)
	public void configAm() {
		System.out.println("===> After Method <===");
		System.out.println("===> Logout <===");
		// HomePage hp=new HomePage(driver);
		// hp.setLogout();
	}

	@AfterClass(alwaysRun = true)
	public void configAC() {
		System.out.println("===> Close Browser <===");
		driver.quit();
	}

	@AfterTest
	public void configAt() {
		System.out.println("===> After Test <===");
	}

	@AfterSuite(alwaysRun = true)
	public void configAs() {
		System.out.println("===> After Suite <===");
	}

}
